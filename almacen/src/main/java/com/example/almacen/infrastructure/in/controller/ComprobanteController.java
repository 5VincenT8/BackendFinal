package com.example.almacen.infrastructure.in.controller;


import com.example.almacen.domain.model.comprobante.AnularComprobanteSunat;
import com.example.almacen.domain.model.comprobante.ComprobanteSunat;
import com.example.almacen.domain.model.comprobante.NubefactAnularComprobante;
import com.example.almacen.domain.model.comprobante.RespuestaEmitirComprobrante;
import com.example.almacen.domain.model.guia.ConsultaGuia;
import com.example.almacen.domain.model.guia.Guia;
import com.example.almacen.domain.model.guia.RespuestaConsultaGuia;
import com.example.almacen.domain.port.in.NubefactUseCase;
import com.example.almacen.infrastructure.in.dto.Response.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/almacen")
public class ComprobanteController {

    public final NubefactUseCase nubefactUseCase;
    public ComprobanteController(NubefactUseCase nubefactUseCase){
        this.nubefactUseCase = nubefactUseCase;
    }

    @GetMapping("/consultar/guia/{serie}/{numero}")
    public ResponseEntity<ConsultaGuiaResponse> consularGuia(@PathVariable String serie,
                                                             @PathVariable String numero){
        ConsultaGuia consultaGuia = new ConsultaGuia();
        RespuestaConsultaGuia response = nubefactUseCase.consultarGuia(consultaGuia,serie,numero);
        return ResponseEntity.status(HttpStatus.OK).body(ConsultaGuiaResponse.from(response));
    }

    @PostMapping("/emitir/guia")
    public ResponseEntity<?> emitirGuia(@RequestBody Guia guia){
        try {
            RespuestaConsultaGuia guiaRemisionResponse =nubefactUseCase.emitirGuia(guia);
            return ResponseEntity.ok(guiaRemisionResponse);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/previsualizar/guia/{idVenta}")
    public ResponseEntity<Guia> preGuia(@PathVariable Long idVenta){

        Guia guia= new Guia();
        Guia guiaCreated= nubefactUseCase.preGuia(guia,idVenta);
        return ResponseEntity.status(HttpStatus.OK).body(guiaCreated);
    }

    @PostMapping("/anular")
    public ResponseEntity<NubefactAnularComprobanteResponse> anularComprobante(
            @RequestBody AnularComprobanteSunat anularComprobanteSunat){

        NubefactAnularComprobante response = nubefactUseCase.anularComprobante(anularComprobanteSunat);
        return ResponseEntity.status(HttpStatus.OK).body(NubefactAnularComprobanteResponse.from(response));
    }

    @GetMapping("/previsualizar/{idVenta}")
    public ResponseEntity<ComprobanteResponse> previsualizarComprobante(@PathVariable Long idVenta){

        ComprobanteSunat resultado = nubefactUseCase.previsualizacionComprobante(idVenta);

        return ResponseEntity.status(HttpStatus.OK).body(ComprobanteResponse.from(resultado));
    }

    @PostMapping("/emitir/comprobante")
    public ResponseEntity<?> emitirComprobante(@RequestBody ComprobanteSunat comprobante) {
        try {
            // Llamamos al caso de uso.
            // Si SUNAT rechaza, el Service lanzará una RuntimeException
            RespuestaEmitirComprobrante respuesta = nubefactUseCase.enviarComprobante(comprobante);
            return ResponseEntity.ok(respuesta);
        } catch (RuntimeException e) {
            // Si hubo un error (rechazo NUBEFACT o error de conexión)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }


}
