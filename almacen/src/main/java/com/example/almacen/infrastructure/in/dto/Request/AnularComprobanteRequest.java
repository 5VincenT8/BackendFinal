package com.example.almacen.infrastructure.in.dto.Request;

public record AnularComprobanteRequest(
        String operacion,
        Integer tipo_de_comprobante,
        String serie,
        Integer numero,
        String motivo,
        String codigo_unico
) {
}
