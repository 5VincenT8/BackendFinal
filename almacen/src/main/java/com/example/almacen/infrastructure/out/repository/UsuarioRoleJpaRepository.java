package com.example.almacen.infrastructure.out.repository;

import com.example.almacen.infrastructure.out.entity.UsuarioRoleJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRoleJpaRepository extends JpaRepository<UsuarioRoleJpaEntity, Integer> {

    Optional<UsuarioRoleJpaEntity> findByUserName(String userName);
}
