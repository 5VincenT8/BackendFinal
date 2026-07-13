package com.example.almacen.infrastructure.in.dto.Response;

import com.example.almacen.domain.model.comprobante.NubefactAnularComprobante;

public record NubefactAnularComprobanteResponse(
        Integer numero,
        String enlace,
        String sunat_ticket_numero,
        Boolean aceptada_por_sunat,
        String sunat_description,
        String sunat_note,
        String sunat_responsecode,
        String sunat_soap_error,
        String xml_zip_base64,
        String pdf_zip_base64,
        String cdr_zip_base64,
        String enlace_del_pdf,
        String enlace_del_xml,
        String enlace_del_cdr

) {
    public static NubefactAnularComprobanteResponse from(NubefactAnularComprobante anularComprobante){
        return new NubefactAnularComprobanteResponse(
           anularComprobante.getNumero(),
           anularComprobante.getEnlace(),
           anularComprobante.getSunat_ticket_numero(),
           anularComprobante.getAceptada_por_sunat(),
           anularComprobante.getSunat_description(),
           anularComprobante.getSunat_note(),
           anularComprobante.getSunat_responsecode(),
           anularComprobante.getSunat_soap_error(),
           anularComprobante.getXml_zip_base64(),
           anularComprobante.getPdf_zip_base64(),
           anularComprobante.getCdr_zip_base64(),
           anularComprobante.getEnlace_del_pdf(),
           anularComprobante.getEnlace_del_xml(),
           anularComprobante.getEnlace_del_cdr()
        );
    }
}
