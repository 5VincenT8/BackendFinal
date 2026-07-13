package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.port.out.UsuarioRolePort;
import com.example.almacen.infrastructure.out.entity.UsuarioRoleJpaEntity;
import com.example.almacen.infrastructure.out.repository.UsuarioRoleJpaRepository;

public class UsuarioRolePersistenceAdapter implements UsuarioRolePort {
    private final UsuarioRoleJpaRepository repository;

    public UsuarioRolePersistenceAdapter(UsuarioRoleJpaRepository repository) {
        this.repository = repository;
    }


}