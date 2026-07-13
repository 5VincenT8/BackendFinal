package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.model.TipoPago;
import com.example.almacen.domain.model.TipoPagoNombre;
import com.example.almacen.infrastructure.out.entity.TipoPagoJpaEntity;
import com.example.almacen.infrastructure.out.repository.TipoPagoJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TipoPagoPersistenceAdapterTest {

    @Mock
    private TipoPagoJpaRepository repository;

    @InjectMocks
    private TipoPagoPersistenceAdapter adapter;

    @Test
    void findByNombrePago_DebeRetornarTipoPago_CuandoExisteEnBD() {
        // 1. Arrange: Preparar datos
        TipoPagoNombre nombre = TipoPagoNombre.EFECTIVO;
        TipoPagoJpaEntity entity = new TipoPagoJpaEntity(1, nombre);

        when(repository.findByNombrePago(nombre)).thenReturn(Optional.of(entity));

        // 2. Act
        Optional<TipoPago> resultado = adapter.findByNombrePago(nombre);

        // 3. Assert
        assertThat(resultado).isPresent();
        assertThat(resultado.get().getIdPago()).isEqualTo(1);
        assertThat(resultado.get().getNombrePago()).isEqualTo(TipoPagoNombre.EFECTIVO);
    }

    @Test
    void findByNombrePago_DebeRetornarEmpty_CuandoNoExisteEnBD() {
        // 1. Arrange
        TipoPagoNombre nombre = TipoPagoNombre.TARJETA_DEBITO;
        when(repository.findByNombrePago(nombre)).thenReturn(Optional.empty());

        // 2. Act
        Optional<TipoPago> resultado = adapter.findByNombrePago(nombre);

        // 3. Assert
        assertThat(resultado).isEmpty();
    }
}