package com.example.almacen.infrastructure.security.Service;

import com.example.almacen.infrastructure.out.entity.TokenBlackListJpaEntity;
import com.example.almacen.infrastructure.out.repository.TokenBlacklistJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BlacklistServiceTest {

    @Mock
    private TokenBlacklistJpaRepository blacklistRepository;

    @InjectMocks
    private BlacklistService blacklistService;

    @Test
    void blacklistToken_DebeGuardarTokenEnRepositorio() {
        // Arrange
        String token = "abc.123.def";

        // Act
        blacklistService.blacklistToken(token);

        // Assert
        ArgumentCaptor<TokenBlackListJpaEntity> captor = ArgumentCaptor.forClass(TokenBlackListJpaEntity.class);
        verify(blacklistRepository).save(captor.capture());
        assertThat(captor.getValue().getToken()).isEqualTo(token);
    }

    @Test
    void isTokenBlacklisted_DebeRetornarVerdadero_CuandoElTokenExiste() {
        // Arrange
        String token = "abc.123.def";
        when(blacklistRepository.existsByToken(token)).thenReturn(true);

        // Act
        boolean result = blacklistService.isTokenBlacklisted(token);

        // Assert
        assertThat(result).isTrue();
    }
}