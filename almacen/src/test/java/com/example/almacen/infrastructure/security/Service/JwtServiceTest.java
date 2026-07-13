package com.example.almacen.infrastructure.security.Service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.assertj.core.api.Assertions.assertThat;

class JwtServiceTest {

    private JwtService jwtService;

    @BeforeEach
    void setUp() {
        jwtService = new JwtService();
        // Inyectamos valores necesarios para el test
        ReflectionTestUtils.setField(jwtService, "secret", "esta-es-una-clave-secreta-muy-larga-de-32-caracteres");
        ReflectionTestUtils.setField(jwtService, "expiration", 3600000L); // 1 hora
    }

    @Test
    void generarYExtraerToken_DebeSerExitoso() {
        String username = "dentista_admin";
        String role = "ADMIN";

        // Act
        String token = jwtService.generateToken(username, role);
        String extractedUsername = jwtService.extractUsername(token);

        // Assert
        assertThat(token).isNotEmpty();
        assertThat(extractedUsername).isEqualTo(username);
    }

    @Test
    void isTokenValid_DebeRetornarVerdadero_ParaTokenRecienCreado() {
        String token = jwtService.generateToken("usuario", "USER");

        assertThat(jwtService.isTokenValid(token)).isTrue();
    }
}