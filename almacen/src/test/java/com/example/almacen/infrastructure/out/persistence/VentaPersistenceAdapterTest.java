package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.model.*;
import com.example.almacen.infrastructure.out.entity.DetallesVentasJpaEntity;
import com.example.almacen.infrastructure.out.entity.VentaJpaEntity;
import com.example.almacen.infrastructure.out.repository.DetallesVentaJpaRepository;
import com.example.almacen.infrastructure.out.repository.VentaJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VentaPersistenceAdapterTest {

    @Mock private VentaJpaRepository ventaJpaRepository;
    @Mock private DetallesVentaJpaRepository detallesVentaJpaRepository;

    @InjectMocks
    private VentaPersistenceAdapter ventaPersistenceAdapter;

    @Test
    void saveVenta_DebeMapearYGuardarCorrectamente() {
        // 1. Arrange: Crear un objeto Venta de dominio
        DetallesVenta detalle = new DetallesVenta(null, 1L, 100L, "UNIDAD",
                2, new BigDecimal("10.00"), new BigDecimal("20.00"));
        Venta venta = new Venta();
        venta.setTipoDocumento(TipoNombreDocumentoIdentidad.RUC);
        venta.setEstado("EMITIDO");
        venta.setDetallesVentas(List.of(detalle));
        venta.setFechaEmision(LocalDateTime.now());

        // Mock del guardado de Venta
        VentaJpaEntity ventaEntityGuardada = new VentaJpaEntity();
        ventaEntityGuardada.setIdVenta(1L);
        when(ventaJpaRepository.save(any(VentaJpaEntity.class))).thenReturn(ventaEntityGuardada);

        // Mock del guardado de Detalles
        DetallesVentasJpaEntity detalleEntity = new DetallesVentasJpaEntity(1L, 1L, 1L,
                100L, 2, BigDecimal.TEN, BigDecimal.valueOf(20));
        when(detallesVentaJpaRepository.saveAll(anyList())).thenReturn(List.of(detalleEntity));

        // 2. Act
        Venta resultado = ventaPersistenceAdapter.saveVenta(venta);

        // 3. Assert
        assertThat(resultado).isNotNull();
        verify(ventaJpaRepository, times(1)).save(any(VentaJpaEntity.class));
        verify(detallesVentaJpaRepository, times(1)).saveAll(anyList());
    }
}