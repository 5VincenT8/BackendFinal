package com.example.almacen.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DetallesVenta {

    private Long idVenta;
    private Long idProducto;
    private Long idLote;
    private String tipoUnidad;
    private Integer cantProducto;
    private BigDecimal precioUnitario;
    private BigDecimal subTotal;

}
