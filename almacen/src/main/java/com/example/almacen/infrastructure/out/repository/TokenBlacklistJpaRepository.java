package com.example.almacen.infrastructure.out.repository;

import com.example.almacen.infrastructure.out.entity.TokenBlackListJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TokenBlacklistJpaRepository extends JpaRepository<TokenBlackListJpaEntity, Long> {

    boolean existsByToken(String token);
}
