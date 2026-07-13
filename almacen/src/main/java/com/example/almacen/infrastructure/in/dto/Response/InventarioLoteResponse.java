package com.example.almacen.infrastructure.in.dto.Response;

import com.example.almacen.domain.model.InventarioLote;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Date;

public record InventarioLoteResponse(
        Long idProduct,
        String nombreProduct,
        Long idLote,
        LocalDate fechaVencimiento,
        Integer stockLote,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
        Double stockLoteCaja,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
        Double stockLoteCajon
) {
        public static InventarioLoteResponse from(InventarioLote i){
                return new InventarioLoteResponse(
                        i.getIdProduct(),
                        i.getNombreProduct(),
                        i.getIdLote(),
                        i.getFechaVencimiento(),
                        i.getStockLote(),
                        i.getStockLoteCaja(),
                        i.getStockLoteCajon()
                );
        }
}
