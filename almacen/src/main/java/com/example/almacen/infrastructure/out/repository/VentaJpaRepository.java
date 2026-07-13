package com.example.almacen.infrastructure.out.repository;

import com.example.almacen.infrastructure.out.entity.VentaJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentaJpaRepository extends JpaRepository<VentaJpaEntity,Long> {
}
