package com.example.almacen.infrastructure.in.dto.Response;

import com.example.almacen.domain.model.ProductStock;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record ProductStockResponse(

        Long idProduct,
        String nombre,
        String marca,
        BigDecimal precioUnidad,
        Long stockTotal,
        String nombreCategoria,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
        Double totalCajas,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
        Double totalCajones // Resultado del segundo CASE en la query

) {
        public  static ProductStockResponse from(ProductStock p){
                return new ProductStockResponse(
                        p.getIdProduct(),
                        p.getNombre(),
                        p.getMarca(),
                        p.getPrecioUnidad(),
                        p.getStockTotal(),
                        p.getNombreCategoria(),
                        p.getTotalCajas(),
                        p.getTotalCajones()
                );
        }

}
