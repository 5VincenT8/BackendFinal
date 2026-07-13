package com.example.almacen.domain.model;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor    // Necesario para Hibernate
@AllArgsConstructor
@Builder
public class Product {


    private  Long idProduct;
    private String nombreProduct;
    private String marca;
    private String descripcion;
    private Long idCategoria;
    private BigDecimal precioUnidad; // precio por unidad
    private BigDecimal precioCaja;
    private BigDecimal precioCajon;
    private Long unidad_caja; //cuantas unidades hay en una caja
    private Long caja_cajon;  // cuantas cajas hay en un cajon (bulto)
    private LocalDateTime fechaCreacionProduct;
}
