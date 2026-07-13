package com.example.almacen.infrastructure.security.util;

import com.example.almacen.domain.model.Role;
import com.example.almacen.infrastructure.out.entity.UsuarioRoleJpaEntity;
import com.example.almacen.infrastructure.out.repository.UsuarioRoleJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserDetailsServiceImplTest {

    @Mock
    private UsuarioRoleJpaRepository userRepository;

    @InjectMocks
    private UserDetailsServiceImpl userDetailsService;

    @Test
    void loadUserByUsername_DebeRetornarUserDetails_CuandoUsuarioExiste() {
        // Arrange
        String username = "dentista";
        UsuarioRoleJpaEntity entity = new UsuarioRoleJpaEntity();
        entity.setUserName(username);
        entity.setPassword("password123");
        entity.setRole(Role.valueOf("ADMIN"));

        when(userRepository.findByUserName(username)).thenReturn(Optional.of(entity));

        // Act
        UserDetails result = userDetailsService.loadUserByUsername(username);

        // Assert
        assertThat(result.getUsername()).isEqualTo(username);
        assertThat(result.getAuthorities()).hasSize(1);
        assertThat(result.getAuthorities().iterator().next().getAuthority()).isEqualTo("ROLE_ADMIN");
    }

    @Test
    void loadUserByUsername_DebeLanzarExcepcion_CuandoUsuarioNoExiste() {
        // Arrange
        when(userRepository.findByUserName("noExiste")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(UsernameNotFoundException.class, () -> {
            userDetailsService.loadUserByUsername("noExiste");
        });
    }
}