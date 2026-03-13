package com.angie.backend.service;

import com.angie.backend.dto.UsuarioDto;
import com.angie.backend.ejercicio.ProcesadorPersonas;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class UsuarioService {

    private final ProcesadorPersonas procesadorPersonas;
    private final HashMap<String, Integer> personasEnMemoria;

    public UsuarioService(ProcesadorPersonas procesadorPersonas) {
        this.procesadorPersonas = procesadorPersonas;
        this.personasEnMemoria = new HashMap<>();
    }

    public Map<String, Integer> obtenerPersonasImpares() {
        if (personasEnMemoria.isEmpty()) {
            return new HashMap<>();
        }
        return procesadorPersonas.procesarPersonas(new HashMap<>(personasEnMemoria));
    }

    public Integer obtenerEdadMaxima() {
        Map<String, Integer> personasImpares = obtenerPersonasImpares();
        if (personasImpares.isEmpty()) {
            return 0;
        }
        return personasImpares.values().stream()
                .max(Integer::compareTo)
                .orElse(0);
    }

    public Map<String, Integer> procesarUsuario(UsuarioDto usuarioDto) {
        personasEnMemoria.put(usuarioDto.getNombre(), usuarioDto.getEdad());
        return procesadorPersonas.procesarPersonas(new HashMap<>(personasEnMemoria));
    }
}