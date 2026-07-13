package com.example.almacen.infrastructure.out.repository;

import com.example.almacen.infrastructure.out.entity.ClienteJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteJpaRepository extends JpaRepository<ClienteJpaEntity,Long> {



}
