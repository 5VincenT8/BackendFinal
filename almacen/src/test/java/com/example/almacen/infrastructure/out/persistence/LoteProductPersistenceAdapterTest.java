package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.exception.DuplicateLoteException;
import com.example.almacen.domain.model.LoteProduct;
import com.example.almacen.infrastructure.out.entity.LoteProductJpaEntity;
import com.example.almacen.infrastructure.out.repository.LoteProductJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoteProductPersistenceAdapterTest {

    @Mock
    private LoteProductJpaRepository repository;

    @InjectMocks
    private LoteProductPersistenceAdapter adapter;

    @Test
    void saveLote_DebeGuardarExitosamente_CuandoNoExisteDuplicado() {
        // Arrange
        LoteProduct dominio = new LoteProduct();
        dominio.setIdProduct(1L);
        dominio.setIdLote(10L);
        dominio.setStockLoteUnidad(100);

        when(repository.existsByIdProductAndIdLote(1L, 10L)).thenReturn(false);
        when(repository.save(any(LoteProductJpaEntity.class))).thenAnswer(i -> i.getArguments()[0]);

        // Act
        LoteProduct resultado = adapter.saveLote(dominio);

        // Assert
        assertThat(resultado.getStockLoteUnidad()).isEqualTo(100);
        verify(repository, times(1)).save(any(LoteProductJpaEntity.class));
    }

    @Test
    void saveLote_DebeLanzarExcepcion_CuandoLoteYaExiste() {
        LoteProduct dominio = new LoteProduct();
        dominio.setIdProduct(1L);
        dominio.setIdLote(10L);

        when(repository.existsByIdProductAndIdLote(1L, 10L)).thenReturn(true);

        assertThrows(DuplicateLoteException.class, () -> adapter.saveLote(dominio));
    }

    @Test
    void obtenerStockTotal_DebeRetornarCero_CuandoRepositorioRetornaNull() {
        when(repository.sumStockByProductId(1L)).thenReturn(null);

        Integer stock = adapter.obtenerStockTotal(1L);

        assertThat(stock).isEqualTo(0);
    }
}