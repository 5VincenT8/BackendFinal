package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.model.Cliente;
import com.example.almacen.infrastructure.out.entity.ClienteJpaEntity;
import com.example.almacen.infrastructure.out.repository.ClienteJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientePersistenceAdapterTest {

    @Mock
    private ClienteJpaRepository clienteJpaRepository;

    @InjectMocks
    private ClientePersistenceAdapter adapter;

    @Test
    void saveCliente_DebeNormalizarNombreYGuardar() {
        // Arrange
        Cliente cliente = new Cliente(null, " juan   perez ", "12345678", null, null, "Lima", "juan@mail.com", null, null);

        when(clienteJpaRepository.save(any(ClienteJpaEntity.class)))
                .thenAnswer(i -> i.getArguments()[0]);

        // Act
        Cliente saved = adapter.saveCliente(cliente);

        // Assert
        assertThat(saved.getNombreCliente()).isEqualTo("JUAN PEREZ");
        verify(clienteJpaRepository, times(1)).save(any(ClienteJpaEntity.class));
    }

    @Test
    void findByIdCliente_DebeRetornarCliente_CuandoExiste() {
        ClienteJpaEntity entity = new ClienteJpaEntity(1L, "JUAN PEREZ", "12345678", null, null, "Lima", "juan@mail.com", null, null);
        when(clienteJpaRepository.findById(1L)).thenReturn(Optional.of(entity));

        Optional<Cliente> result = adapter.findByIdCliente(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getNombreCliente()).isEqualTo("JUAN PEREZ");
    }
}