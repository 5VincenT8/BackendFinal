package com.example.almacen.domain.model;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoteProduct {

    private Long idProduct;
    private Long idLote;
    private LocalDate fechaVencimiento;

    private Integer stockLoteUnidad;
    private BigDecimal stockLoteCaja;
    private BigDecimal stockLoteCajon;
    private LocalDateTime fechaCreacionLote;

}
