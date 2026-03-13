package com.angie.backend.ejercicio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

class ProcesadorPersonasTest {

    private ProcesadorPersonas procesadorPersonas;

    @BeforeEach
    void setUp() {
        procesadorPersonas = new ProcesadorPersonas();
    }

    @Test
    void procesarPersonas_ConHashMapValido_DebeRetornarSoloEdadesImpares() {
        HashMap<String, Integer> personas = new HashMap<>();
        personas.put("Ana", 25);
        personas.put("Carlos", 30);
        personas.put("Juan", 17);
        personas.put("Laura", 42);
        personas.put("Sofía", 29);

        HashMap<String, Integer> resultado = procesadorPersonas.procesarPersonas(personas);

        assertNotNull(resultado);
        assertEquals(3, resultado.size());
        assertTrue(resultado.containsKey("Ana"));
        assertTrue(resultado.containsKey("Juan"));
        assertTrue(resultado.containsKey("Sofía"));
        assertFalse(resultado.containsKey("Carlos"));
        assertFalse(resultado.containsKey("Laura"));
        assertEquals(25, resultado.get("Ana"));
        assertEquals(17, resultado.get("Juan"));
        assertEquals(29, resultado.get("Sofía"));
    }

    @Test
    void procesarPersonas_ConHashMapNull_DebeLanzarIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> procesadorPersonas.procesarPersonas(null)
        );

        assertEquals("La lista de personas es inválida porque es null o está vacía", 
                     exception.getMessage());
    }

    @Test
    void procesarPersonas_ConHashMapVacio_DebeLanzarIllegalArgumentException() {
        HashMap<String, Integer> personasVacio = new HashMap<>();

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> procesadorPersonas.procesarPersonas(personasVacio)
        );

        assertEquals("La lista de personas es inválida porque es null o está vacía", 
                     exception.getMessage());
    }

    @Test
    void procesarPersonas_ConEdadNegativa_DebeLanzarIllegalArgumentExceptionConNumero() {
        HashMap<String, Integer> personas = new HashMap<>();
        personas.put("Ana", 25);
        personas.put("María", -5);

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> procesadorPersonas.procesarPersonas(personas)
        );

        assertTrue(exception.getMessage().contains("Número negativo encontrado"));
        assertTrue(exception.getMessage().contains("María"));
        assertTrue(exception.getMessage().contains("-5"));
    }

    @Test
    void procesarPersonas_ConVariasEdadesNegativas_DebeLanzarExcepcionEnLaPrimera() {
        HashMap<String, Integer> personas = new HashMap<>();
        personas.put("Pedro", -12);
        personas.put("Elena", -8);
        personas.put("Ana", 25);

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> procesadorPersonas.procesarPersonas(personas)
        );

        assertTrue(exception.getMessage().contains("Número negativo encontrado"));
    }

    @Test
    void procesarPersonas_ConSoloEdadesPares_DebeRetornarHashMapVacio() {
        HashMap<String, Integer> personas = new HashMap<>();
        personas.put("Carlos", 30);
        personas.put("Laura", 42);
        personas.put("Diego", 36);

        HashMap<String, Integer> resultado = procesadorPersonas.procesarPersonas(personas);

        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());
    }

    @Test
    void procesarPersonas_ConSoloEdadesImpares_DebeRetornarTodasLasPersonas() {
        HashMap<String, Integer> personas = new HashMap<>();
        personas.put("Ana", 25);
        personas.put("Juan", 17);
        personas.put("Sofía", 29);
        personas.put("Miguel", 33);

        HashMap<String, Integer> resultado = procesadorPersonas.procesarPersonas(personas);

        assertNotNull(resultado);
        assertEquals(4, resultado.size());
        assertEquals(personas, resultado);
    }

    @Test
    void procesarPersonas_ConEdadUno_DebeIncluirla() {
        HashMap<String, Integer> personas = new HashMap<>();
        personas.put("Bebé", 1);

        HashMap<String, Integer> resultado = procesadorPersonas.procesarPersonas(personas);

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertTrue(resultado.containsKey("Bebé"));
        assertEquals(1, resultado.get("Bebé"));
    }

    @Test
    void procesarPersonas_ConEdadesMuyGrandes_DebeFuncionarCorrectamente() {
        HashMap<String, Integer> personas = new HashMap<>();
        personas.put("Anciano1", 99);
        personas.put("Anciano2", 100);
        personas.put("Anciano3", 101);

        HashMap<String, Integer> resultado = procesadorPersonas.procesarPersonas(personas);

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertTrue(resultado.containsKey("Anciano1"));
        assertTrue(resultado.containsKey("Anciano3"));
        assertFalse(resultado.containsKey("Anciano2"));
    }

    @Test
    void procesarPersonas_ConMuchasPersonas_DebeFiltrarCorrectamente() {
        HashMap<String, Integer> personas = new HashMap<>();
        personas.put("Ana", 25);
        personas.put("Carlos", 30);
        personas.put("Juan", 17);
        personas.put("Laura", 42);
        personas.put("Sofía", 29);
        personas.put("Diego", 36);
        personas.put("Miguel", 33);
        personas.put("Roberto", 35);

        HashMap<String, Integer> resultado = procesadorPersonas.procesarPersonas(personas);

        assertNotNull(resultado);
        assertEquals(5, resultado.size());
        
        resultado.values().forEach(edad -> 
            assertTrue(edad % 2 != 0, "La edad " + edad + " debería ser impar")
        );
    }
}
