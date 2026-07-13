package com.example.almacen.domain.port.out;

import com.example.almacen.domain.model.TipoBoleta;
import com.example.almacen.domain.model.TipoBoletaNombre;

import java.util.Optional;

public interface TipoBoletaPort {
    Optional<TipoBoleta> findByNombre(TipoBoletaNombre nombre);
    Optional<TipoBoleta> findById(Integer id);


}
