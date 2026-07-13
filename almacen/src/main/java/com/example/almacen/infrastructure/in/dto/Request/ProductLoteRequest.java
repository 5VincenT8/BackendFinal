package com.example.almacen.infrastructure.in.dto.Request;

import java.time.LocalDate;
import java.util.Date;

public record ProductLoteRequest(

        Long idProduct,
        Long idLote,
        LocalDate fechaVencimiento,
//        String tipoUnidad,  // "UND", "CAJA" O "CAJON"
        Integer stockLote //por unidad
) { }
