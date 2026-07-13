package com.example.almacen.infrastructure.security.Service;

import com.example.almacen.infrastructure.out.entity.TokenBlackListJpaEntity;
import com.example.almacen.infrastructure.out.repository.TokenBlacklistJpaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BlacklistService {
    private final TokenBlacklistJpaRepository blacklistRepository;

    public BlacklistService(TokenBlacklistJpaRepository blacklistRepository) {
        this.blacklistRepository = blacklistRepository;
    }

    public void blacklistToken(String token) {
        // Guardamos el token en la lista negra
        TokenBlackListJpaEntity blacklistedToken = TokenBlackListJpaEntity.builder()
                .token(token)
                .expiryDate(LocalDateTime.now().plusHours(10)) // Ajusta según la vida de tu JWT
                .build();
        blacklistRepository.save(blacklistedToken);
    }

    public boolean isTokenBlacklisted(String token) {
        return blacklistRepository.existsByToken(token);
    }
}
