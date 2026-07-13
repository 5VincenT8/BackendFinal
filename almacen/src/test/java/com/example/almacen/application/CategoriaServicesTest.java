package com.example.almacen.application;

import com.example.almacen.domain.model.Categoria;
import com.example.almacen.domain.port.out.CategoriaPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoriaServicesTest {

    @Mock
    private CategoriaPort categoriaPort;

    @InjectMocks
    private CategoriaServices categoriaServices;

    private Categoria categoriaBase;

    @BeforeEach
    void setUp() {
        categoriaBase = new Categoria();
        categoriaBase.setIdCategoria(1L);
        categoriaBase.setNombreCategoria("MATERIALES DE RESTAURACION");
    }

    @Test
    void crearCategoria_DebeGuardarCorrectamente() {
        // Arrange
        when(categoriaPort.saveCategoria(any(Categoria.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Categoria resultado = categoriaServices.crearCategoria(categoriaBase);

        // Assert
        assertThat(resultado).isNotNull();
        assertThat(resultado.getNombreCategoria()).isEqualTo("MATERIALES DE RESTAURACION");
        verify(categoriaPort, times(1)).saveCategoria(categoriaBase);
    }
}