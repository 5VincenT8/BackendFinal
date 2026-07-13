package com.example.almacen.infrastructure.in.dto.Response;

import com.example.almacen.domain.model.comprobante.ComprobanteSunat;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ComprobanteResponse(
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
        String cliente_email_1,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
        Date fecha_de_emision,//DD-MM-AA

        Integer moneda,
        BigDecimal tipo_de_cambio,
        BigDecimal porcentaje_de_igv,
        BigDecimal descuento_global,
        BigDecimal total_descuento,
        BigDecimal total_anticipo,
        BigDecimal total_gravada, //total sin igv

        BigDecimal total_igv,
        BigDecimal total,

        Boolean detraccion,
        String observaciones,

        Integer tipo_de_nota_de_credito,
        Integer tipo_de_nota_de_debito,
        Boolean enviar_automaticamente_a_la_sunat,
        Boolean enviar_automaticamente_al_cliente,
        String codigo_unico,
        String condiciones_de_pago,
        String medio_de_pago,

        String formato_de_pdf,
        List<ItemsResponse> items,
        List<GuiaResponse> guias,
        List<VentaAlCreditoResponse> venta_al_credito

        ) {
        public static ComprobanteResponse from(ComprobanteSunat comprobanteSunat){
                // 1. Mapear la lista de Items a ItemsResponse
                List<ItemsResponse> itemsMapped = comprobanteSunat.getItems() == null ? List.of() :
                        comprobanteSunat.getItems().stream()
                                .map(ItemsResponse::from) // Asumiendo que ItemsResponse tiene un método estático .from()
                                .collect(Collectors.toList());

                // 2. Mapear la lista de Guías a GuiaResponse
                List<GuiaResponse> guiaMapped = comprobanteSunat.getGuias() == null ? List.of() :
                        comprobanteSunat.getGuias().stream()
                                .map(GuiaResponse::from) // Asumiendo que GuiaResponse tiene un método estático .from()
                                .collect(Collectors.toList());

                // 3. Mapear la lista de Ventas a Crédito a VentaAlCreditoResponse
                List<VentaAlCreditoResponse> ventaCreditoMapped = comprobanteSunat.getVenta_al_credito() == null ? List.of() :
                        comprobanteSunat.getVenta_al_credito().stream()
                                .map(VentaAlCreditoResponse::from) // Asumiendo que VentaAlCreditoResponse tiene un método estático .from()
                                .collect(Collectors.toList());

                return new ComprobanteResponse(
                        comprobanteSunat.getOperacion(),
                        comprobanteSunat.getTipo_de_comprobante(),
                        comprobanteSunat.getSerie(),
                        comprobanteSunat.getNumero(),
                        comprobanteSunat.getSunat_transaction(),
                        comprobanteSunat.getCliente_tipo_de_documento(),
                        comprobanteSunat.getCliente_numero_de_documento(),
                        comprobanteSunat.getCliente_denominacion(),
                        comprobanteSunat.getCliente_direccion(),
                        comprobanteSunat.getCliente_email(),
                        comprobanteSunat.getCliente_email_1(),
                        comprobanteSunat.getFecha_de_emision(),
                        comprobanteSunat.getMoneda(),
                        comprobanteSunat.getTipo_de_cambio(),
                        comprobanteSunat.getPorcentaje_de_igv(),
                        comprobanteSunat.getDescuento_global(),
                        comprobanteSunat.getTotal_descuento(),
                        comprobanteSunat.getTotal_anticipo(),
                        comprobanteSunat.getTotal_gravada(),
                        comprobanteSunat.getTotal_igv(),
                        comprobanteSunat.getTotal(),
                        false,
                        comprobanteSunat.getObservaciones(),
                        comprobanteSunat.getTipo_de_nota_de_credito(),
                        comprobanteSunat.getTipo_de_nota_de_debito(),
                        comprobanteSunat.getEnviar_automaticamente_a_la_sunat(),
                        comprobanteSunat.getEnviar_automaticamente_al_cliente(),
                        comprobanteSunat.getCodigo_unico(),
                        comprobanteSunat.getCondiciones_de_pago(),
                        comprobanteSunat.getMedio_de_pago(),
                        comprobanteSunat.getFormato_de_pdf(),
                        itemsMapped,
                        guiaMapped,
                        ventaCreditoMapped
                );
        }
}
