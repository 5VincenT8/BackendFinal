package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.exception.LoteProductNotFoundException;
import com.example.almacen.domain.model.LoteProduct;
import com.example.almacen.infrastructure.out.entity.LoteProductJpaEntity;
import com.example.almacen.infrastructure.out.entity.LoteProductId;
import com.example.almacen.infrastructure.out.repository.InventarioJpaRepository;
import com.example.almacen.infrastructure.out.repository.LoteProductJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InventarioProductPersistenceAdapterTest {

    @Mock private InventarioJpaRepository inventarioJpaRepository;
    @Mock private LoteProductJpaRepository loteProductJpaRepository;

    @InjectMocks
    private InventarioProductPersistenceAdapter adapter;

    @Test
    void devolverStock_DebeIncrementarStockCorrectamente() {
        // Arrange
        LoteProductId id = new LoteProductId(1L, 100L);
        LoteProductJpaEntity entity = new LoteProductJpaEntity();
        entity.setStockLote(50);
        when(loteProductJpaRepository.findById(any(LoteProductId.class))).thenReturn(Optional.of(entity));

        // Act
        adapter.devolverStock(1L, 100L, 20);

        // Assert
        assertThat(entity.getStockLote()).isEqualTo(70);
        verify(loteProductJpaRepository).save(entity);
    }

    @Test
    void descontarStock_DebeLlamarUpdateConStockCalculado() {
        // Arrange
        LoteProductId id = new LoteProductId(1L, 100L);
        LoteProductJpaEntity entity = new LoteProductJpaEntity();
        entity.setStockLote(50);
        when(loteProductJpaRepository.findById(any(LoteProductId.class))).thenReturn(Optional.of(entity));

        // Act
        adapter.descontarStock(1L, 100L, 10);

        // Assert
        verify(loteProductJpaRepository).updateStock(1L, 100L, 40);
    }

    @Test
    void descontarStock_DebeLanzarExcepcion_CuandoLoteNoExiste() {
        when(loteProductJpaRepository.findById(any())).thenReturn(Optional.empty());

        assertThrows(LoteProductNotFoundException.class,
                () -> adapter.descontarStock(1L, 100L, 10));
    }

    @Test
    void buscarLote_DebeRetornarDominio_CuandoLoteExiste() {
        LoteProductJpaEntity entity = new LoteProductJpaEntity();
        entity.setIdProduct(1L);
        entity.setIdLote(100L);
        entity.setStockLote(30);

        when(loteProductJpaRepository.findById(any())).thenReturn(Optional.of(entity));

        LoteProduct result = adapter.buscarLote(1L, 100L);

        assertThat(result.getIdProduct()).isEqualTo(1L);
        assertThat(result.getStockLoteUnidad()).isEqualTo(30);
    }
}