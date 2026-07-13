package com.example.almacen.infrastructure.out.repository;

import com.example.almacen.infrastructure.out.entity.ProductJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductJpaRepository extends JpaRepository<ProductJpaEntity, Long> {


    boolean existsByNombreAndMarca(String nombre, String marca);
    List<ProductJpaEntity> findByNombreContainingIgnoreCase(String nombre);
}
