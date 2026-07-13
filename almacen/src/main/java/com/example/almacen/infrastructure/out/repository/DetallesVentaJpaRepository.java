package com.example.almacen.infrastructure.out.repository;

import com.example.almacen.infrastructure.out.entity.DetallesVentasJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DetallesVentaJpaRepository extends JpaRepository<DetallesVentasJpaEntity, Long> {

    List<DetallesVentasJpaEntity> findByIdVenta(Long idVenta);

}
