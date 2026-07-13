package com.example.almacen.infrastructure.out.repository;

import com.example.almacen.domain.model.InventarioLote;
import com.example.almacen.domain.model.ProductStock;
import com.example.almacen.infrastructure.in.dto.Response.InventarioLoteResponse;
import com.example.almacen.infrastructure.in.dto.Response.ProductStockResponse;
import com.example.almacen.infrastructure.in.dto.Response.ProductoLoteResponse;
import com.example.almacen.infrastructure.out.entity.LoteProductId;
import com.example.almacen.infrastructure.out.entity.LoteProductJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InventarioJpaRepository extends JpaRepository<LoteProductJpaEntity, LoteProductId> {



    @Query("SELECT new com.example.almacen.infrastructure.in.dto.Response.InventarioLoteResponse(" +
            "p.idProduct, p.nombre, l.idLote, l.fechaVencimiento, l.stockLote, " +
            // Cálculo Stock Caja
            "CASE WHEN p.unidad_caja IS NULL OR p.unidad_caja = 0 THEN 0.00 " +
            "ELSE CAST(l.stockLote AS double) / p.unidad_caja END, " +
            // Cálculo Stock Cajón
            "CASE WHEN p.unidad_caja IS NULL OR p.caja_cajon IS NULL OR (p.unidad_caja * p.caja_cajon) = 0 THEN 0.00 " +
            "ELSE CAST(l.stockLote AS double) / (p.unidad_caja * p.caja_cajon) END) " +
            "FROM LoteProductJpaEntity l " +
            "JOIN l.product p " +
            "WHERE l.fechaVencimiento > CURRENT_DATE " +
            "AND l.fechaVencimiento <= :fechaLimite " +
            "AND l.stockLote > 0 " +
            "ORDER BY l.fechaVencimiento ASC")
    List<InventarioLoteResponse> findLotesProximosAVencer(@Param("fechaLimite") java.time.LocalDate fechaLimite);

    @Query("SELECT new com.example.almacen.infrastructure.in.dto.Response.InventarioLoteResponse(" +
            "p.idProduct, p.nombre, l.idLote, l.fechaVencimiento, l.stockLote, " +
            // Cálculo Stock Caja
            "CASE WHEN p.unidad_caja IS NULL OR p.unidad_caja = 0 THEN 0.00 " +
            "ELSE CAST(l.stockLote AS double) / p.unidad_caja END, " +
            // Cálculo Stock Cajón
            "CASE WHEN p.unidad_caja IS NULL OR p.caja_cajon IS NULL OR (p.unidad_caja * p.caja_cajon) = 0 THEN 0.00 " +
            "ELSE CAST(l.stockLote AS double) / (p.unidad_caja * p.caja_cajon) END) " +
            "FROM LoteProductJpaEntity l " +
            "JOIN l.product p " +
            "WHERE CAST(l.fechaVencimiento AS date) <= CURRENT_DATE " +
            "ORDER BY l.fechaVencimiento ASC")
    List<InventarioLoteResponse> findAllLotesVencidos();


    @Query("SELECT new com.example.almacen.infrastructure.in.dto.Response.InventarioLoteResponse(" +
            "p.idProduct, p.nombre, l.idLote, l.fechaVencimiento, l.stockLote, " +
            // Cálculo Stock Caja
            "CASE WHEN p.unidad_caja IS NULL OR p.unidad_caja = 0 THEN 0.00 " +
            "ELSE CAST(l.stockLote AS big_decimal) / p.unidad_caja END, " +
            // Cálculo Stock Cajón
            "CASE WHEN p.unidad_caja IS NULL OR p.caja_cajon IS NULL OR (p.unidad_caja * p.caja_cajon) = 0 THEN 0.00 " +
            "ELSE CAST(l.stockLote AS big_decimal) / (p.unidad_caja * p.caja_cajon) END) " +
            "FROM LoteProductJpaEntity l " +
            "JOIN l.product p " +
            "WHERE l.stockLote > 0 " +
            "AND l.fechaVencimiento > CURRENT_DATE " +
            "ORDER BY l.fechaVencimiento ASC, p.nombre ASC")
    List<InventarioLoteResponse> findAllLotes();


    @Query("SELECT new com.example.almacen.infrastructure.in.dto.Response.InventarioLoteResponse(" +
            "l.idProduct, p.nombre, l.idLote, l.fechaVencimiento, l.stockLote, " +
            // Cálculo Stock Caja
            "CASE WHEN p.unidad_caja IS NULL OR p.unidad_caja = 0 THEN 0.00 " +
            "ELSE CAST(l.stockLote AS double) / p.unidad_caja END, " +
            // Cálculo Stock Cajón
            "CASE WHEN p.unidad_caja IS NULL OR p.caja_cajon IS NULL OR (p.unidad_caja * p.caja_cajon) = 0 THEN 0.00 " +
            "ELSE CAST(l.stockLote AS double) / (p.unidad_caja * p.caja_cajon) END) " +
            "FROM LoteProductJpaEntity l " +
            "JOIN l.product p " +
            "WHERE l.idProduct = :idProduct " +
            "AND l.stockLote > 0 " +
            "AND l.fechaVencimiento > CURRENT_DATE " +
            "ORDER BY l.fechaVencimiento ASC")
    List<InventarioLoteResponse> findLotesByProducto(@Param("idProduct") Long idProduct);


//
//    @Query("SELECT new com.example.almacen.infrastructure.in.dto.Response.ProductStockResponse(" +
//            "p.idProduct, p.nombre, p.marca, p.precioUnidad, " +
//            "CAST(SUM(l.stockLote) AS Long), " +
//            "c.nombreCategoria, " +
//            // Cálculo del Stock total en Cajas
//            "CASE WHEN p.unidad_caja IS NULL OR p.unidad_caja = 0 THEN 0.00 " +
//            "ELSE CAST(SUM(l.stockLote) AS double) / p.unidad_caja END, " +
//            // Cálculo del Stock total en Cajones
//            "CASE WHEN p.unidad_caja IS NULL OR p.caja_cajon IS NULL OR (p.unidad_caja * p.caja_cajon) = 0 THEN 0.00 " +
//            "ELSE CAST(SUM(l.stockLote) AS double) / (p.unidad_caja * p.caja_cajon) END) " +
//            "FROM LoteProductJpaEntity l " +
//            "JOIN l.product p " +
//            "JOIN p.categoria c " +
//            "WHERE l.fechaVencimiento > CURRENT_DATE " +
//            "AND l.stockLote > 0 " +
//            "GROUP BY p.idProduct, p.nombre, p.marca, p.precioUnidad, p.unidad_caja, p.caja_cajon, c.nombreCategoria " +
//            "ORDER BY c.nombreCategoria ASC, p.nombre ASC")
//    List<ProductStockResponse> obtenerReporteGeneral();
@Query("""
    SELECT new com.example.almacen.infrastructure.in.dto.Response.ProductStockResponse(
        p.idProduct, 
        p.nombre, 
        p.marca, 
        p.precioUnidad, 
        COALESCE(CAST(SUM(l.stockLote) AS Long), 0L), 
        c.nombreCategoria, 
        
        CASE 
            WHEN p.unidad_caja IS NULL OR p.unidad_caja = 0 THEN 0.0 
            ELSE CAST(COALESCE(SUM(l.stockLote), 0) AS double) / p.unidad_caja 
        END, 
        
        CASE 
            WHEN p.unidad_caja IS NULL OR p.caja_cajon IS NULL OR (p.unidad_caja * p.caja_cajon) = 0 THEN 0.0 
            ELSE CAST(COALESCE(SUM(l.stockLote), 0) AS double) / (p.unidad_caja * p.caja_cajon) 
        END
    )
    FROM ProductJpaEntity p
    LEFT JOIN p.product l ON l.fechaVencimiento > CURRENT_DATE AND l.stockLote > 0
    JOIN p.categoria c
    GROUP BY p.idProduct, p.nombre, p.marca, p.precioUnidad, p.unidad_caja, p.caja_cajon, c.nombreCategoria
    ORDER BY c.nombreCategoria ASC, p.nombre ASC
    """)
    List<ProductStockResponse> obtenerReporteGeneral();

}
