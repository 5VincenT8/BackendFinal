package com.example.almacen.infrastructure.in.dto.Request;

import java.math.BigDecimal;

public record DetallesVentaRequest(
        Long idProducto,
        String tipoUnidad,
        Integer cantProducto
) {}
