package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.model.comprobante.AnularComprobanteSunat;
import com.example.almacen.domain.model.comprobante.ComprobanteSunat;
import com.example.almacen.domain.model.comprobante.RespuestaEmitirComprobrante;
import com.example.almacen.domain.model.guia.ConsultaGuia;
import com.example.almacen.domain.model.guia.Guia;
import com.example.almacen.domain.model.guia.RespuestaConsultaGuia;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class NubefactPersistenceAdapterTest {

    @Mock private RestTemplate restTemplate;
    @InjectMocks private nubefactPersistenceAdapter adapter;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(adapter, "apiUrl", "https://api.nubefact.com");
        ReflectionTestUtils.setField(adapter, "apiToken", "token-test");
    }

    @Test
    void consultarGuia_DebeRetornarRespuesta() {
        when(restTemplate.postForObject(anyString(), any(), eq(RespuestaConsultaGuia.class)))
                .thenReturn(new RespuestaConsultaGuia());

        assertThat(adapter.consultarGuia(new ConsultaGuia())).isNotNull();
    }

    @Test
    void emitirGuia_DebeRetornarGuia() {
        when(restTemplate.postForObject(anyString(), any(), eq(Guia.class)))
                .thenReturn(new Guia());

        assertThat(adapter.emitirGuia(new Guia())).isNotNull();
    }

    @Test
    void enviarComprobante_DebeRetornarRespuesta() {
        when(restTemplate.postForObject(anyString(), any(), eq(RespuestaEmitirComprobrante.class)))
                .thenReturn(new RespuestaEmitirComprobrante());

        assertThat(adapter.enviarComprobante(new ComprobanteSunat())).isNotNull();
    }

    @Test
    void enviarComprobante_DebeLanzarExcepcion_CuandoFallaConexion() {
        when(restTemplate.postForObject(anyString(), any(), any())).thenThrow(new RuntimeException("API Error"));

        assertThrows(RuntimeException.class, () -> adapter.enviarComprobante(new ComprobanteSunat()));
    }
}