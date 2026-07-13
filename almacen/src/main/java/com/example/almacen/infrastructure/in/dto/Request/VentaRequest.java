package com.example.almacen.infrastructure.in.dto.Request;

import com.example.almacen.domain.model.TipoNombreDocumentoIdentidad;

import java.util.List;

public record VentaRequest(
        Long idCliente,
        TipoNombreDocumentoIdentidad tipoDocumento,
//        String numeroDocumento,
        Integer idBoleta, // ID del tipo de comprobante (1 para Boleta, 2 para Factura, etc.)
        Integer idPago,   // ID del método de pago
        Long idUsuario,
        List<DetallesVentaRequest> detalles

) { }
