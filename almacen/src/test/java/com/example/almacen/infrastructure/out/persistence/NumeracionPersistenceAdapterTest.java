package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.model.NumeracionComprobante;
import com.example.almacen.domain.model.TipoBoleta;
import com.example.almacen.domain.model.TipoBoletaNombre;
import com.example.almacen.infrastructure.out.entity.NumeracionJpaEntity;
import com.example.almacen.infrastructure.out.repository.NumeracionJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NumeracionPersistenceAdapterTest {

    @Mock
    private NumeracionJpaRepository repository;

    @InjectMocks
    private NumeracionPersistenceAdapter adapter;

    @Test
    void buscarPorTipo_DebeRetornarNumeracionCorrecta() {
        // Arrange
        TipoBoletaNombre tipo = TipoBoletaNombre.FACTURA;
        NumeracionJpaEntity entity = new NumeracionJpaEntity();
        entity.setId(1L);
        entity.setTipoBoleta(tipo);
        entity.setSerie("F001");
        entity.setUltimoNumero(10);

        when(repository.findByTipoBoleta(tipo)).thenReturn(Optional.of(entity));

        // Act
        Optional<NumeracionComprobante> resultado = adapter.buscarPorTipo(tipo);

        // Assert
        assertThat(resultado).isPresent();
        assertThat(resultado.get().getUltimoNumero()).isEqualTo(10);
        assertThat(resultado.get().getSerie()).isEqualTo("F001");
    }

    @Test
    void actualizar_DebeGuardarEntidadConNuevosDatos() {
        // Arrange
        TipoBoleta tipoBoleta = new TipoBoleta(0, TipoBoletaNombre.FACTURA);
        NumeracionComprobante dominio = new NumeracionComprobante(1L, tipoBoleta, "F001", 11);

        when(repository.findByTipoBoleta(TipoBoletaNombre.FACTURA)).thenReturn(Optional.of(new NumeracionJpaEntity()));

        // Act
        adapter.actualizar(dominio);

        // Assert
        verify(repository, times(1)).save(any(NumeracionJpaEntity.class));
    }
}