package com.example.almacen.domain.model.guia;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Guia {
    String operacion;
    Integer tipo_de_comprobante;
    String serie;
    String numero;
    Integer cliente_tipo_de_documento;
    String cliente_numero_de_documento;
    String cliente_denominacion;
    String cliente_direccion;
    String cliente_email;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    Date fecha_de_emision;
    String observaciones;
    String motivo_de_traslado;
    BigDecimal peso_bruto_total;
    String peso_bruto_unidad_de_medida;
        String numero_de_bultos;
    String tipo_de_transporte;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    Date fecha_de_inicio_de_traslado;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    Date fecha_de_entrega_al_transportista;
    String transportista_documento_tipo;
    String transportista_documento_numero;
        String transportista_denominacion;
        String transportista_placa_numero;

    String conductor_documento_tipo;
    String conductor_documento_numero;
    String conductor_denominacion;
    String conductor_nombre;
    String conductor_apellidos;
    String conductor_numero_licencia;
    String punto_de_partida_ubigeo;
    String punto_de_partida_direccion;
        String punto_de_partida_codigo_establecimiento_sunat;
    String punto_de_llegada_ubigeo;
    String punto_de_llegada_direccion;
        String punto_de_llegada_codigo_establecimiento_sunat;
    String enviar_automaticamente_al_cliente;
    String formato_de_pdf;
    List<ItemGuia> items;
    List<DocumentoRelacionado> documento_relacionado;

}
