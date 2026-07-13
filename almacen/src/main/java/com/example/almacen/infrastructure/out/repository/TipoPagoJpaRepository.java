package com.example.almacen.infrastructure.out.repository;

import com.example.almacen.domain.model.TipoPagoNombre;
import com.example.almacen.infrastructure.out.entity.TipoPagoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TipoPagoJpaRepository extends JpaRepository<TipoPagoJpaEntity, Integer> {


    Optional<TipoPagoJpaEntity> findByNombrePago(TipoPagoNombre nombrePago);


    boolean existsByNombrePago(TipoPagoNombre nombrePago);
}
