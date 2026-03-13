package com.angie.backend.controller;

import com.angie.backend.dto.UsuarioDto;
import com.angie.backend.service.UsuarioService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UsuarioController.class)
class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private UsuarioService usuarioService;

    private UsuarioDto usuarioDto;
    private Map<String, Integer> resultadoEsperado;

    @BeforeEach
    void setUp() {
        usuarioDto = new UsuarioDto("Roberto", 35);
        
        resultadoEsperado = new HashMap<>();
        resultadoEsperado.put("Ana", 25);
        resultadoEsperado.put("Juan", 17);
        resultadoEsperado.put("Sofía", 29);
        resultadoEsperado.put("Miguel", 33);
        resultadoEsperado.put("Roberto", 35);
    }

    @Test
    void procesarUsuario_ConDatosValidos_DebeRetornar200YMapaDeEdadesImpares() throws Exception {
        when(usuarioService.procesarUsuario(any(UsuarioDto.class)))
                .thenReturn(resultadoEsperado);

        mockMvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(usuarioDto)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.Ana").value(25))
                .andExpect(jsonPath("$.Juan").value(17))
                .andExpect(jsonPath("$.Sofía").value(29))
                .andExpect(jsonPath("$.Miguel").value(33))
                .andExpect(jsonPath("$.Roberto").value(35));

        verify(usuarioService, times(1)).procesarUsuario(any(UsuarioDto.class));
    }

    @Test
    void procesarUsuario_ConNombreVacio_DebeRetornar400() throws Exception {
        UsuarioDto usuarioInvalido = new UsuarioDto("", 25);

        mockMvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(usuarioInvalido)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.nombre").exists());

        verify(usuarioService, never()).procesarUsuario(any(UsuarioDto.class));
    }

    @Test
    void procesarUsuario_ConNombreNull_DebeRetornar400() throws Exception {
        UsuarioDto usuarioInvalido = new UsuarioDto(null, 25);

        mockMvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(usuarioInvalido)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.nombre").exists());

        verify(usuarioService, never()).procesarUsuario(any(UsuarioDto.class));
    }

    @Test
    void procesarUsuario_ConEdadCero_DebeRetornar400() throws Exception {
        UsuarioDto usuarioInvalido = new UsuarioDto("Juan", 0);

        mockMvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(usuarioInvalido)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.edad").exists());

        verify(usuarioService, never()).procesarUsuario(any(UsuarioDto.class));
    }

    @Test
    void procesarUsuario_ConEdadNegativa_DebeRetornar400() throws Exception {
        UsuarioDto usuarioInvalido = new UsuarioDto("Pedro", -5);

        mockMvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(usuarioInvalido)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.edad").exists());

        verify(usuarioService, never()).procesarUsuario(any(UsuarioDto.class));
    }

    @Test
    void procesarUsuario_ConEdadNull_DebeRetornar400() throws Exception {
        UsuarioDto usuarioInvalido = new UsuarioDto("Maria", null);

        mockMvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(usuarioInvalido)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.edad").exists());

        verify(usuarioService, never()).procesarUsuario(any(UsuarioDto.class));
    }

    @Test
    void procesarUsuario_CuandoServiceLanzaExcepcion_DebeRetornar400ConMensaje() throws Exception {
        when(usuarioService.procesarUsuario(any(UsuarioDto.class)))
                .thenThrow(new IllegalArgumentException("Número negativo encontrado para María: -5"));

        mockMvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(usuarioDto)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Número negativo encontrado para María: -5"));

        verify(usuarioService, times(1)).procesarUsuario(any(UsuarioDto.class));
    }

    @Test
    void procesarUsuario_ConMultiplesErroresDeValidacion_DebeRetornar400ConTodosLosErrores() throws Exception {
        UsuarioDto usuarioInvalido = new UsuarioDto("", 0);

        mockMvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(usuarioInvalido)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.nombre").exists())
                .andExpect(jsonPath("$.edad").exists());

        verify(usuarioService, never()).procesarUsuario(any(UsuarioDto.class));
    }

    @Test
    void procesarUsuario_ConEdadImpar_DebeInvocarServiceCorrectamente() throws Exception {
        UsuarioDto usuarioImpar = new UsuarioDto("Camila", 27);
        when(usuarioService.procesarUsuario(any(UsuarioDto.class)))
                .thenReturn(resultadoEsperado);

        mockMvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(usuarioImpar)))
                .andExpect(status().isOk());

        verify(usuarioService).procesarUsuario(argThat(dto -> 
            dto.getNombre().equals("Camila") && dto.getEdad().equals(27)
        ));
    }

    @Test
    void procesarUsuario_ConEdadPar_DebeInvocarServiceCorrectamente() throws Exception {
        UsuarioDto usuarioPar = new UsuarioDto("Luis", 40);
        Map<String, Integer> resultadoSinLuis = new HashMap<>();
        resultadoSinLuis.put("Ana", 25);
        resultadoSinLuis.put("Juan", 17);

        when(usuarioService.procesarUsuario(any(UsuarioDto.class)))
                .thenReturn(resultadoSinLuis);

        mockMvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(usuarioPar)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.Luis").doesNotExist());

        verify(usuarioService, times(1)).procesarUsuario(any(UsuarioDto.class));
    }
}
