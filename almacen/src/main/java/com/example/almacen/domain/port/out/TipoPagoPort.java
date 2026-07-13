package com.example.almacen.domain.port.out;

import com.example.almacen.domain.model.TipoPago;
import com.example.almacen.domain.model.TipoPagoNombre;

import java.util.Optional;

public interface TipoPagoPort {

    Optional<TipoPago> findByNombrePago(TipoPagoNombre nombre);
}
