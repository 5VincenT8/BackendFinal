package com.example.almacen.infrastructure.in.dto.Response;

import com.example.almacen.domain.model.comprobante.Item;

import java.math.BigDecimal;

public record ItemsResponse(
        String unidad_de_medida,
        String codigo,

        String descripcion,
        BigDecimal cantidad,
        BigDecimal valor_unitario,
        BigDecimal precio_unitario,

        BigDecimal subtotal,
        Integer tipo_de_igv,

        BigDecimal igv,

        BigDecimal total,
        Boolean anticipo_regularizacion

) {
    public static ItemsResponse from(Item item) {

        return new ItemsResponse(
                item.getUnidad_de_medida(),
                item.getCodigo(),
                item.getDescripcion(),
                item.getCantidad(),
                item.getValor_unitario(),
                item.getPrecio_unitario(),
                item.getSubtotal(),
                item.getTipo_de_igv(),
                item.getIgv(),
                item.getTotal(),
                item.getAnticipo_regularizacion()
        );
    }
}
