package com.example.almacen.infrastructure.out.repository;

import com.example.almacen.domain.model.InventarioLote;
import com.example.almacen.infrastructure.in.dto.Response.InventarioLoteResponse;
import com.example.almacen.infrastructure.out.entity.CategoriaJpaEntity;
import com.example.almacen.infrastructure.out.entity.LoteProductJpaEntity;
import com.example.almacen.infrastructure.out.entity.ProductJpaEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class InventarioJpaRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private InventarioJpaRepository repository;

    private Long idProducto;

    @BeforeEach
    void setUp() {
        // Crear Categoria
        CategoriaJpaEntity cat = new CategoriaJpaEntity(null, "INSUMOS");
        cat = entityManager.persist(cat);

        // Crear Producto con 10 unidades/caja y 5 cajas/cajón
        ProductJpaEntity prod = new ProductJpaEntity(null, "Anestesia", "MarcaX", "Desc",
                cat.getIdCategoria(), BigDecimal.TEN, BigDecimal.TEN, BigDecimal.TEN,
                10L, 5L, LocalDateTime.now());
        prod = entityManager.persist(prod);
        idProducto = prod.getIdProduct();

        // Crear Lote con 100 unidades (10 cajas, 2 cajones)
        LoteProductJpaEntity lote = new LoteProductJpaEntity();
        lote.setIdProduct(idProducto);
        lote.setIdLote(1L);
        lote.setStockLote(100);
        lote.setFechaVencimiento(LocalDate.now().plusMonths(1));
        entityManager.persist(lote);
        entityManager.flush();
    }

    @Test
    void findLotesByProducto_DebeCalcularCajasYCajonesCorrectamente() {
        List<InventarioLoteResponse> resultados = repository.findLotesByProducto(idProducto);

        assertThat(resultados).hasSize(1);
        InventarioLoteResponse lote = resultados.get(0);

        // El cálculo en tu JPQL es: stock / unidad_caja (100 / 10 = 10.0)
        assertThat(lote.stockLoteCaja()).isEqualTo(10.0);

        // El cálculo en tu JPQL es: stock / (unidad_caja * caja_cajon) (100 / 50 = 2.0)
        assertThat(lote.stockLoteCajon()).isEqualTo(2.0);
    }
}