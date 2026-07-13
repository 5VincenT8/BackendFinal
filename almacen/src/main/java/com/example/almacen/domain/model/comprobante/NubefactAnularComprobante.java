package com.example.almacen.domain.model.comprobante;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class NubefactAnularComprobante {
    Integer numero;
    String enlace;
    String sunat_ticket_numero;
    Boolean aceptada_por_sunat;
    String sunat_description;
    String sunat_note;
    String sunat_responsecode;
    String sunat_soap_error;
    String xml_zip_base64;
    String pdf_zip_base64;
    String cdr_zip_base64;
    String enlace_del_pdf;
    String enlace_del_xml;
    String enlace_del_cdr;
}
