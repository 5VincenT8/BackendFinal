package com.example.almacen.domain.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductStock {
    Long idProduct;
    String nombre;
    String marca;
    BigDecimal precioUnidad;
    Long stockTotal;
    String nombreCategoria;
    Double totalCajas;
    Double totalCajones;

}
