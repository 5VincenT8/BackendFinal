package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.exception.DuplicateCategoryException;
import com.example.almacen.domain.model.Categoria;
import com.example.almacen.infrastructure.out.entity.CategoriaJpaEntity;
import com.example.almacen.infrastructure.out.repository.CategoriaJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoriaPersistenceAdapterTest {

    @Mock
    private CategoriaJpaRepository repository;

    @InjectMocks
    private CategoriaPersistenceAdapter adapter;

    @Test
    void saveCategoria_DebeNormalizarYGuardarCategoriaOdontologica() {
        // Arrange: Simulamos una entrada "sucia" común en el registro rápido
        Categoria cat = new Categoria(null, "  resinas   dentales ");

        // El repositorio no debe encontrar duplicado para el nombre normalizado
        when(repository.existsByNombreCategoria("RESINAS DENTALES")).thenReturn(false);

        // Simulamos el guardado exitoso
        when(repository.save(any(CategoriaJpaEntity.class)))
                .thenAnswer(i -> i.getArguments()[0]);

        // Act
        Categoria saved = adapter.saveCategoria(cat);

        // Assert
        assertThat(saved.getNombreCategoria()).isEqualTo("RESINAS DENTALES");
        verify(repository, times(1)).save(any(CategoriaJpaEntity.class));
    }

    @Test
    void saveCategoria_DebeLanzarExcepcion_CuandoCategoriaYaExiste() {
        // Arrange: Intentar registrar una categoría que ya está en el sistema
        Categoria cat = new Categoria(null, "Anestesia");
        when(repository.existsByNombreCategoria("ANESTESIA")).thenReturn(true);

        // Act & Assert
        assertThrows(DuplicateCategoryException.class, () -> adapter.saveCategoria(cat));
    }
}