package com.example.almacen.domain.port.out;


import com.example.almacen.domain.model.Venta;

import java.util.List;
import java.util.Optional;

public interface VentaPort {
    Venta saveVenta(Venta venta);


    Optional<Venta> findByIdVenta(Long idVenta);

    List<Venta> findAllVentas();


}
