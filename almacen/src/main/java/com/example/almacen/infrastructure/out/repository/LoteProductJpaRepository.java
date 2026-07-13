package com.example.almacen.infrastructure.out.repository;

import com.example.almacen.infrastructure.out.entity.LoteProductId;
import com.example.almacen.infrastructure.out.entity.LoteProductJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface LoteProductJpaRepository extends JpaRepository<LoteProductJpaEntity, LoteProductId> {

    @Modifying
    @Transactional
    @Query("DELETE FROM LoteProductJpaEntity l WHERE l.idProduct = :idProduct AND l.idLote = :idLote")
    void deleteByIdProductAndIdLote(@Param("idProduct") Long idProduct, @Param("idLote") Long idLote);

    @Query("SELECT SUM(l.stockLote) FROM LoteProductJpaEntity l " +
            "WHERE l.idProduct = :idProducto " +
            "AND l.fechaVencimiento > CURRENT_DATE")
    Integer sumStockByProductId(@Param("idProducto") Long idProducto);


    @Modifying
    @Transactional
    @Query("UPDATE LoteProductJpaEntity l SET l.stockLote = :nuevoStock " +
            "WHERE l.idProduct = :idProducto AND l.idLote = :idLote")
    void updateStock(@Param("idProducto") Long idProducto,
                     @Param("idLote") Long idLote,
                     @Param("nuevoStock") Integer nuevoStock);



    @Query("SELECT l FROM LoteProductJpaEntity l " +
            "WHERE l.idProduct = :idProduct " +
            "AND l.stockLote > 0 " +
            "AND l.fechaVencimiento > CURRENT_DATE " +
            "ORDER BY l.fechaVencimiento ASC")
    List<LoteProductJpaEntity> findAptos(@Param("idProduct") Long idProduct);

    boolean existsByIdProductAndIdLote(Long idProduct, Long idLote);
}
