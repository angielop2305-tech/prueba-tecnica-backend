package com.angie.backend.service;

import com.angie.backend.dto.UsuarioDto;
import com.angie.backend.ejercicio.ProcesadorPersonas;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private ProcesadorPersonas procesadorPersonas;

    @InjectMocks
    private UsuarioService usuarioService;

    private UsuarioDto usuarioDto;

    @BeforeEach
    void setUp() {
        usuarioDto = new UsuarioDto("Roberto", 35);
    }

    @Test
    void procesarUsuario_ConUsuarioValido_DebeRetornarMapaConEdadesImpares() {
        HashMap<String, Integer> resultadoEsperado = new HashMap<>();
        resultadoEsperado.put("Ana", 25);
        resultadoEsperado.put("Juan", 17);
        resultadoEsperado.put("Sofía", 29);
        resultadoEsperado.put("Miguel", 33);
        resultadoEsperado.put("Roberto", 35);

        when(procesadorPersonas.procesarPersonas(any(HashMap.class)))
                .thenReturn(resultadoEsperado);

        Map<String, Integer> resultado = usuarioService.procesarUsuario(usuarioDto);

        assertNotNull(resultado);
        assertEquals(5, resultado.size());
        assertTrue(resultado.containsKey("Roberto"));
        assertEquals(35, resultado.get("Roberto"));
        verify(procesadorPersonas, times(1)).procesarPersonas(any(HashMap.class));
    }

    @Test
    void procesarUsuario_DebeAgregarUsuarioAlHashMap() {
        HashMap<String, Integer> resultadoEsperado = new HashMap<>();
        resultadoEsperado.put("Roberto", 35);

        when(procesadorPersonas.procesarPersonas(any(HashMap.class)))
                .thenReturn(resultadoEsperado);

        Map<String, Integer> resultado = usuarioService.procesarUsuario(usuarioDto);

        verify(procesadorPersonas).procesarPersonas(argThat(mapa -> 
            mapa.containsKey("Roberto") && mapa.get("Roberto").equals(35)
        ));
    }

    @Test
    void procesarUsuario_ConEdadPar_NoDebeAparecerEnResultado() {
        UsuarioDto usuarioPar = new UsuarioDto("Pedro", 40);
        HashMap<String, Integer> resultadoEsperado = new HashMap<>();
        resultadoEsperado.put("Ana", 25);
        resultadoEsperado.put("Juan", 17);

        when(procesadorPersonas.procesarPersonas(any(HashMap.class)))
                .thenReturn(resultadoEsperado);

        Map<String, Integer> resultado = usuarioService.procesarUsuario(usuarioPar);

        assertNotNull(resultado);
        assertFalse(resultado.containsKey("Pedro"));
    }

    @Test
    void procesarUsuario_CuandoProcesadorLanzaExcepcion_DebePropagarlaa() {
        when(procesadorPersonas.procesarPersonas(any(HashMap.class)))
                .thenThrow(new IllegalArgumentException("Número negativo encontrado"));

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> usuarioService.procesarUsuario(usuarioDto)
        );

        assertEquals("Número negativo encontrado", exception.getMessage());
        verify(procesadorPersonas, times(1)).procesarPersonas(any(HashMap.class));
    }
}
