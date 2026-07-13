package com.example.almacen.application;

import com.example.almacen.domain.exception.VentaFailException;
import com.example.almacen.domain.model.Venta;
import com.example.almacen.domain.port.in.VentaUseCase;
import com.example.almacen.domain.model.*;
import com.example.almacen.domain.port.out.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Service
public class VentaService implements VentaUseCase {

    private final VentaPort ventaPort;
    private final NumeracionPort numeracionPort;
    private final InventarioPort inventarioPort;
    private final ProductPort productoPort;
    private final TipoBoletaPort tipoBoletaPort;

    public VentaService(VentaPort ventaPort, NumeracionPort numeracionPort,
                        InventarioPort inventarioPort, ProductPort productoPort,
                        TipoBoletaPort tipoBoletaPort) { // 2. Actualizamos constructor
        this.ventaPort = ventaPort;
        this.numeracionPort = numeracionPort;
        this.inventarioPort = inventarioPort;
        this.productoPort = productoPort;
        this.tipoBoletaPort = tipoBoletaPort;
    }
/*************************************************/
    @Override
    public  List<Venta> findAllVentas(){
        return ventaPort.findAllVentas();
    }

    @Override
    public Venta findByIdVenta(Long idVenta){
        return  ventaPort.findByIdVenta(idVenta)
                .orElseThrow(()-> new VentaFailException("Venta no encontrada"));
    }

    @Override
    @Transactional
    public void anularVenta(Long idVenta){
        Venta ventaOriginal = ventaPort.findByIdVenta(idVenta)
                .orElseThrow(() -> new VentaFailException("Venta no encontrada"));

        if ("ANULADO".equals(ventaOriginal.getEstado())) {
            throw new VentaFailException("La venta ya está anulada.");
        }

        for (DetallesVenta detalle : ventaOriginal.getDetallesVentas()) {
            // Obtenemos el lote para verificar su estado
            LoteProduct lote = inventarioPort.buscarLote(detalle.getIdProducto(), detalle.getIdLote());

            // REGLA DE NEGOCIO: No permitir devolución si está vencido
            if (lote.getFechaVencimiento().isBefore(LocalDate.now())) {
                throw new VentaFailException("No se puede anular la venta: El lote "
                        + detalle.getIdLote() + " ya ha vencido.");
            }

            inventarioPort.devolverStock(detalle.getIdProducto(), detalle.getIdLote(), detalle.getCantProducto());
        }

//
//        Integer idTipoBoletaOriginal = ventaOriginal.getTipoBoleta().getIdBoleta();
//
//        TipoBoletaNombre tipoNC = null;
//

//        if (idTipoBoletaOriginal != null && idTipoBoletaOriginal == 1) {
//            tipoNC = TipoBoletaNombre.NOTA_CREDITO_BOLETA;
//        } else if (idTipoBoletaOriginal != null && idTipoBoletaOriginal == 2) {
//            tipoNC = TipoBoletaNombre.NOTA_CREDITO_FACTURA;
//        } else {
//            throw new VentaFailException("ID de tipo de boleta no reconocido: " + idTipoBoletaOriginal);
//        }
        // 3. Obtener numeración para la Nota de Crédito
//        NumeracionComprobante num = numeracionPort.buscarPorTipoForUpdate(tipoNC)
//                .orElseThrow(() -> new VentaFailException("No hay numeración para Nota de Crédito"));

        //  Buscar el TipoBoleta completo para obtener su ID
//        TipoBoleta tipoBoletaCompleto = tipoBoletaPort.findByNombre(tipoNC)
//                .orElseThrow(() -> new VentaFailException("Configuración de tipo de boleta no encontrada para "));

//        int nuevoCorrelativo = num.getUltimoNumero() + 1;

        // 4. Crear el objeto de Nota de Crédito (es una "Venta" con montos negativos o informativos)
//        Venta notaCredito = new Venta();
//        notaCredito.setIdVenta(null);
//        notaCredito.setIdCliente(ventaOriginal.getIdCliente());
//        notaCredito.setTipoDocumento(ventaOriginal.getTipoDocumento());
//        notaCredito.setSerie(num.getSerie());
//        notaCredito.setCorrelativo(nuevoCorrelativo);
//        notaCredito.setTipoBoleta(tipoBoletaCompleto); // Solo necesitamos el nombre para el Enum
//        notaCredito.setTipoPago(ventaOriginal.getTipoPago());
//        // Copiamos los montos
//        notaCredito.setMontoTotal(ventaOriginal.getMontoTotal());
//        notaCredito.setMontoGravado(ventaOriginal.getMontoGravado());
//        notaCredito.setMontoIgv(ventaOriginal.getMontoIgv());
//        notaCredito.setIdUsuario(ventaOriginal.getIdUsuario());
//        notaCredito.setFechaEmision(LocalDateTime.now());
//        notaCredito.setEstado("EMITIDO");
//        notaCredito.setIdUsuario(ventaOriginal.getIdUsuario());
//        List<DetallesVenta> detallesNuevos = ventaOriginal.getDetallesVentas().stream()
//                .map(detalle -> new DetallesVenta(
//                        null, // <--- ID en null para que sea un nuevo insert
//                        detalle.getIdProducto(),
//                        detalle.getIdLote(),
//                        detalle.getTipoUnidad(),
//                        detalle.getCantProducto(),
//                        detalle.getPrecioUnitario(),
//                        detalle.getSubTotal()
//                ))
//                .toList();
//
//        notaCredito.setDetallesVentas(detallesNuevos);

        // 5. Guardar la Nota de Crédito y actualizar estado de la venta original
//        ventaPort.saveVenta(notaCredito);

        ventaOriginal.setEstado("ANULADO");
        ventaPort.saveVenta(ventaOriginal);
    }


    @Override
    @Transactional
    public Venta crearVenta(Venta venta){
        TipoBoleta tipoCompleto = tipoBoletaPort.findById(venta.getTipoBoleta().getIdBoleta())
                .orElseThrow(() -> new VentaFailException("Tipo de comprobante no válido"));

        venta.setTipoBoleta(tipoCompleto);

//        validarDocumento(venta);


        procesarDescuentoInventario(venta);

        NumeracionComprobante num = numeracionPort.buscarPorTipo(venta.getTipoBoleta()
                .getNombre()).orElseThrow(()->new VentaFailException("Configuración de numeración no encontrada para: "
                + venta.getTipoBoleta().getNombre()));

        int nuevoCorrelativo = num.getUltimoNumero()+1;
        venta.setSerie(num.getSerie());
        venta.setCorrelativo(nuevoCorrelativo);

        calcularTotales(venta);

        venta.setFechaEmision(LocalDateTime.now());
        venta.setEstado("REGISTRADO");

        Venta ventaGuardada = ventaPort.saveVenta(venta);


        num.setUltimoNumero(nuevoCorrelativo);
        numeracionPort.actualizar(num);

        return  ventaGuardada;
    }

    private void procesarDescuentoInventario(Venta venta) {
        List<DetallesVenta> nuevosDetalles = new ArrayList<>();

        for (DetallesVenta detalle : venta.getDetallesVentas()) {
            Product p = productoPort.findByIdProductos(detalle.getIdProducto())
                    .orElseThrow(() -> new VentaFailException("Producto no encontrado. "));

            String tipoUnidad= detalle.getTipoUnidad();
            BigDecimal precioOficial=BigDecimal.valueOf(0);
            int cantidadRestante=0;

            if(!"UNIDAD".equals(tipoUnidad) && !"CAJA".equals(tipoUnidad) && !"CAJON".equals(tipoUnidad)){
                throw  new VentaFailException("Las unidades del productoes invalida");
            }
            if("UNIDAD".equals(tipoUnidad)){
                precioOficial = p.getPrecioUnidad();

                cantidadRestante = detalle.getCantProducto();
            }

            if("CAJA".equals(tipoUnidad)){
                precioOficial = p.getPrecioCaja();
                cantidadRestante=Math.toIntExact(detalle.getCantProducto()*p.getUnidad_caja());

            }
            if("CAJON".equals(tipoUnidad)){
                precioOficial = p.getPrecioCajon();
                long unidadesPorCajon= p.getCaja_cajon()*p.getUnidad_caja();
                cantidadRestante= (int)(detalle.getCantProducto()*unidadesPorCajon);

            }
            List<LoteProduct> lotes = inventarioPort.findLotesAptos(detalle.getIdProducto());

            for (LoteProduct lote : lotes) {
                if (cantidadRestante <= 0) break;

                int cantidadATomar = Math.min(cantidadRestante, lote.getStockLoteUnidad());

                // Creamos un nuevo objeto de detalle por cada lote utilizado
                DetallesVenta subDetalle = new DetallesVenta();
                subDetalle.setIdProducto(detalle.getIdProducto());
                subDetalle.setIdLote(lote.getIdLote());
                subDetalle.setCantProducto(cantidadATomar);
                subDetalle.setPrecioUnitario(precioOficial);
                subDetalle.setTipoUnidad(tipoUnidad);
                nuevosDetalles.add(subDetalle);

                inventarioPort.descontarStock(lote.getIdProduct(), lote.getIdLote(), cantidadATomar);
                cantidadRestante -= cantidadATomar;
            }

            if (cantidadRestante > 0) {
                throw new VentaFailException("Stock insuficiente para: " + detalle.getIdProducto());
            }
        }
        // Reemplazamos la lista original por la lista detallada por lotes
        venta.setDetallesVentas(nuevosDetalles);
    }



    private  void calcularTotales(Venta venta){

        BigDecimal total=BigDecimal.ZERO;
        BigDecimal precio=BigDecimal.valueOf(0);
        Integer cant=0;

        for(DetallesVenta detalle : venta.getDetallesVentas()){

            Product product=productoPort.findByIdProductos(detalle.getIdProducto())
                    .orElseThrow(()->new VentaFailException("No encontrado"));

//            if ("UNIDAD".equals(detalle.getTipoUnidad())) {
//                precio = detalle.getPrecioUnitario();
//            } else if ("CAJA".equals(detalle.getTipoUnidad())) {
//                precio = detalle.getPrecioUnitario().divide(BigDecimal.valueOf(product.getUnidad_caja()), 4, RoundingMode.HALF_UP);
//            } else if ("CAJON".equals(detalle.getTipoUnidad())) {
//                long unidadesPorCajon = product.getUnidad_caja() * product.getCaja_cajon();
//                precio = detalle.getPrecioUnitario().divide(BigDecimal.valueOf(unidadesPorCajon), 4, RoundingMode.HALF_UP);
//            }else{
//                throw new VentaFailException("Tipo de unidad no reconocido: ventaServices ");
//            }

            if ("UNIDAD".equals(detalle.getTipoUnidad())) {
                precio = product.getPrecioUnidad();
                cant=detalle.getCantProducto();
            } else if ("CAJA".equals(detalle.getTipoUnidad())) {
                precio = product.getPrecioCaja();
                cant = Math.toIntExact(detalle.getCantProducto() / product.getUnidad_caja());
            } else if ("CAJON".equals(detalle.getTipoUnidad())) {
                precio = product.getPrecioCajon();
                cant = Math.toIntExact(detalle.getCantProducto() / product.getCaja_cajon());
                cant=Math.toIntExact(cant/ product.getUnidad_caja());
            }else{
                throw new VentaFailException("Tipo de unidad no reconocido: ventaServices ");
            }
            BigDecimal subtotalDetalle = precio
                    .multiply(new BigDecimal(cant));

            detalle.setSubTotal(subtotalDetalle);
            total=total.add(subtotalDetalle);
        }

        BigDecimal divisor= new BigDecimal("1.18");
        BigDecimal gravado= total.divide(divisor,2, RoundingMode.HALF_UP);
        BigDecimal igv= total.subtract(gravado);

        venta.setMontoTotal(total);
        venta.setMontoGravado(gravado);
        venta.setMontoIgv(igv);
    }

}
