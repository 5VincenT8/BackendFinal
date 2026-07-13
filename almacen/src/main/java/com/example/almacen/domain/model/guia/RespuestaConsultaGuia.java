package com.example.almacen.domain.model.guia;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RespuestaConsultaGuia {
    private Integer tipo_de_comprobante;
    private String serie;
    private Integer numero;
    private String enlace;
    private Boolean aceptada_por_sunat;
    private String sunat_description;
    private String sunat_note;
    private String sunat_responsecode;
    private String sunat_soap_error;
    private String pdf_zip_base64;
    private String xml_zip_base64;
    private String cdr_zip_base64;
    private String cadena_para_codigo_qr;
    private String enlace_del_pdf;
    private String enlace_del_xml;
    private String enlace_del_cdr;
}
