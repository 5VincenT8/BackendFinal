package com.example.almacen.application;

import com.example.almacen.domain.exception.ClienteNotFoundException;
import com.example.almacen.domain.exception.ProductNotFoundException;
import com.example.almacen.domain.exception.VentaFailException;
import com.example.almacen.domain.exception.VentaNotFoundException;
import com.example.almacen.domain.model.*;
import com.example.almacen.domain.model.comprobante.*;
import com.example.almacen.domain.model.guia.*;
import com.example.almacen.domain.model.guia.Guia;
import com.example.almacen.domain.port.in.NubefactUseCase;
import com.example.almacen.domain.port.out.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;


@Service
public class NubefactService implements NubefactUseCase {

    private final NubefactPort nubefactPort;
    private final VentaPort ventaPort;
    private final ClientePort clientePort;
    private final ProductPort productPort;
    private final TipoBoletaPort tipoBoletaPort;
    private final NumeracionPort numeracionPort;

    public NubefactService(NubefactPort nubefactPort,
                           VentaPort ventaPort,
                           ClientePort clientePort,
                           ProductPort productPort,
                           TipoBoletaPort tipoBoletaPort,
                           NumeracionPort numeracionPort
                           ){
        this.nubefactPort = nubefactPort;
        this.ventaPort = ventaPort;
        this.clientePort = clientePort;
        this.productPort = productPort;
        this.tipoBoletaPort =tipoBoletaPort;
        this.numeracionPort = numeracionPort;

    }


/**************************************************************/

    @Override
    public RespuestaConsultaGuia consultarGuia(ConsultaGuia consultaGuia, String serie, String numero){

        consultaGuia.setSerie(serie);
        consultaGuia.setNumero(numero);

        return nubefactPort.consultarGuia(consultaGuia);
    }

    @Override
    public RespuestaConsultaGuia emitirGuia(Guia guia){
        return nubefactPort.emitirGuia(guia);
    }

    @Override
    public Guia preGuia(Guia guia, Long idventa){
        Venta ventaGuia = ventaPort.findByIdVenta(idventa).
                orElseThrow(()->new VentaNotFoundException("venta no encontrada"));

        guia.setOperacion("generar_guia");
        guia.setTipo_de_comprobante(7);

        NumeracionComprobante num = numeracionPort.buscarPorTipo(TipoBoletaNombre.GUIA)
                .orElseThrow(()->new VentaFailException("visualizar guia no se puede realizar " +
                        "no se encontro el numero de comprobante"));

        guia.setSerie(num.getSerie());


        int nuevoCorrelativo = num.getUltimoNumero()+1;

        guia.setNumero(String.valueOf(nuevoCorrelativo));

        Cliente cliente=clientePort.findByIdCliente(ventaGuia.getIdCliente())
                .orElseThrow(()-> new RuntimeException("CLIENTE NO ENCONTRADO PARA GENERAR LA GUIA"));
        String tipoDocumento= ventaGuia.getTipoDocumento().name();

        if("DNI".equals(tipoDocumento)){
            guia.setCliente_tipo_de_documento(1);
            guia.setCliente_numero_de_documento(cliente.getNumeroDNI());
        }else{
            guia.setCliente_tipo_de_documento(6);
            guia.setCliente_numero_de_documento(cliente.getNumeroRUC());
        }

        guia.setCliente_denominacion(cliente.getRazonSocial());
        guia.setCliente_direccion(cliente.getDireccion());
        guia.setCliente_email(cliente.getEmail());
        guia.setFecha_de_emision(Date.from(Instant.now()));
        guia.setEnviar_automaticamente_al_cliente("false");
        guia.setPunto_de_llegada_codigo_establecimiento_sunat("0000");
        guia.setPunto_de_partida_codigo_establecimiento_sunat("0000");
        List<DetallesVenta> detallesVentas =ventaGuia.getDetallesVentas();

        if (detallesVentas == null || detallesVentas.isEmpty()) {
            throw new RuntimeException("La venta no tiene detalles para GENERAR GUIA");
        }

        // Ahora mapeas a los items de NubeFacT
        List<ItemGuia> items = detallesVentas.stream()
                .map(d ->{
                    Product p = productPort.findByIdProductos(d.getIdProducto())
                            .orElseThrow(()-> new ProductNotFoundException(d.getIdProducto()));

                    String tipoUnid= d.getTipoUnidad();

                    if("UNIDAD".equals(tipoUnid)){
                        tipoUnid="NIU";
                    }else if("CAJA".equals(tipoUnid)){
                        tipoUnid="BX";
                    }else{
                        tipoUnid="CR";
                    }
                    return new ItemGuia(
                            tipoUnid,
                            String.valueOf(p.getIdProduct()),
                            p.getDescripcion(),
                            String.valueOf(d.getCantProducto())

                    );
                })
                .toList();
        guia.setItems(items);

        Integer idTipoBoleta = ventaGuia.getTipoBoleta().getIdBoleta();

        TipoBoleta tipoBoleta = tipoBoletaPort.findById(idTipoBoleta)
                .orElseThrow(() -> new RuntimeException("nombre de boleta no encontrado"));


        String idBoleta = tipoBoleta.getIdBoleta().toString();

        List<DocumentoRelacionado> documento =List.of(
                new DocumentoRelacionado(
                        "0"+idBoleta,
                        ventaGuia.getSerie(),
                        String.valueOf(ventaGuia.getCorrelativo())
                )
        );

        guia.setDocumento_relacionado(documento);
        numeracionPort.actualizar(num);

        return nubefactPort.preGuia(guia, idventa);
    }

    @Override
    public NubefactAnularComprobante anularComprobante(AnularComprobanteSunat anularComprobanteSunat){
        return nubefactPort.anularComprobante(anularComprobanteSunat);
    }

    @Override
    public RespuestaEmitirComprobrante enviarComprobante(ComprobanteSunat comprobanteSunat){
        RespuestaEmitirComprobrante respuesta =nubefactPort.enviarComprobante(comprobanteSunat);

        if (!Boolean.TRUE.equals(respuesta.getAceptada_por_sunat())){
            throw new RuntimeException("Error en SUNAT: " + respuesta.getSunat_description());
        }
        return respuesta;
    }

    @Override
    @Transactional
    public ComprobanteSunat previsualizacionComprobante( Long idVenta){
        Venta ventaComprobante = ventaPort.findByIdVenta(idVenta)
                .orElseThrow(()->new VentaNotFoundException("Venta no encontrada"));

        ComprobanteSunat comprobanteSunat= new ComprobanteSunat();

        Integer idTipoCompbante= ventaComprobante.getTipoBoleta().getIdBoleta();
        TipoBoleta tipoBoleta=tipoBoletaPort.findById(idTipoCompbante)
                .orElseThrow(()-> new RuntimeException("ID DE LA BOLETA NO ENCONTRADO"));
        String tipoComprobante=tipoBoleta.getNombre().toString();
//        Cliente cliente=clientePort
        Integer num=0;
        comprobanteSunat.setOperacion("generar_comprobante");
        if("FACTURA".equals(tipoComprobante)){
            num=1;
        }else if("BOLETA".equals(tipoComprobante)){
            num=2;
        }else if ("NOTA_CREDITO_FACTURA".equals(tipoComprobante)
        || "NOTA_CREDITO_BOLETA".equals(tipoComprobante)){
            num=3;
        }

        comprobanteSunat.setTipo_de_comprobante(num);
        comprobanteSunat.setSerie(ventaComprobante.getSerie());
        comprobanteSunat.setNumero(ventaComprobante.getCorrelativo());
        comprobanteSunat.setSunat_transaction(1);

        Integer tipoDoc = Integer.valueOf(ventaComprobante.getTipoDocumento().getCodigoSunat());
        comprobanteSunat.setCliente_tipo_de_documento(tipoDoc);

        Cliente cliente= clientePort.findByIdCliente(ventaComprobante.getIdCliente())
                .orElseThrow(()->new ClienteNotFoundException("no existe el cliente "));

        Integer tipoDocumento = comprobanteSunat.getCliente_tipo_de_documento();

        if(Integer.valueOf(1).equals(tipoDocumento)){
            comprobanteSunat.setCliente_numero_de_documento(cliente.getNumeroDNI());
        }

        if(Integer.valueOf(6).equals(tipoDocumento)){
            comprobanteSunat.setCliente_numero_de_documento(cliente.getNumeroRUC());
        }

        comprobanteSunat.setCliente_denominacion(cliente.getRazonSocial());

        comprobanteSunat.setCliente_direccion(cliente.getDireccion());

        comprobanteSunat.setCliente_email(cliente.getEmail());

        comprobanteSunat.setFecha_de_emision(
        Date.from(ventaComprobante.getFechaEmision().atZone(ZoneId.systemDefault()).toInstant()));

        comprobanteSunat.setMoneda(1);

        comprobanteSunat.setPorcentaje_de_igv(new BigDecimal("18.00"));

        comprobanteSunat.setTotal_gravada(ventaComprobante.getMontoGravado());

        comprobanteSunat.setTotal_igv(ventaComprobante.getMontoIgv());

        comprobanteSunat.setTotal(ventaComprobante.getMontoTotal());

        comprobanteSunat.setEnviar_automaticamente_a_la_sunat(true);

        comprobanteSunat.setEnviar_automaticamente_al_cliente(true);


        List<DetallesVenta> detallesVentas =ventaComprobante.getDetallesVentas();

        if (detallesVentas == null || detallesVentas.isEmpty()) {
            throw new RuntimeException("La venta no tiene detalles para facturar");
        }

    // Mapear a los items de NubeFacT
        List<Item> items = detallesVentas.stream()
                    .map(d ->{
                        Product p = productPort.findByIdProductos(d.getIdProducto())
                                .orElseThrow(()-> new ProductNotFoundException(d.getIdProducto()));

                        String tipoUnid= d.getTipoUnidad();

                        BigDecimal cantProductoBD = BigDecimal.valueOf(d.getCantProducto());
                        BigDecimal unidadesPorCaja = BigDecimal.valueOf(p.getUnidad_caja());
                        BigDecimal unidadesPorCajon = BigDecimal.valueOf(p.getCaja_cajon()*p.getUnidad_caja());
                        BigDecimal cantidad;
                        if("UNIDAD".equals(tipoUnid)){
                            tipoUnid="NIU";
                             cantidad = cantProductoBD.setScale(2,RoundingMode.HALF_UP);
                        }else if("CAJA".equals(tipoUnid)){
                            tipoUnid="BX";
                            cantidad =
                                    cantProductoBD.divide(unidadesPorCaja, 2, RoundingMode.HALF_UP);
                        }else{
                            tipoUnid="CR";
                            cantidad= cantProductoBD.divide(unidadesPorCajon,2,RoundingMode.HALF_UP);
                       }

                        BigDecimal valorUnitario =
                                d.getPrecioUnitario()
                                        .divide(new BigDecimal("1.18"),2, RoundingMode.HALF_UP);




                        BigDecimal subtotal = valorUnitario.multiply(cantidad)
                                .setScale(2,RoundingMode.HALF_UP);

                        BigDecimal igvCalculado = subtotal.multiply(new BigDecimal("0.18"))
                                .setScale(2, RoundingMode.HALF_UP);

                        BigDecimal totalItem = cantidad.multiply(d.getPrecioUnitario()).
                                setScale(2,RoundingMode.HALF_UP);

                        BigDecimal sumaVerificacion= subtotal.add(igvCalculado);
                        if(sumaVerificacion.compareTo(totalItem)!=0){
                            BigDecimal diferencia= totalItem.subtract(sumaVerificacion);
                            subtotal= subtotal.add(diferencia);
                        }
                        return new Item(
                                tipoUnid,
                                String.valueOf(d.getIdProducto()),
                                p.getDescripcion(),
                                cantidad,
                                valorUnitario,
                                d.getPrecioUnitario(),
                                subtotal,
                                1,
                                igvCalculado,
                                totalItem,
                                false
                        );
        })
        .toList();
        comprobanteSunat.setItems(items);
        return nubefactPort.previsualizacionComprobante(comprobanteSunat);
    }


}
