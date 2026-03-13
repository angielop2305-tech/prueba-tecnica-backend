package com.angie.backend.ejercicio;

import org.springframework.stereotype.Component;
import java.util.HashMap;
import java.util.Map;

@Component
public class ProcesadorPersonas {

    public HashMap<String, Integer> procesarPersonas(HashMap<String, Integer> personas) {

        if (personas == null || personas.isEmpty()) {
            throw new IllegalArgumentException("La lista de personas es inválida porque es null o está vacía");
        }

        HashMap<String, Integer> resultado = new HashMap<>();

        for (Map.Entry<String, Integer> entry : personas.entrySet()) {

            String nombre = entry.getKey();
            Integer edad = entry.getValue();

            if (edad < 0) {
                throw new IllegalArgumentException("Número negativo encontrado para " + nombre + ": " + edad);

                }

            if (edad % 2 != 0) {
                resultado.put(nombre, edad);
            }
        }

        return resultado;
    }
}