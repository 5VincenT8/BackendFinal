package com.example.almacen.domain.model.comprobante;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AnularComprobanteSunat {
    String operacion;
    Integer tipo_de_comprobante;
    String serie;
    Integer numero;
    String motivo;
    String codigo_unico;
}
