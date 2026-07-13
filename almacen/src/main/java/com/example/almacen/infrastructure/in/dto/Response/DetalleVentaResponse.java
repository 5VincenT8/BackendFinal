package com.example.almacen.infrastructure.in.dto.Response;

import java.math.BigDecimal;

public record DetalleVentaResponse(
        Long idProducto,
        String tipoUnidad,
        Integer cantProducto,
        BigDecimal precioUnitario,
        BigDecimal subtotal
) {
}
