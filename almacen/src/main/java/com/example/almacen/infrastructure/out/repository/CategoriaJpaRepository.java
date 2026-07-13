package com.example.almacen.infrastructure.out.repository;

import com.example.almacen.infrastructure.out.entity.CategoriaJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CategoriaJpaRepository extends JpaRepository<CategoriaJpaEntity,Long> {

    boolean existsByNombreCategoria(String nombre);
    boolean existsByIdCategoria(Long idCategoria);
}

