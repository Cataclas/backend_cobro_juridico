package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.CreateAvalistaCasoDTO;
import com.bancoldex.abogadosexternos.application.dtos.UpdateAvalistaCasoDTO;
import com.bancoldex.abogadosexternos.application.usecases.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Controlador REST para gestión de AvalistaCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@RestController
@RequestMapping("/avalistas-caso")
@Tag(name = "Avalistas-Caso", description = "Gestión de relaciones Avalista-Caso")
public class AvalistaCasoController {

    @Autowired
    private CreateAvalistaCasoUseCase createAvalistaCasoUseCase;

    @Autowired
    private GetAvalistaCasoUseCase getAvalistaCasoUseCase;

    @Autowired
    private UpdateAvalistaCasoUseCase updateAvalistaCasoUseCase;

    @Autowired
    private DeleteAvalistaCasoUseCase deleteAvalistaCasoUseCase;

    @Operation(summary = "Crear nueva relación Avalista-Caso")
    @PostMapping
    public ResponseEntity<Map<String, Object>> createAvalistaCaso(@Valid @RequestBody CreateAvalistaCasoDTO dto) {
        String id = createAvalistaCasoUseCase.execute(dto, "system");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Relación Avalista-Caso creada exitosamente", "id", id));
    }

    @Operation(summary = "Obtener relación Avalista-Caso por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getAvalistaCaso(@PathVariable String id) {
        Map<String, Object> avalistaCaso = getAvalistaCasoUseCase.execute(id);
        return ResponseEntity.ok(Map.of("success", true, "data", avalistaCaso));
    }

    @Operation(summary = "Listar todas las relaciones Avalista-Caso")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllAvalistasCaso(Pageable pageable) {
        Map<String, Object> avalistasCaso = getAvalistaCasoUseCase.executeAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", avalistasCaso));
    }

    @Operation(summary = "Obtener avalistas por caso")
    @GetMapping("/caso/{idCaso}")
    public ResponseEntity<Map<String, Object>> getAvalistasByCaso(@PathVariable String idCaso) {
        var avalistas = getAvalistaCasoUseCase.executeByCaso(idCaso);
        return ResponseEntity.ok(Map.of("success", true, "data", avalistas));
    }

    @Operation(summary = "Obtener casos por avalista")
    @GetMapping("/avalista/{idAvalista}")
    public ResponseEntity<Map<String, Object>> getCasosByAvalista(@PathVariable String idAvalista) {
        var casos = getAvalistaCasoUseCase.executeByAvalista(idAvalista);
        return ResponseEntity.ok(Map.of("success", true, "data", casos));
    }

    @Operation(summary = "Actualizar relación Avalista-Caso")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateAvalistaCaso(@PathVariable String id,
                                                                @Valid @RequestBody UpdateAvalistaCasoDTO dto) {
        updateAvalistaCasoUseCase.execute(id, dto, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Relación Avalista-Caso actualizada exitosamente"));
    }

    @Operation(summary = "Eliminar relación Avalista-Caso")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteAvalistaCaso(@PathVariable String id) {
        deleteAvalistaCasoUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Relación Avalista-Caso eliminada exitosamente"));
    }
}