package com.example.almacen.domain.model.comprobante;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ComprobanteSunat {
    String operacion;
    Integer tipo_de_comprobante;
    String serie;
    Integer numero;
    Integer sunat_transaction;
    Integer cliente_tipo_de_documento;
    String cliente_numero_de_documento;
    String cliente_denominacion;
    String cliente_direccion;
    String cliente_email;
    String cliente_email_1;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    Date fecha_de_emision;

    Integer moneda;
    BigDecimal tipo_de_cambio;
    BigDecimal porcentaje_de_igv;
    BigDecimal descuento_global;
    BigDecimal total_descuento;
    BigDecimal total_anticipo;
    BigDecimal total_gravada;

    BigDecimal total_igv;

    BigDecimal total;

    String observaciones;

    Integer tipo_de_nota_de_credito;
    Integer tipo_de_nota_de_debito;
    Boolean enviar_automaticamente_a_la_sunat;
    Boolean enviar_automaticamente_al_cliente;
    String codigo_unico;
    String condiciones_de_pago;
    String medio_de_pago;
    Boolean detracciondetraccion;
    String formato_de_pdf;

    List<Item> items;
    List<Guia> guias;
    List<VentaAlCredito> venta_al_credito;
}
