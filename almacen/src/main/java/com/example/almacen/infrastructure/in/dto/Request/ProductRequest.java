package com.example.almacen.infrastructure.in.dto.Request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;


public record ProductRequest(
        String nombreProducto,
        String marca,
        String descripcion,
        @JsonProperty("categoria")
        Long idCategoria,
        BigDecimal precioUnidad,
        BigDecimal precioCaja,
        BigDecimal precioCajon,
        Long unidad_caja,
        Long caja_cajon
) {

}
