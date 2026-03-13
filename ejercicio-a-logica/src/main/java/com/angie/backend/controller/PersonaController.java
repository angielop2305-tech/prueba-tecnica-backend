package com.angie.backend.controller;

import com.angie.backend.service.PersonaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;

@RestController
@RequestMapping("/personas")
@Tag(name = "Personas")
public class PersonaController {

    private final PersonaService personaService;

    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;
    }

    @PostMapping("/filtrar-impares")
    @Operation(summary = "Filtrar personas con edades impares")
    @ApiResponse(responseCode = "200", description = "Validación realizada correctamente")
    @ApiResponse(responseCode = "400", description = "Error en validaciones")
    public ResponseEntity<HashMap<String, Integer>> procesarPersonas(@RequestBody HashMap<String, Integer> personas) {
        return ResponseEntity.ok(personaService.procesarPersonas(personas));
    }

    @GetMapping("/prueba")
    @Operation(summary = "Procesar el ejemplo dado en el ejercicio")
    @ApiResponse(responseCode = "200", description = "Ejemplo procesado correctamente")
    @ApiResponse(responseCode = "400", description = "Error por número negativo o lista inválida")
    public ResponseEntity<HashMap<String, Integer>> procesarEjemplo() {
        return ResponseEntity.ok(personaService.obtenerPersonasPorDefecto());
    }
}