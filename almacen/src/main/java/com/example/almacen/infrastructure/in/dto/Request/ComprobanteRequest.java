package com.example.almacen.infrastructure.in.dto.Request;

import com.example.almacen.infrastructure.config.NullToEmptyStringSerializer;
import com.example.almacen.infrastructure.in.dto.Response.GuiaResponse;
import com.example.almacen.infrastructure.in.dto.Response.ItemsResponse;
import com.example.almacen.infrastructure.in.dto.Response.VentaAlCreditoResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ComprobanteRequest(

        String operacion,
        Integer tipo_de_comprobante,
        String serie,
        Integer numero,
        Integer sunat_transaction,
        Integer cliente_tipo_de_documento,
        String cliente_numero_de_documento,
        String cliente_denominacion,
        String cliente_direccion,
        String cliente_email,//opcional

        //opc
        String cliente_email_1,

//        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
        Date fecha_de_emision,//DD-MM-AA
        Integer moneda,

        //opc si moneda es diferente a soles
        BigDecimal tipo_de_cambio,

        BigDecimal porcentaje_de_igv,

        //opc que esta null
        BigDecimal descuento_global,
        BigDecimal total_descuento,

        //opcional
        BigDecimal total_anticipo,


        BigDecimal total_gravada, //total sin igv

        //opc null
        BigDecimal total_inafecta,

        BigDecimal total_igv,
        BigDecimal total,

        //opcional
        String observaciones,

        Boolean detraccion,


        Integer tipo_de_nota_de_credito,
        Integer tipo_de_nota_de_debito,

        //opcional para modificar
        Boolean enviar_automaticamente_a_la_sunat,
        Boolean enviar_automaticamente_al_cliente,

        //opc null
        String codigo_unico,

        //opc para agregar
        String condiciones_de_pago,
        String medio_de_pago,
        String formato_de_pdf,


        List<ItemsResponse> items,

        //para editat
        List<GuiaResponse> guias,
        @JsonSerialize(nullsUsing = NullToEmptyStringSerializer.class)
        List<VentaAlCreditoResponse> venta_al_credito
) {
}
