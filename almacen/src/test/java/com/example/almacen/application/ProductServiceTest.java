package com.example.almacen.application;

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
class ProductServiceTest {

    @Mock
    private ProductPort productPort;

    @InjectMocks
    private ProductService productService;

    private Product productBase;

    @BeforeEach
    void setUp() {
        // Preparamos un producto odontológico real para las pruebas
        productBase = Product.builder()
                .idProduct(1L)
                .nombreProduct("RESINA COMPUESTA Z350")
                .marca("3M")
                .descripcion("Resina universal jeringa 4g color A2")
                .idCategoria(5L) // Asumiendo que 5 es "Materiales de Restauración"
                .precioUnidad(BigDecimal.valueOf(150.00))
                .precioCaja(BigDecimal.valueOf(1400.00)) // Caja de 10 jeringas
                .precioCajon(BigDecimal.valueOf(5000.00))
                .unidad_caja(10L)
                .caja_cajon(4L)
                .build();
    }

    // ==========================================
    // TESTS PARA: deleteById
    // ==========================================
    @Test
    void deleteById_CuandoElInsumoExiste_DebeEliminarlo() {
        when(productPort.existsById(1L)).thenReturn(true);

        productService.deleteById(1L);

        verify(productPort, times(1)).deleteById(1L);
    }

    @Test
    void deleteById_CuandoElInsumoNoExiste_DebeLanzarExcepcion() {
        when(productPort.existsById(1L)).thenReturn(false);

        assertThatThrownBy(() -> productService.deleteById(1L))
                .isInstanceOf(ProductNotFoundException.class)
                .hasMessageContaining("1");

        verify(productPort, never()).deleteById(anyLong());
    }

    // ==========================================
    // TESTS PARA: update
    // ==========================================
    @Test
    void update_ConNombreYMarcaDiferentesYValidos_DebeFormatearYGuardar() {
        // Arrange
        Product productoConNuevosDatos = new Product();
        // Simulamos que el usuario metió espacios extra y minúsculas
        productoConNuevosDatos.setNombreProduct("  resina   fluida  ");
        productoConNuevosDatos.setMarca("  dentsply  ");
        productoConNuevosDatos.setPrecioUnidad(BigDecimal.valueOf(120.00));

        when(productPort.findByIdProductos(1L)).thenReturn(Optional.of(productBase));
        when(productPort.existsByNombreProductAndMarca("RESINA FLUIDA", "DENTSPLY")).thenReturn(false);
        when(productPort.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Product resultado = productService.update(1L, productoConNuevosDatos);

        // Assert
        assertThat(resultado.getNombreProduct()).isEqualTo("RESINA FLUIDA"); // Formateado correctamente
        assertThat(resultado.getMarca()).isEqualTo("DENTSPLY");
        assertThat(resultado.getPrecioUnidad()).isEqualTo(BigDecimal.valueOf(120.00));
        verify(productPort, times(1)).save(any(Product.class));
    }

    @Test
    void update_ConNombreYMarcaDiferentesPeroYaExisten_DebeLanzarExcepcionDuplicado() {
        // Arrange: Intentamos cambiar el nombre a un producto que ya tenemos registrado
        Product productoDuplicadoInfo = new Product();
        productoDuplicadoInfo.setNombreProduct("ANESTESIA LIDOCAINA 2%");
        productoDuplicadoInfo.setMarca("SEPTODONT");

        when(productPort.findByIdProductos(1L)).thenReturn(Optional.of(productBase));
        when(productPort.existsByNombreProductAndMarca("ANESTESIA LIDOCAINA 2%", "SEPTODONT")).thenReturn(true);

        // Act & Assert
        assertThatThrownBy(() -> productService.update(1L, productoDuplicadoInfo))
                .isInstanceOf(DuplicateProductException.class)
                .hasMessageContaining("ANESTESIA LIDOCAINA 2%")
                .hasMessageContaining("SEPTODONT");

        verify(productPort, never()).save(any());
    }

    @Test
    void update_MismoNombreYMarca_NoDebeBuscarDuplicados() {
        // Arrange: Actualizamos solo el precio porque subió, mantenemos mismo nombre y marca
        Product mismosDatos = new Product();
        mismosDatos.setNombreProduct("RESINA COMPUESTA Z350"); // Igual a productBase
        mismosDatos.setMarca("3M"); // Igual a productBase
        mismosDatos.setPrecioUnidad(BigDecimal.valueOf(165.00)); // Precio nuevo

        when(productPort.findByIdProductos(1L)).thenReturn(Optional.of(productBase));
        when(productPort.save(any(Product.class))).thenReturn(mismosDatos);

        // Act
        productService.update(1L, mismosDatos);

        // Assert
        verify(productPort, never()).existsByNombreProductAndMarca(anyString(), anyString()); // No debe saltar error de duplicado
        verify(productPort, times(1)).save(any(Product.class));
    }

    @Test
    void update_InsumoNoExistente_DebeLanzarExcepcion() {
        Product datosActualizar = new Product();
        when(productPort.findByIdProductos(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.update(99L, datosActualizar))
                .isInstanceOf(ProductNotFoundException.class);
    }

    // ==========================================
    // TESTS PARA: findAllProduct
    // ==========================================
    @Test
    void findAllProduct_DebeRetornarListaDeProductos() {
        when(productPort.findAllProduct()).thenReturn(List.of(productBase));

        List<Product> resultados = productService.findAllProduct();

        assertThat(resultados).hasSize(1);
        verify(productPort, times(1)).findAllProduct();
    }

    // ==========================================
    // TESTS PARA: findByNombreProduct
    // ==========================================
    @Test
    void findByNombreProduct_ConTerminoValido_DebeBuscarEnMayusculas() {
        when(productPort.findByNombreProduct("RES")).thenReturn(List.of(productBase));

        // Act: Enviamos texto desordenado
        List<Product> resultados = productService.findByNombreProduct(" res ");

        // Assert
        assertThat(resultados).hasSize(1);
        verify(productPort, times(1)).findByNombreProduct("RES"); // Se busca limpio y en mayúsculas
    }

    @Test
    void findByNombreProduct_ConTerminoCortoONulo_DebeRetornarVacioSinLlamarBD() {
        List<Product> resultadoNulo = productService.findByNombreProduct(null);
        List<Product> resultadoCorto = productService.findByNombreProduct("ag"); // Ej. intentando buscar "aguja"

        assertThat(resultadoNulo).isEmpty();
        assertThat(resultadoCorto).isEmpty();
        verify(productPort, never()).findByNombreProduct(anyString()); // Evitamos queries inútiles a la base de datos
    }

    // ==========================================
    // TESTS PARA: findByIdProductos
    // ==========================================
    @Test
    void findByIdProductos_CuandoExiste_DebeRetornarProducto() {
        when(productPort.findByIdProductos(1L)).thenReturn(Optional.of(productBase));

        Product resultado = productService.findByIdProductos(1L);

        assertThat(resultado.getNombreProduct()).isEqualTo("RESINA COMPUESTA Z350");
    }

    @Test
    void findByIdProductos_CuandoNoExiste_DebeLanzarExcepcion() {
        when(productPort.findByIdProductos(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.findByIdProductos(99L))
                .isInstanceOf(ProductNotFoundException.class);
    }

    // ==========================================
    // TESTS PARA: crear
    // ==========================================
    @Test
    void crear_DebeAsignarFechaCreacionYGuardar() {
        Product nuevoProducto = new Product();
        nuevoProducto.setNombreProduct("IONOMERO DE VIDRIO");

        when(productPort.save(any(Product.class))).thenAnswer(i -> i.getArgument(0));

        Product resultado = productService.crear(nuevoProducto);

        assertThat(resultado.getFechaCreacionProduct()).isNotNull();
        verify(productPort, times(1)).save(nuevoProducto);
    }
}