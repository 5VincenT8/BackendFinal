package com.example.almacen.infrastructure.in.dto.Response;

import com.example.almacen.domain.model.Product;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponse(

        Long id,
        String nombre,
        String marca,
        String descripcion,
        Long idCategoria,
        BigDecimal precioUnidad,
        BigDecimal precioCaja,
        BigDecimal precioCajon,
        Long unidad_caja,
        Long caja_cajon,
        LocalDateTime fechaCreacion
) {
    public static ProductResponse from(Product product){
        return new ProductResponse(
                product.getIdProduct(),
                product.getNombreProduct(),
                product.getMarca(),
                product.getDescripcion(),
                product.getIdCategoria(),
                product.getPrecioUnidad(),
                product.getPrecioCaja(),
                product.getPrecioCajon(),
                product.getUnidad_caja(),
                product.getCaja_cajon(),
                product.getFechaCreacionProduct()
        );
    }
}
