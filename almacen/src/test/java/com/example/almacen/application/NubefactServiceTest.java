package com.example.almacen.application;

import com.example.almacen.domain.exception.VentaNotFoundException;
import com.example.almacen.domain.model.*;
import com.example.almacen.domain.model.comprobante.*;
import com.example.almacen.domain.model.guia.*;
import com.example.almacen.domain.model.guia.Guia;
import com.example.almacen.domain.port.out.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NubefactServiceTest {

    @Mock private NubefactPort nubefactPort;
    @Mock private VentaPort ventaPort;
    @Mock private ClientePort clientePort;
    @Mock private ProductPort productPort;
    @Mock private TipoBoletaPort tipoBoletaPort;
    @Mock private NumeracionPort numeracionPort;

    @InjectMocks
    private NubefactService nubefactService;

    private Venta ventaBase;
    private Cliente clienteOdontologo;
    private Product insumoOdontologico;
    private TipoBoleta tipoBoletaFactura;

    @BeforeEach
    void setUp() {
        // 1. Cliente: Clínica Dental
        clienteOdontologo = new Cliente();
        clienteOdontologo.setIdCliente(100L);
        clienteOdontologo.setRazonSocial("CLINICA DENTAL SONRISAS SAC");
        clienteOdontologo.setNumeroRUC("20123456789");
        clienteOdontologo.setDireccion("Av. Las Camelias 123");
        clienteOdontologo.setEmail("contacto@sonrisas.pe");

        // 2. Producto: Anestesia
        insumoOdontologico = Product.builder()
                .idProduct(50L)
                .descripcion("ANESTESIA LIDOCAINA 2% CAJA X 50")
                .build();

        // 3. Tipo de Boleta
        tipoBoletaFactura = new TipoBoleta(1, TipoBoletaNombre.FACTURA);

        // 4. Detalle de venta
        DetallesVenta detalle = new DetallesVenta();
        detalle.setIdProducto(50L);
        detalle.setTipoUnidad("CAJA");
        detalle.setCantProducto(2); // 2 cajas
        detalle.setPrecioUnitario(BigDecimal.valueOf(118.00)); // Precio con IGV incluido
        detalle.setSubTotal(BigDecimal.valueOf(236.00));

        // 5. Venta Base (Factura)
        ventaBase = new Venta();
        ventaBase.setIdVenta(10L);
        ventaBase.setIdCliente(100L);
        ventaBase.setTipoDocumento(TipoNombreDocumentoIdentidad.RUC);
        ventaBase.setTipoBoleta(tipoBoletaFactura);
        ventaBase.setSerie("F001");
        ventaBase.setCorrelativo(150);
        ventaBase.setFechaEmision(LocalDateTime.now());
        ventaBase.setMontoTotal(BigDecimal.valueOf(236.00));
        ventaBase.setMontoGravado(BigDecimal.valueOf(200.00));
        ventaBase.setMontoIgv(BigDecimal.valueOf(36.00));

        List<DetallesVenta> detalles = new ArrayList<>();
        detalles.add(detalle);
        ventaBase.setDetallesVentas(detalles);
    }

    // ==========================================
    // TESTS PARA: enviarComprobante
    // ==========================================
    @Test
    void enviarComprobante_CuandoSunatAcepta_DebeRetornarRespuesta() {
        ComprobanteSunat comprobante = new ComprobanteSunat();
        RespuestaEmitirComprobrante respuestaExitosa = new RespuestaEmitirComprobrante();
        respuestaExitosa.setAceptada_por_sunat(true);

        when(nubefactPort.enviarComprobante(comprobante)).thenReturn(respuestaExitosa);

        RespuestaEmitirComprobrante resultado = nubefactService.enviarComprobante(comprobante);

        assertThat(resultado.getAceptada_por_sunat()).isTrue();
        verify(nubefactPort, times(1)).enviarComprobante(comprobante);
    }

    @Test
    void enviarComprobante_CuandoSunatRechaza_DebeLanzarExcepcion() {
        ComprobanteSunat comprobante = new ComprobanteSunat();
        RespuestaEmitirComprobrante respuestaFallida = new RespuestaEmitirComprobrante();
        respuestaFallida.setAceptada_por_sunat(false);
        respuestaFallida.setSunat_description("El RUC no es válido");

        when(nubefactPort.enviarComprobante(comprobante)).thenReturn(respuestaFallida);

        assertThatThrownBy(() -> nubefactService.enviarComprobante(comprobante))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Error en SUNAT: El RUC no es válido");
    }

    // ==========================================
    // TESTS PARA: previsualizacionComprobante
    // ==========================================
    @Test
    void previsualizacionComprobante_VentaExitosa_DebeMapearCorrectamente() {
        when(ventaPort.findByIdVenta(10L)).thenReturn(Optional.of(ventaBase));
        when(tipoBoletaPort.findById(1)).thenReturn(Optional.of(tipoBoletaFactura));
        when(clientePort.findByIdCliente(100L)).thenReturn(Optional.of(clienteOdontologo));
        when(productPort.findByIdProductos(50L)).thenReturn(Optional.of(insumoOdontologico));
        when(nubefactPort.previsualizacionComprobante(any(ComprobanteSunat.class)))
                .thenAnswer(i -> i.getArgument(0)); // Simulamos que devuelve el mismo comprobante mapeado

        ComprobanteSunat resultado = nubefactService.previsualizacionComprobante(10L);

        // Verificaciones de cabecera
        assertThat(resultado.getOperacion()).isEqualTo("generar_comprobante");
        assertThat(resultado.getTipo_de_comprobante()).isEqualTo(1); // 1 = FACTURA
        assertThat(resultado.getSerie()).isEqualTo("F001");
        assertThat(resultado.getNumero()).isEqualTo(150);
        assertThat(resultado.getCliente_numero_de_documento()).isEqualTo("20123456789");
        assertThat(resultado.getTotal_gravada()).isEqualByComparingTo(BigDecimal.valueOf(200.00));
        assertThat(resultado.getTotal_igv()).isEqualByComparingTo(BigDecimal.valueOf(36.00));

        // Verificaciones de Items y lógica matemática
        assertThat(resultado.getItems()).hasSize(1);
        Item itemMapeado = resultado.getItems().get(0);
        assertThat(itemMapeado.getUnidad_de_medida()).isEqualTo("BX"); // CAJA -> BX
        assertThat(itemMapeado.getDescripcion()).isEqualTo("ANESTESIA LIDOCAINA 2% CAJA X 50");
        assertThat(itemMapeado.getValor_unitario()).isEqualByComparingTo(new BigDecimal("100.00")); // 118 / 1.18 = 100
    }

    @Test
    void previsualizacionComprobante_SinDetalles_DebeLanzarExcepcion() {
        ventaBase.setDetallesVentas(new ArrayList<>()); // Venta sin ítems
        when(ventaPort.findByIdVenta(10L)).thenReturn(Optional.of(ventaBase));
        when(tipoBoletaPort.findById(1)).thenReturn(Optional.of(tipoBoletaFactura));
        when(clientePort.findByIdCliente(100L)).thenReturn(Optional.of(clienteOdontologo));

        assertThatThrownBy(() -> nubefactService.previsualizacionComprobante(10L))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("La venta no tiene detalles para facturar");
    }

    // ==========================================
    // TESTS PARA: preGuia
    // ==========================================
    @Test
    void preGuia_VentaExitosa_DebeMapearGuiaDeRemision() {
        Guia guiaEntrada = new Guia();
        NumeracionComprobante numGuia = new NumeracionComprobante(1L, new TipoBoleta(5, TipoBoletaNombre.GUIA), "T001", 99);

        when(ventaPort.findByIdVenta(10L)).thenReturn(Optional.of(ventaBase));
        when(numeracionPort.buscarPorTipo(TipoBoletaNombre.GUIA)).thenReturn(Optional.of(numGuia));
        when(clientePort.findByIdCliente(100L)).thenReturn(Optional.of(clienteOdontologo));
        when(productPort.findByIdProductos(50L)).thenReturn(Optional.of(insumoOdontologico));
        when(nubefactPort.preGuia(any(Guia.class), eq(10L))).thenAnswer(i -> i.getArgument(0));

        Guia resultado = nubefactService.preGuia(guiaEntrada, 10L);

        // Verificaciones
        assertThat(resultado.getOperacion()).isEqualTo("generar_guia");
        assertThat(resultado.getSerie()).isEqualTo("T001");
        assertThat(resultado.getNumero()).isEqualTo("100"); // 99 + 1
        assertThat(resultado.getCliente_tipo_de_documento()).isEqualTo(6); // RUC
        assertThat(resultado.getCliente_numero_de_documento()).isEqualTo("20123456789");

        // Items
        assertThat(resultado.getItems()).hasSize(1);
        assertThat(resultado.getItems().get(0).getUnidad_de_medida()).isEqualTo("BX");

        // Documento Relacionado
        assertThat(resultado.getDocumento_relacionado()).hasSize(1);
        assertThat(resultado.getDocumento_relacionado().get(0).getSerie()).isEqualTo("F001");

        verify(numeracionPort, times(1)).actualizar(numGuia);
    }

    @Test
    void preGuia_VentaNoEncontrada_DebeLanzarExcepcion() {
        when(ventaPort.findByIdVenta(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> nubefactService.preGuia(new Guia(), 99L))
                .isInstanceOf(VentaNotFoundException.class);
    }

    // ==========================================
    // TESTS PARA DELEGACIONES SIMPLES
    // ==========================================
    @Test
    void consultarGuia_DebeDelegarAlPuerto() {
        ConsultaGuia consulta = new ConsultaGuia();
        RespuestaConsultaGuia respuesta = new RespuestaConsultaGuia();
        when(nubefactPort.consultarGuia(any(ConsultaGuia.class))).thenReturn(respuesta);

        RespuestaConsultaGuia resultado = nubefactService.consultarGuia(consulta, "T001", "150");

        assertThat(consulta.getSerie()).isEqualTo("T001");
        assertThat(consulta.getNumero()).isEqualTo("150");
        assertThat(resultado).isEqualTo(respuesta);
        verify(nubefactPort).consultarGuia(consulta);
    }

    @Test
    void emitirGuia_DebeDelegarAlPuerto() {
        Guia guia = new Guia();
        RespuestaConsultaGuia res = new RespuestaConsultaGuia();
        when(nubefactPort.emitirGuia(guia)).thenReturn(res);

        RespuestaConsultaGuia resultado = nubefactService.emitirGuia(guia);

        assertThat(resultado).isEqualTo(res);
        verify(nubefactPort).emitirGuia(guia);
    }

    @Test
    void anularComprobante_DebeDelegarAlPuerto() {
        AnularComprobanteSunat peticion = new AnularComprobanteSunat();
        NubefactAnularComprobante respuesta = new NubefactAnularComprobante();
        when(nubefactPort.anularComprobante(peticion)).thenReturn(respuesta);

        NubefactAnularComprobante resultado = nubefactService.anularComprobante(peticion);

        assertThat(resultado).isEqualTo(respuesta);
        verify(nubefactPort).anularComprobante(peticion);
    }
}