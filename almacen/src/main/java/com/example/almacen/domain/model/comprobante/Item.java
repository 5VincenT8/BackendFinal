package com.example.almacen.domain.model.comprobante;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Item {

    String unidad_de_medida;
    String codigo;
    String descripcion;
    BigDecimal cantidad;
    BigDecimal valor_unitario;
    BigDecimal precio_unitario;
    BigDecimal subtotal;
    Integer tipo_de_igv;
    BigDecimal igv;
    BigDecimal total;
    Boolean anticipo_regularizacion;
}
