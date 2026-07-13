package com.example.almacen.application;

import com.example.almacen.domain.model.InventarioLote;
import com.example.almacen.domain.model.LoteProduct;
import com.example.almacen.domain.model.ProductStock;
import com.example.almacen.domain.port.out.InventarioPort;
import com.example.almacen.domain.port.out.LoteProductoPort;
import com.example.almacen.domain.port.out.ProductPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InventarioServicesTest {

    @Mock private LoteProductoPort loteProductoPort;
    @Mock private ProductPort productPort;
    @Mock private InventarioPort inventarioPort;

    @InjectMocks
    private InventarioServices inventarioServices;

    private InventarioLote loteBase;

    @BeforeEach
    void setUp() {
        loteBase = new InventarioLote();
        loteBase.setIdProduct(1L);
        loteBase.setIdLote(100L);
    }

    // ==========================================
    // TESTS PARA: buscarLote
    // ==========================================
    @Test
    void buscarLote_DebeDelegarAlPuerto() {
        LoteProduct loteEsperado = new LoteProduct();
        when(inventarioPort.buscarLote(1L, 100L)).thenReturn(loteEsperado);

        LoteProduct resultado = inventarioServices.buscarLote(1L, 100L);

        assertThat(resultado).isEqualTo(loteEsperado);
        verify(inventarioPort, times(1)).buscarLote(1L, 100L);
    }

    // ==========================================
    // TESTS PARA: devolverStock
    // ==========================================
    @Test
    void devolverStock_DebeDelegarAlPuerto() {
        inventarioServices.devolverStock(1L, 100L, 5);
        verify(inventarioPort, times(1)).devolverStock(1L, 100L, 5);
    }

    // ==========================================
    // TESTS PARA: findLotesProximosAVencer
    // ==========================================
    @Test
    void findLotesProximosAVencer_DebeCalcularFechaCorrectaYDelegar() {
        // Arrange: Pedimos lotes que vencen en 30 días
        int dias = 30;
        LocalDate fechaEsperada = LocalDate.now().plusDays(dias);

        when(inventarioPort.findLotesProximosAVencer(fechaEsperada)).thenReturn(List.of(loteBase));

        // Act
        List<InventarioLote> resultados = inventarioServices.findLotesProximosAVencer(dias);

        // Assert
        assertThat(resultados).hasSize(1);
        verify(inventarioPort, times(1)).findLotesProximosAVencer(fechaEsperada);
    }

    // ==========================================
    // TESTS PARA: Reportes y Listados
    // ==========================================
    @Test
    void findAllLotesVencidos_DebeRetornarLista() {
        when(inventarioPort.findAllLotesVencidos()).thenReturn(List.of(loteBase));

        List<InventarioLote> resultados = inventarioServices.findAllLotesVencidos();

        assertThat(resultados).isNotEmpty();
        verify(inventarioPort, times(1)).findAllLotesVencidos();
    }

    @Test
    void obtenerReporteGeneral_DebeRetornarStock() {
        ProductStock stock = new ProductStock();
        when(inventarioPort.obtenerReporteGeneral()).thenReturn(List.of(stock));

        List<ProductStock> resultado = inventarioServices.obtenerReporteGeneral();

        assertThat(resultado).hasSize(1);
        verify(inventarioPort, times(1)).obtenerReporteGeneral();
    }
}