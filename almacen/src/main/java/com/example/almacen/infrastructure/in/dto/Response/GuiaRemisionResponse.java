package com.example.almacen.infrastructure.in.dto.Response;

import com.example.almacen.domain.model.guia.DocumentoRelacionado;
import com.example.almacen.domain.model.guia.ItemGuia;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public record GuiaRemisionResponse(
        String operacion,
        Integer tipo_de_comprobante,
        String serie,
        String numero,
        Integer cliente_tipo_de_documento,
        String cliente_numero_de_documento,
        String cliente_denominacion,
        String cliente_direccion,
        String cliente_email,
        Date fecha_de_emision,
        String observaciones,
        String motivo_de_traslado,
        BigDecimal peso_bruto_total,
        String peso_bruto_unidad_de_medida,
        String numero_de_bultos,
        String tipo_de_transporte,
        Date fecha_de_inicio_de_traslado,
        Date fecha_de_entrega_al_transportista,
        String transportista_documento_tipo,
        String transportista_documento_numero,
        String transportista_denominacion,
        String transportista_placa_numero,

        String conductor_documento_tipo,
        String conductor_documento_numero,
        String conductor_denominacion,
        String conductor_nombre,
        String conductor_apellidos,
        String conductor_numero_licencia,
        String punto_de_partida_ubigeo,
        String punto_de_partida_direccion,
        String punto_de_partida_codigo_establecimiento_sunat,
        String punto_de_llegada_ubigeo,
        String punto_de_llegada_direccion,
        String punto_de_llegada_codigo_establecimiento_sunat,
        String enviar_automaticamente_al_cliente,
        String formato_de_pdf,
        List<ItemGuia>items,
        List<DocumentoRelacionado> documento_relacionado

) {

}
