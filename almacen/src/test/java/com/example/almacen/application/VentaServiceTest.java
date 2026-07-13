package com.example.almacen.application;

import com.example.almacen.domain.exception.VentaFailException;
import com.example.almacen.domain.model.*;
import com.example.almacen.domain.port.out.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VentaServiceTest {

    @Mock
    private VentaPort ventaPort;
    @Mock
    private NumeracionPort numeracionPort;
    @Mock
    private InventarioPort inventarioPort;
    @Mock
    private ProductPort productoPort;
    @Mock
    private TipoBoletaPort tipoBoletaPort;

    @InjectMocks
    private VentaService ventaService;

    private Venta ventaBase;
    private Product productoOdontologico;
    private LoteProduct loteBase;
    private TipoBoleta tipoBoleta;
    private NumeracionComprobante numeracionComprobante;

    @BeforeEach
    void setUp() {
        // 1. Producto: Guantes de Látex (1 caja = 100 unidades, 1 cajón = 10 cajas)
        productoOdontologico = Product.builder()
                .idProduct(1L)
                .nombreProduct("GUANTES DE LATEX TALLA M")
                .precioUnidad(BigDecimal.valueOf(0.50))
                .precioCaja(BigDecimal.valueOf(45.00))
                .precioCajon(BigDecimal.valueOf(400.00))
                .unidad_caja(100L)
                .caja_cajon(10L)
                .build();

        // 2. Lote con stock disponible y fecha válida
        loteBase = LoteProduct.builder()
                .idProduct(1L)
                .idLote(100L)
                .stockLoteUnidad(500) // Hay 500 guantes sueltos equivalentes en este lote
                .fechaVencimiento(LocalDate.now().plusYears(1))
                .build();

        // 3. Tipo de Boleta y Numeración
        tipoBoleta = new TipoBoleta(1, TipoBoletaNombre.BOLETA);
        numeracionComprobante = new NumeracionComprobante(1L, tipoBoleta, "B001", 150);

        // 4. Detalle de venta (Ej: Vendiendo 2 cajas de guantes)
        DetallesVenta detalle = new DetallesVenta();
        detalle.setIdProducto(1L);
        detalle.setIdLote(100L); // Asignado para pruebas de anulación
        detalle.setTipoUnidad("CAJA");
        detalle.setCantProducto(2);
        detalle.setPrecioUnitario(BigDecimal.valueOf(45.00));

        // 5. Venta Base
        ventaBase = new Venta();
        ventaBase.setIdVenta(10L);
        ventaBase.setTipoBoleta(tipoBoleta);
        ventaBase.setEstado("EMITIDO");
        ventaBase.setMontoTotal(BigDecimal.valueOf(90.00));
        ventaBase.setMontoGravado(BigDecimal.valueOf(76.27));
        ventaBase.setMontoIgv(BigDecimal.valueOf(13.73));

        List<DetallesVenta> detalles = new ArrayList<>();
        detalles.add(detalle);
        ventaBase.setDetallesVentas(detalles);
    }

    // ==========================================
    // TESTS PARA: findByIdVenta
    // ==========================================
    @Test
    void findByIdVenta_CuandoExiste_DebeRetornarVenta() {
        when(ventaPort.findByIdVenta(10L)).thenReturn(Optional.of(ventaBase));

        Venta resultado = ventaService.findByIdVenta(10L);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getIdVenta()).isEqualTo(10L);
    }

    @Test
    void findByIdVenta_CuandoNoExiste_DebeLanzarExcepcion() {
        when(ventaPort.findByIdVenta(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> ventaService.findByIdVenta(99L))
                .isInstanceOf(VentaFailException.class)
                .hasMessageContaining("Venta no encontrada");
    }

    // ==========================================
    // TESTS PARA: anularVenta
    // ==========================================
    @Test
    void anularVenta_VentaValida_DebeGenerarNotaDeCreditoYDevolverStock() {
        // Arrange
        TipoBoleta tipoNC = new TipoBoleta(4, TipoBoletaNombre.NOTA_CREDITO_BOLETA);
        NumeracionComprobante numNC = new NumeracionComprobante(2L, tipoNC, "BC01", 5);

        when(ventaPort.findByIdVenta(10L)).thenReturn(Optional.of(ventaBase));
        when(inventarioPort.buscarLote(1L, 100L)).thenReturn(loteBase);
        when(numeracionPort.buscarPorTipoForUpdate(TipoBoletaNombre.NOTA_CREDITO_BOLETA)).thenReturn(Optional.of(numNC));
        when(tipoBoletaPort.findByNombre(TipoBoletaNombre.NOTA_CREDITO_BOLETA)).thenReturn(Optional.of(tipoNC));

        // Act
        ventaService.anularVenta(10L);

        // Assert
        verify(inventarioPort, times(1)).devolverStock(1L, 100L, 2); // Devuelve las 2 cajas
        verify(ventaPort, times(2)).saveVenta(any(Venta.class)); // 1 para la NC, 1 para actualizar la venta original
        assertThat(ventaBase.getEstado()).isEqualTo("ANULADO");
    }

    @Test
    void anularVenta_LoteVencido_DebeLanzarExcepcion() {
        // Arrange: Simulamos que los guantes ya vencieron
        loteBase.setFechaVencimiento(LocalDate.now().minusDays(5));

        when(ventaPort.findByIdVenta(10L)).thenReturn(Optional.of(ventaBase));
        when(inventarioPort.buscarLote(1L, 100L)).thenReturn(loteBase);

        // Act & Assert
        assertThatThrownBy(() -> ventaService.anularVenta(10L))
                .isInstanceOf(VentaFailException.class)
                .hasMessageContaining("ya ha vencido");

        verify(inventarioPort, never()).devolverStock(anyLong(), anyLong(), anyInt());
    }

    @Test
    void anularVenta_VentaYaAnulada_DebeLanzarExcepcion() {
        ventaBase.setEstado("ANULADO");
        when(ventaPort.findByIdVenta(10L)).thenReturn(Optional.of(ventaBase));

        assertThatThrownBy(() -> ventaService.anularVenta(10L))
                .isInstanceOf(VentaFailException.class)
                .hasMessageContaining("ya está anulada");
    }

    // ==========================================
    // TESTS PARA: crearVenta
    // ==========================================
    @Test
    void crearVenta_ConStockSuficiente_DebeProcesarDescuentosYCalcularTotales() {
        // Arrange
        // Detalle original sin lote asignado (el sistema debe asignarlo)
        Venta nuevaVenta = new Venta();
        nuevaVenta.setTipoBoleta(new TipoBoleta(1, TipoBoletaNombre.BOLETA));

        DetallesVenta peticionDetalle = new DetallesVenta();
        peticionDetalle.setIdProducto(1L);
        peticionDetalle.setTipoUnidad("UNIDAD");
        peticionDetalle.setCantProducto(10); // Compran 10 guantes sueltos

        List<DetallesVenta> listaPeticion = new ArrayList<>();
        listaPeticion.add(peticionDetalle);
        nuevaVenta.setDetallesVentas(listaPeticion);

        when(tipoBoletaPort.findById(1)).thenReturn(Optional.of(tipoBoleta));
        when(productoPort.findByIdProductos(1L)).thenReturn(Optional.of(productoOdontologico));
        when(inventarioPort.findLotesAptos(1L)).thenReturn(List.of(loteBase));
        when(numeracionPort.buscarPorTipo(TipoBoletaNombre.BOLETA)).thenReturn(Optional.of(numeracionComprobante));
        when(ventaPort.saveVenta(any(Venta.class))).thenAnswer(i -> i.getArgument(0));

        // Act
        Venta ventaGuardada = ventaService.crearVenta(nuevaVenta);

        // Assert
        // Verifica que se descontó el stock del inventario
        verify(inventarioPort, times(1)).descontarStock(1L, 100L, 10);
        // Verifica que la numeración avanzó
        verify(numeracionPort, times(1)).actualizar(any(NumeracionComprobante.class));
        assertThat(numeracionComprobante.getUltimoNumero()).isEqualTo(151);

        // Verifica los totales calculados: 10 unidades x 0.50 = 5.00 total
        assertThat(ventaGuardada.getMontoTotal()).isEqualByComparingTo(BigDecimal.valueOf(5.00));
        assertThat(ventaGuardada.getEstado()).isEqualTo("REGISTRADO");
        assertThat(ventaGuardada.getSerie()).isEqualTo("B001");
        assertThat(ventaGuardada.getCorrelativo()).isEqualTo(151);
    }

    @Test
    void crearVenta_StockInsuficiente_DebeLanzarExcepcion() {
        // Arrange
        Venta nuevaVenta = new Venta();
        nuevaVenta.setTipoBoleta(tipoBoleta);

        DetallesVenta peticionDetalle = new DetallesVenta();
        peticionDetalle.setIdProducto(1L);
        peticionDetalle.setTipoUnidad("CAJA");
        peticionDetalle.setCantProducto(10); // Pidieron 10 Cajas (1000 unidades)
        nuevaVenta.setDetallesVentas(List.of(peticionDetalle));

        // El lote solo tiene 500 unidades
        loteBase.setStockLoteUnidad(500);

        when(tipoBoletaPort.findById(1)).thenReturn(Optional.of(tipoBoleta));
        when(productoPort.findByIdProductos(1L)).thenReturn(Optional.of(productoOdontologico));
        when(inventarioPort.findLotesAptos(1L)).thenReturn(List.of(loteBase));

        // Act & Assert
        assertThatThrownBy(() -> ventaService.crearVenta(nuevaVenta))
                .isInstanceOf(VentaFailException.class)
                .hasMessageContaining("Stock insuficiente");
    }

    @Test
    void crearVenta_TipoUnidadInvalido_DebeLanzarExcepcion() {
        // Arrange
        Venta nuevaVenta = new Venta();
        nuevaVenta.setTipoBoleta(tipoBoleta);

        DetallesVenta peticionDetalle = new DetallesVenta();
        peticionDetalle.setIdProducto(1L);
        peticionDetalle.setTipoUnidad("LITRO"); // Unidad no reconocida
        peticionDetalle.setCantProducto(2);
        nuevaVenta.setDetallesVentas(List.of(peticionDetalle));

        when(tipoBoletaPort.findById(1)).thenReturn(Optional.of(tipoBoleta));
        when(productoPort.findByIdProductos(1L)).thenReturn(Optional.of(productoOdontologico));

        // Act & Assert
        assertThatThrownBy(() -> ventaService.crearVenta(nuevaVenta))
                .isInstanceOf(VentaFailException.class)
                .hasMessageContaining("Las unidades del productoes invalida");
    }
}