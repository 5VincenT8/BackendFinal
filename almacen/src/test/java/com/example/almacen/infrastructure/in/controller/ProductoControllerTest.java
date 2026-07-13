package com.example.almacen.infrastructure.in.controller;

import com.example.almacen.application.ProductService;
import com.example.almacen.domain.exception.DuplicateProductException;
import com.example.almacen.domain.exception.ProductNotFoundException;
import com.example.almacen.domain.model.Product;
import com.example.almacen.domain.port.out.ProductPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoControllerTest {

    @Mock
    private ProductPort productPort;

    @InjectMocks
    private ProductService productService;

    private Product productBase;

    @BeforeEach
    void setUp() {
        // Preparamos un producto base para reutilizar en los tests
        productBase = new Product();
        productBase.setIdProduct(1L);
        productBase.setNombreProduct("GALLETAS OREO");
        productBase.setMarca("NABISCO");
        productBase.setPrecioUnidad(BigDecimal.valueOf(1.50));
    }

    // ==========================================
    // TESTS PARA: deleteById
    // ==========================================
    @Test
    void deleteById_CuandoExiste_DebeEliminar() {
        when(productPort.existsById(1L)).thenReturn(true);

        productService.deleteById(1L);

        verify(productPort, times(1)).deleteById(1L);
    }

    @Test
    void deleteById_CuandoNoExiste_DebeLanzarExcepcion() {
        when(productPort.existsById(1L)).thenReturn(false);

        assertThatThrownBy(() -> productService.deleteById(1L))
                .isInstanceOf(ProductNotFoundException.class);

        verify(productPort, never()).deleteById(any());
    }

    // ==========================================
    // TESTS PARA: findByIdProductos
    // ==========================================
    @Test
    void findByIdProductos_CuandoExiste_DebeRetornarProducto() {
        when(productPort.findByIdProductos(1L)).thenReturn(Optional.of(productBase));

        Product resultado = productService.findByIdProductos(1L);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getNombreProduct()).isEqualTo("GALLETAS OREO");
    }

    @Test
    void findByIdProductos_CuandoNoExiste_DebeLanzarExcepcion() {
        when(productPort.findByIdProductos(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.findByIdProductos(1L))
                .isInstanceOf(ProductNotFoundException.class);
    }

    // ==========================================
    // TESTS PARA: crear
    // ==========================================
    @Test
    void crear_DebeAsignarFechaCreacionYGuardar() {
        when(productPort.save(any(Product.class))).thenReturn(productBase);

        Product productNuevo = new Product();
        productNuevo.setNombreProduct("NUEVO PRODUCTO");

        Product resultado = productService.crear(productNuevo);

        assertThat(productNuevo.getFechaCreacionProduct()).isNotNull(); // Verifica que se seteó la fecha
        verify(productPort, times(1)).save(productNuevo);
    }

    // ==========================================
    // TESTS PARA: findByNombreProduct
    // ==========================================
    @Test
    void findByNombreProduct_ConTerminoValido_DebeBuscarEnMayusculas() {
        when(productPort.findByNombreProduct("ORE")).thenReturn(List.of(productBase));

        List<Product> resultados = productService.findByNombreProduct("ore"); // en minúsculas

        assertThat(resultados).hasSize(1);
        verify(productPort, times(1)).findByNombreProduct("ORE");
    }

    @Test
    void findByNombreProduct_ConTerminoCortoONulo_DebeRetornarListaVacia() {
        List<Product> resultadoNulo = productService.findByNombreProduct(null);
        List<Product> resultadoCorto = productService.findByNombreProduct("ab");

        assertThat(resultadoNulo).isEmpty();
        assertThat(resultadoCorto).isEmpty();
        verify(productPort, never()).findByNombreProduct(anyString()); // Nunca debe llamar a BD
    }

    // ==========================================
    // TESTS PARA: update
    // ==========================================
    @Test
    void update_CambioNombreValido_DebeGuardarLimpioEnMayusculas() {
        // Arrange
        Product productoActualizadoInfo = new Product();
        productoActualizadoInfo.setNombreProduct("   galletas  chocochip  ");
        productoActualizadoInfo.setMarca("  nabisco  ");

        when(productPort.findByIdProductos(1L)).thenReturn(Optional.of(productBase));
        when(productPort.existsByNombreProductAndMarca("GALLETAS CHOCOCHIP", "NABISCO")).thenReturn(false);
        when(productPort.save(any(Product.class))).thenAnswer(i -> i.getArguments()[0]);

        // Act
        Product resultado = productService.update(1L, productoActualizadoInfo);

        // Assert
        assertThat(resultado.getNombreProduct()).isEqualTo("GALLETAS CHOCOCHIP"); // Verifica limpieza y uppercase
        assertThat(resultado.getMarca()).isEqualTo("NABISCO");
        verify(productPort, times(1)).save(any(Product.class));
    }

    @Test
    void update_ConNombreYMarcaExistenteEnOtroProducto_DebeLanzarExcepcion() {
        // Arrange
        Product productoActualizadoInfo = new Product();
        productoActualizadoInfo.setNombreProduct("OTRA GALLETA");
        productoActualizadoInfo.setMarca("OTRA MARCA");

        when(productPort.findByIdProductos(1L)).thenReturn(Optional.of(productBase));
        when(productPort.existsByNombreProductAndMarca("OTRA GALLETA", "OTRA MARCA")).thenReturn(true);

        // Act & Assert
        assertThatThrownBy(() -> productService.update(1L, productoActualizadoInfo))
                .isInstanceOf(DuplicateProductException.class);

        verify(productPort, never()).save(any());
    }

    @Test
    void update_MismoNombreYMarca_NoDebeValidarDuplicados() {
        // Arrange
        Product productoMismoNombre = new Product();
        productoMismoNombre.setNombreProduct("GALLETAS OREO"); // Igual que la base
        productoMismoNombre.setMarca("NABISCO"); // Igual que la base
        productoMismoNombre.setPrecioUnidad(BigDecimal.valueOf(2.00)); // Solo cambiamos precio

        when(productPort.findByIdProductos(1L)).thenReturn(Optional.of(productBase));
        when(productPort.save(any(Product.class))).thenReturn(productoMismoNombre);

        // Act
        productService.update(1L, productoMismoNombre);

        // Assert
        verify(productPort, never()).existsByNombreProductAndMarca(anyString(), anyString());
        verify(productPort, times(1)).save(any(Product.class));
    }
}