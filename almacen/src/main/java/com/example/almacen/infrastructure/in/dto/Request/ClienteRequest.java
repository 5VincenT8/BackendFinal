package com.example.almacen.infrastructure.in.dto.Request;

public record ClienteRequest(
        String nombreCliente,
        String numeroDNI,
        String numeroRUC,
        String razonSocial,
        String direccion,
        String email
) {
}
