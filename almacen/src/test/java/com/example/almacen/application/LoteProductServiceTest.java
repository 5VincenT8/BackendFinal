package com.example.almacen.application;

import com.example.almacen.domain.exception.LoteProductNotFoundException;
import com.example.almacen.domain.model.LoteProduct;
import com.example.almacen.domain.port.out.LoteProductoPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoteProductServiceTest {

    @Mock
    private LoteProductoPort loteProductoPort;

    @InjectMocks
    private LoteProductService loteProductService;

    private LoteProduct loteBase;

    @BeforeEach
    void setUp() {
        // Preparamos un lote real odontológico (Ej: Lote de Anestesia)
        loteBase = LoteProduct.builder()
                .idProduct(10L) // ID del producto (Anestesia Lidocaína)
                .idLote(500L)   // ID de este lote específico
                .fechaVencimiento(LocalDate.now().plusYears(2)) // Vence en 2 años
                .stockLoteUnidad(50) // 50 cartuchos sueltos
                .stockLoteCaja(BigDecimal.valueOf(10.0)) // 10 cajas enteras
                .stockLoteCajon(BigDecimal.valueOf(2.0)) // 2 bultos/cajones
                .fechaCreacionLote(LocalDateTime.now().minusDays(1))
                .build();
    }

    // ==========================================
    // TESTS PARA: deleteByIdProductAndIdLote
    // ==========================================

    @Test
    void deleteByIdProductAndIdLote_CuandoElLoteExiste_DebeEliminarlo() {
        // Arrange
        Long idProducto = 10L;
        Long idLote = 500L;
        when(loteProductoPort.existesByIdProductAndIdLote(idProducto, idLote)).thenReturn(true);

        // Act
        loteProductService.deleteByIdProductAndIdLote(idProducto, idLote);

        // Assert
        verify(loteProductoPort, times(1)).deleteByIdProductAndIdLote(idProducto, idLote);
    }

    @Test
    void deleteByIdProductAndIdLote_CuandoElLoteNoExiste_DebeLanzarExcepcion() {
        // Arrange
        Long idProducto = 10L;
        Long idLote = 500L;
        when(loteProductoPort.existesByIdProductAndIdLote(idProducto, idLote)).thenReturn(false);

        // Act & Assert
        assertThatThrownBy(() -> loteProductService.deleteByIdProductAndIdLote(idProducto, idLote))
                .isInstanceOf(LoteProductNotFoundException.class)
                .hasMessageContaining("10")
                .hasMessageContaining("500");

        // Verificamos que no se intentó eliminar en la base de datos
        verify(loteProductoPort, never()).deleteByIdProductAndIdLote(anyLong(), anyLong());
    }

    // ==========================================
    // TESTS PARA: actualizarStock
    // ==========================================

    @Test
    void actualizarStock_ConStockPositivo_DebeActualizarEnBD() {
        // Arrange
        Long idProducto = 10L;
        Long idLote = 500L;
        Integer nuevoStockUnidades = 45; // Se consumieron 5 unidades en clínica

        // Act
        loteProductService.actualizarStock(idProducto, idLote, nuevoStockUnidades);

        // Assert
        verify(loteProductoPort, times(1)).actualizarStock(idProducto, idLote, nuevoStockUnidades);
    }

    @Test
    void actualizarStock_ConStockCero_DebePermitirActualizacion() {
        // Arrange
        Long idProducto = 10L;
        Long idLote = 500L;
        Integer nuevoStockUnidades = 0; // El lote se agotó completamente

        // Act
        loteProductService.actualizarStock(idProducto, idLote, nuevoStockUnidades);

        // Assert
        verify(loteProductoPort, times(1)).actualizarStock(idProducto, idLote, nuevoStockUnidades);
    }

    @Test
    void actualizarStock_ConStockNegativo_DebeLanzarExcepcion() {
        // Arrange
        Long idProducto = 10L;
        Long idLote = 500L;
        Integer nuevoStockInvalido = -2; // Error de sistema o de digitación

        // Act & Assert
        assertThatThrownBy(() -> loteProductService.actualizarStock(idProducto, idLote, nuevoStockInvalido))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("El stock no puede ser negativo")
                .hasMessageContaining("10"); // El mensaje de error debe incluir el ID del producto

        verify(loteProductoPort, never()).actualizarStock(anyLong(), anyLong(), anyInt());
    }

    // ==========================================
    // TESTS PARA: crearLote
    // ==========================================

    @Test
    void crearLote_DebeAsignarFechaDeCreacionActualYGuardar() {
        // Arrange
        LoteProduct nuevoLoteIngreso = new LoteProduct();
        nuevoLoteIngreso.setIdProduct(12L); // Ej: Agujas dentales
        nuevoLoteIngreso.setFechaVencimiento(LocalDate.now().plusMonths(6));

        // Simulamos que el puerto devuelve el mismo objeto al guardarlo
        when(loteProductoPort.saveLote(any(LoteProduct.class))).thenAnswer(i -> i.getArgument(0));

        // Act
        LoteProduct loteGuardado = loteProductService.crearLote(nuevoLoteIngreso);

        // Assert
        // Verificamos que la fecha de creación se asignó justo antes de guardar
        assertThat(loteGuardado.getFechaCreacionLote()).isNotNull();
        // Tiene que ser una fecha/hora del pasado reciente (milisegundos atrás) o exactamente ahora
        assertThat(loteGuardado.getFechaCreacionLote()).isBeforeOrEqualTo(LocalDateTime.now());

        verify(loteProductoPort, times(1)).saveLote(nuevoLoteIngreso);
    }
}