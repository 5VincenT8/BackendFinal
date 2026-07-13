package com.example.almacen.domain.port.out;

import com.example.almacen.domain.model.NumeracionComprobante;
import com.example.almacen.domain.model.TipoBoletaNombre;

import java.util.Optional;

public interface NumeracionPort {
    Optional<NumeracionComprobante> buscarPorTipo(TipoBoletaNombre tipo);
    void actualizar(NumeracionComprobante numeracion);

    Optional<NumeracionComprobante> buscarPorTipoForUpdate(TipoBoletaNombre tipo);
}