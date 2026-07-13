package com.example.almacen.application;

import com.example.almacen.domain.exception.ClienteNotFoundException;
import com.example.almacen.domain.model.Cliente;
import com.example.almacen.domain.port.out.ClientePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClientePort clientePort;

    @InjectMocks
    private ClienteService clienteService;

    private Cliente clienteBase;

    @BeforeEach
    void setUp() {
        clienteBase = new Cliente();
        clienteBase.setIdCliente(1L);
        clienteBase.setRazonSocial("CONSULTORIO DENTAL DR. PEREZ");
        clienteBase.setNumeroRUC("10123456789");
    }

    // ==========================================
    // TESTS PARA: findByIdCliente
    // ==========================================
    @Test
    void findByIdCliente_CuandoExiste_DebeRetornarCliente() {
        when(clientePort.findByIdCliente(1L)).thenReturn(Optional.of(clienteBase));

        Cliente resultado = clienteService.findByIdCliente(1L);

        assertThat(resultado.getRazonSocial()).isEqualTo("CONSULTORIO DENTAL DR. PEREZ");
        verify(clientePort, times(1)).findByIdCliente(1L);
    }

    @Test
    void findByIdCliente_CuandoNoExiste_DebeLanzarExcepcion() {
        when(clientePort.findByIdCliente(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> clienteService.findByIdCliente(99L))
                .isInstanceOf(ClienteNotFoundException.class)
                .hasMessageContaining("no se encontro el cliente");
    }

    // ==========================================
    // TESTS PARA: crearCliente
    // ==========================================
    @Test
    void crearCliente_DebeAsignarFechaCreacionYGuardar() {
        when(clientePort.saveCliente(any(Cliente.class))).thenAnswer(i -> i.getArgument(0));

        Cliente resultado = clienteService.crearCliente(clienteBase);

        assertThat(resultado.getFechaCreacionCliente()).isNotNull();
        verify(clientePort, times(1)).saveCliente(clienteBase);
    }

    // ==========================================
    // TESTS PARA: update
    // ==========================================
    @Test
    void update_DebeAsignarFechaActualizacionYGuardar() {
        // Arrange
        Cliente clienteActualizado = new Cliente();
        clienteActualizado.setRazonSocial("CONSULTORIO DENTAL DR. PEREZ Y ASOCIADOS");

        when(clientePort.saveCliente(any(Cliente.class))).thenAnswer(i -> i.getArgument(0));

        // Act
        Cliente resultado = clienteService.update(1L, clienteActualizado);

        // Assert
        assertThat(resultado.getFechaActualizacionCliente()).isNotNull();
        assertThat(resultado.getRazonSocial()).isEqualTo("CONSULTORIO DENTAL DR. PEREZ Y ASOCIADOS");
        verify(clientePort, times(1)).saveCliente(clienteActualizado);
    }
}