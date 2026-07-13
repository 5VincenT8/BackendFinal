package com.example.almacen.infrastructure.security.config;

import com.example.almacen.infrastructure.security.filter.JwtFilter;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean; // Esta es la clave
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest
public class SecurityConfigTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean // Reemplazo moderno y correcto de @MockBean
    private JwtFilter jwtFilter;

    @MockitoBean // Reemplazo moderno y correcto de @MockBean
    private UserDetailsService userDetailsService;

    @Test
    void cuandoAccesoSinLogin_EntoncesEsRechazado() throws Exception {
        mockMvc.perform(get("/api/v1/almacen/productos"))
                .andExpect(status().isForbidden());
    }

    @Test
    void cuandoAccesoLogin_EntoncesEsPermitido() throws Exception {
        mockMvc.perform(get("/api/v1/almacen/auth/login"))
                .andExpect(status().isOk());
    }
}