package com.example.almacen.domain.model.guia;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ConsultaGuia {
    String operacion="consultar_guia";
    Integer tipo_de_comprobante=7;
    String serie;
    String numero;
}
