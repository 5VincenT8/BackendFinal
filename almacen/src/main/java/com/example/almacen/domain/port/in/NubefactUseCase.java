package com.example.almacen.domain.port.in;

import com.example.almacen.domain.model.comprobante.AnularComprobanteSunat;
import com.example.almacen.domain.model.comprobante.ComprobanteSunat;
import com.example.almacen.domain.model.comprobante.NubefactAnularComprobante;
import com.example.almacen.domain.model.comprobante.RespuestaEmitirComprobrante;
import com.example.almacen.domain.model.guia.ConsultaGuia;
import com.example.almacen.domain.model.guia.Guia;
import com.example.almacen.domain.model.guia.RespuestaConsultaGuia;

public interface NubefactUseCase {
    ComprobanteSunat previsualizacionComprobante( Long idVenta);
    RespuestaEmitirComprobrante enviarComprobante(ComprobanteSunat comprobanteSunat);
    NubefactAnularComprobante anularComprobante(AnularComprobanteSunat  anularComprobanteSunat);

    Guia preGuia(Guia guia, Long idVenta);
    RespuestaConsultaGuia emitirGuia(Guia guia);
    RespuestaConsultaGuia consultarGuia(ConsultaGuia consultaGuia, String serie, String numero);
}
