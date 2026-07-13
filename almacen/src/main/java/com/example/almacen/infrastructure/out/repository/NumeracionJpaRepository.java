package com.example.almacen.infrastructure.out.repository;

import com.example.almacen.domain.model.TipoBoletaNombre;
import com.example.almacen.infrastructure.out.entity.NumeracionJpaEntity;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface NumeracionJpaRepository extends JpaRepository<NumeracionJpaEntity,Long> {
    Optional<NumeracionJpaEntity> findByTipoBoleta(TipoBoletaNombre tipo);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT n FROM NumeracionJpaEntity n WHERE n.tipoBoleta = :tipo")
    Optional<NumeracionJpaEntity> findByTipoBoletaForUpdate(@Param("tipo") TipoBoletaNombre tipo);
}
