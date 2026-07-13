package com.example.almacen.domain.port.in;

import com.example.almacen.domain.model.DetallesVenta;
import com.example.almacen.domain.model.Venta;

import java.util.List;

public interface VentaUseCase {
    Venta crearVenta(Venta venta);
    void anularVenta(Long idVenta);
    Venta findByIdVenta(Long idVenta);
    List<Venta> findAllVentas();

}
