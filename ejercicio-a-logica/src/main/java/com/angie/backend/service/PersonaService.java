package com.angie.backend.service;

import com.angie.backend.ejercicio.ProcesadorPersonas;
import org.springframework.stereotype.Service;
import java.util.HashMap;

@Service
public class PersonaService {

    private final ProcesadorPersonas procesadorPersonas;

    public PersonaService(ProcesadorPersonas procesadorPersonas) {
        this.procesadorPersonas = procesadorPersonas;
    }

    public HashMap<String, Integer> procesarPersonas(HashMap<String, Integer> personas) {
        return procesadorPersonas.procesarPersonas(personas);
    }

    public HashMap<String, Integer> obtenerPersonasPorDefecto() {
        HashMap<String, Integer> personas = new HashMap<>();

        personas.put("Ana", 25);
        personas.put("Carlos", 30);
        personas.put("María", -5);
        personas.put("Juan", 17);
        personas.put("Laura", 42);
        personas.put("Pedro", -12);
        personas.put("Sofía", 29);
        personas.put("Diego", 36);
        personas.put("Elena", -8);
        personas.put("Miguel", 33);

        return procesadorPersonas.procesarPersonas(personas);
    }
}