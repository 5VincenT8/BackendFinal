package com.example.almacen.infrastructure.out.repository;

import com.example.almacen.domain.model.TipoBoletaNombre;
import com.example.almacen.infrastructure.out.entity.TipoBoletaJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TipoBoletaJpaRepository extends JpaRepository<TipoBoletaJpaEntity, Integer> {
    Optional<TipoBoletaJpaEntity> findByNombre(TipoBoletaNombre nombre);
}