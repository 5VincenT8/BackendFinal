package com.example.almacen.domain.model.comprobante;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RespuestaEmitirComprobrante {

    private Integer tipo_de_comprobante;
    private String serie;
    private Integer numero;
    private String enlace;
    private String enlace_del_p;
    private String enlace_del_xml;
    private String enlace_del_cdr;
    private Boolean aceptada_por_sunat;
    private String sunat_description;
    private String sunat_note;
    private String sunat_responsecode;
    private String sunat_soap_error;
    private String cadena_para_codigo_qr;
    private String codigo_hash;
}
