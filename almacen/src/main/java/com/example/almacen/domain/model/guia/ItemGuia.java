package com.example.almacen.domain.model.guia;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ItemGuia {
    String unidad_de_medida;
    String codigo;
    String descripcion;
    String cantidad;

}
