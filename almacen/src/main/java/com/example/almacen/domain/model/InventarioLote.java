package com.example.almacen.domain.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InventarioLote {
    Long idProduct;
    String nombreProduct;
    Long idLote;
    LocalDate fechaVencimiento;
    Integer stockLote;
    Double stockLoteCaja;
    Double stockLoteCajon;
}
