package com.example.almacen.infrastructure.in.dto.Response;

import com.example.almacen.domain.model.LoteProduct;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ProductoLoteResponse(

        Long idProduct,
        Long idLote,
        LocalDate fechaVencimiento,
        Integer stockActual,
        LocalDateTime fechaCreacionLote
)
{
    public static ProductoLoteResponse from(LoteProduct loteProduct){
        return new ProductoLoteResponse(
                loteProduct.getIdProduct(),
                loteProduct.getIdLote(),
                loteProduct.getFechaVencimiento(),
                loteProduct.getStockLoteUnidad(),
                loteProduct.getFechaCreacionLote()
        );
    }
}
