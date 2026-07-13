package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.exception.CategoryNotFoundException;
import com.example.almacen.domain.exception.DuplicateProductException;
import com.example.almacen.domain.model.Product;
import com.example.almacen.infrastructure.out.entity.ProductJpaEntity;
import com.example.almacen.infrastructure.out.repository.CategoriaJpaRepository;
import com.example.almacen.infrastructure.out.repository.ProductJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductPersistenceAdapterTest {

    @Mock private ProductJpaRepository jpaRepository;
    @Mock private CategoriaJpaRepository categoriaJpaRepository;

    @InjectMocks
    private ProductPersistenceAdapter adapter;

    @Test
    void save_DebeNormalizarYGuardar_CuandoDatosSonCorrectos() {
        // 1. Arrange
        Product product = new Product(null, "  resina   dental ", " 3m ", "Desc", 1L,
                BigDecimal.TEN, BigDecimal.TEN, BigDecimal.TEN, 10L, 5L, LocalDateTime.now());

        when(jpaRepository.existsByNombreAndMarca("RESINA DENTAL", "3M")).thenReturn(false);
        when(categoriaJpaRepository.existsByIdCategoria(1L)).thenReturn(true);
        when(jpaRepository.save(any(ProductJpaEntity.class))).thenAnswer(i -> i.getArguments()[0]);

        // 2. Act
        Product saved = adapter.save(product);

        // 3. Assert
        assertThat(saved.getNombreProduct()).isEqualTo("RESINA DENTAL");
        assertThat(saved.getMarca()).isEqualTo("3M");
        verify(jpaRepository, times(1)).save(any(ProductJpaEntity.class));
    }

    @Test
    void save_DebeLanzarExcepcion_CuandoProductoDuplicado() {
        Product product = new Product(null, "Resina", "3M", "Desc", 1L,
                null, null, null, null, null, null);
        when(jpaRepository.existsByNombreAndMarca(anyString(), anyString())).thenReturn(true);

        assertThrows(DuplicateProductException.class, () -> adapter.save(product));
    }

    @Test
    void save_DebeLanzarExcepcion_CuandoCategoriaNoExiste() {
        Product product = new Product(null, "Resina", "3M", "Desc",
                99L, null, null, null, null, null, null);
        when(jpaRepository.existsByNombreAndMarca(anyString(), anyString())).thenReturn(false);
        when(categoriaJpaRepository.existsByIdCategoria(99L)).thenReturn(false);

        assertThrows(CategoryNotFoundException.class, () -> adapter.save(product));
    }
}