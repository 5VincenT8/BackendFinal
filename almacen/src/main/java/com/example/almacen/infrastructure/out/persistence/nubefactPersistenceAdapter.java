package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.model.comprobante.AnularComprobanteSunat;
import com.example.almacen.domain.model.comprobante.ComprobanteSunat;
import com.example.almacen.domain.model.comprobante.NubefactAnularComprobante;
import com.example.almacen.domain.model.comprobante.RespuestaEmitirComprobrante;
import com.example.almacen.domain.model.guia.ConsultaGuia;
import com.example.almacen.domain.model.guia.Guia;
import com.example.almacen.domain.model.guia.RespuestaConsultaGuia;
import com.example.almacen.domain.port.out.NubefactPort;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class nubefactPersistenceAdapter implements NubefactPort {
    private final RestTemplate restTemplate;


    @Value("${nubefact.uri}")
    private String apiUrl;

    @Value("${nubefact.token}")
    private String apiToken;

    public nubefactPersistenceAdapter(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public RespuestaConsultaGuia consultarGuia(ConsultaGuia consultaGuia){


        HttpEntity<ConsultaGuia> request = new HttpEntity<>(consultaGuia,createHeaders());


        try {
            RespuestaConsultaGuia respuesta = restTemplate.postForObject(apiUrl, request, RespuestaConsultaGuia.class);
            return respuesta;
        } catch (Exception e) {
            // Manejo de errores de conexión o API
            throw new RuntimeException("Error al conectar con NubeFacT: " + e.getMessage());
        }
    }

    @Override
    public  RespuestaConsultaGuia emitirGuia(Guia guia){


        HttpEntity<Guia> request = new HttpEntity<>(guia, createHeaders());


        try {
            return restTemplate.postForObject(apiUrl, request, RespuestaConsultaGuia.class);
        } catch (Exception e) {
            // Manejo de errores de conexión o API
            throw new RuntimeException("Error al conectar con NubeFacT: " + e.getMessage());
        }
    }

    @Override
    public  Guia preGuia(Guia guia, Long idVenta){
        return guia;
    }

    @Override
    public NubefactAnularComprobante anularComprobante(AnularComprobanteSunat anularComprobanteSunat){



        HttpEntity<AnularComprobanteSunat> request = new HttpEntity<>(anularComprobanteSunat, createHeaders());


        try {
            return restTemplate.postForObject(apiUrl, request, NubefactAnularComprobante.class);
        } catch (Exception e) {

            throw new RuntimeException("Error al conectar con NubeFacT: " + e.getMessage());
        }
    }

    @Override
    public RespuestaEmitirComprobrante enviarComprobante(ComprobanteSunat comprobante) {
//
//        try {
//            ObjectMapper mapper = new ObjectMapper();
//
//            String jsonFinal = mapper.writeValueAsString(comprobante);
//            System.out.println("JSON FINAL A ENVIAR: " + jsonFinal);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }



        HttpEntity<ComprobanteSunat> request = new HttpEntity<>(comprobante, createHeaders());

//        try {
//            com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
//            String jsonFinal = mapper.writeValueAsString(comprobante);
//            System.out.println("--- JSON QUE ESTOY ENVIANDO A NUBEFACT ---");
//            System.out.println(jsonFinal);
//        } catch (Exception e) {
//            System.err.println("Error al serializar el JSON: " + e.getMessage());
//        }


        try {
            return restTemplate.postForObject(apiUrl, request, RespuestaEmitirComprobrante.class);
        } catch (Exception e) {

            throw new RuntimeException("Error al conectar con NubeFacT: " + e.getMessage());
        }
    }

    public ComprobanteSunat previsualizacionComprobante(ComprobanteSunat comprobanteSunat) {

        return comprobanteSunat;
    }

    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiToken);
        return headers;
    }
}
