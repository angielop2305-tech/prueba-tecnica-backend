package com.angie.backend.controller;

import com.angie.backend.dto.UsuarioDto;
import com.angie.backend.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "http://localhost:4200")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    @Operation(summary = "Obtener listado de personas con edades impares")
    @ApiResponse(responseCode = "200", description = "Listado obtenido exitosamente")
    public ResponseEntity<Map<String, Integer>> obtenerPersonasImpares() {
        Map<String, Integer> resultado = usuarioService.obtenerPersonasImpares();
        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/edad-maxima")
    @Operation(summary = "Obtener la edad máxima de las personas con edades impares")
    @ApiResponse(responseCode = "200", description = "Edad máxima obtenida exitosamente")
    public ResponseEntity<Integer> obtenerEdadMaxima() {
        Integer edadMaxima = usuarioService.obtenerEdadMaxima();
        return ResponseEntity.ok(edadMaxima);
    }

    @PostMapping
    @Operation(summary = "Procesar usuario con edades impares")
    @ApiResponse(responseCode = "200", description = "Usuario procesado exitosamente")
    @ApiResponse(responseCode = "400", description = "Error de validación")
    public ResponseEntity<Map<String, Integer>> procesarUsuario(@Valid @RequestBody UsuarioDto usuarioDto) {
        Map<String, Integer> resultado = usuarioService.procesarUsuario(usuarioDto);
        return ResponseEntity.ok(resultado);
    }
}