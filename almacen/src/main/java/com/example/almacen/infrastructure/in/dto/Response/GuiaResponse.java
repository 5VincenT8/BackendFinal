package com.example.almacen.infrastructure.in.dto.Response;

import com.example.almacen.domain.model.comprobante.Guia;

public record GuiaResponse(
        Integer guia_tipo,
        String guia_serie_numero
) {
    public static GuiaResponse from(Guia guia){
        return new GuiaResponse(
                guia.getGuia_tipo(),
                guia.getGuia_serie_numero()
        );
    }
}
