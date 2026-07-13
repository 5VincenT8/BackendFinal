package com.example.almacen.infrastructure.in.dto.Response;

import com.example.almacen.domain.model.guia.RespuestaConsultaGuia;
import com.fasterxml.jackson.annotation.JsonProperty;

public record ConsultaGuiaResponse (
        @JsonProperty("tipo_de_comprobante") Integer tipoDeComprobante,
        @JsonProperty("serie") String serie,
        @JsonProperty("numero") Integer numero,
        @JsonProperty("enlace") String enlace,
        @JsonProperty("aceptada_por_sunat") boolean aceptadaPorSunat,
        @JsonProperty("sunat_description") String sunatDescription,
        @JsonProperty("sunat_note") String sunatNote,
        @JsonProperty("sunat_responsecode") String sunatResponseCode,
        @JsonProperty("sunat_soap_error") String sunatSoapError,
        @JsonProperty("pdf_zip_base64") String pdfZipBase64,
        @JsonProperty("xml_zip_base64") String xmlZipBase64,
        @JsonProperty("cdr_zip_base64") String cdrZipBase64,
        @JsonProperty("cadena_para_codigo_qr") String cadenaParaCodigoQr,
        @JsonProperty("enlace_del_pdf") String enlaceDelPdf,
        @JsonProperty("enlace_del_xml") String enlaceDelXml,
        @JsonProperty("enlace_del_cdr") String enlaceDelCdr
){
    public static ConsultaGuiaResponse from(RespuestaConsultaGuia r){
        return new ConsultaGuiaResponse(
                r.getTipo_de_comprobante(),
                r.getSerie(),
                r.getNumero(),
                r.getEnlace(),
                r.getAceptada_por_sunat(),
                r.getSunat_description(),
                r.getSunat_note(),
                r.getSunat_responsecode(),
                r.getSunat_soap_error(),
                r.getPdf_zip_base64(),
                r.getXml_zip_base64(),
                r.getCdr_zip_base64(),
                r.getCadena_para_codigo_qr(),
                r.getEnlace_del_pdf(),
                r.getEnlace_del_xml(),
                r.getEnlace_del_cdr()
        );
    }
}
