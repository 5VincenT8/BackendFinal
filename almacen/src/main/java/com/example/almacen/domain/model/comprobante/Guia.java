package com.example.almacen.domain.model.comprobante;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Guia {
    Integer guia_tipo;
    String guia_serie_numero;
}
