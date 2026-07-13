package com.example.almacen.infrastructure.in.dto.Response;

import com.example.almacen.domain.model.Cliente;

import java.time.LocalDateTime;

public record ClienteResponse(
        Long idCliente,
        String nombreCliente,
        String numeroDNI,
        String numeroRUC,
        String razonSocial,
        String direccion,
        String email,
        LocalDateTime fechaCreacionCliente
) {
    public static  ClienteResponse from(Cliente cliente){
        return  new ClienteResponse(
                cliente.getIdCliente(),
                cliente.getNombreCliente(),
                cliente.getNumeroDNI(),
                cliente.getNumeroRUC(),
                cliente.getRazonSocial(),
                cliente.getDireccion(),
                cliente.getEmail(),
                cliente.getFechaCreacionCliente()
        );
    }
}
