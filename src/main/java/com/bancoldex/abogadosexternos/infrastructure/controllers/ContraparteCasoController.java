package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.CreateContraparteCasoDTO;
import com.bancoldex.abogadosexternos.application.dtos.UpdateContraparteCasoDTO;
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
 * Controlador REST para gestión de ContraparteCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@RestController
@RequestMapping("/contrapartes-caso")
@Tag(name = "Contrapartes-Caso", description = "Gestión de relaciones Contraparte-Caso")
public class ContraparteCasoController {

    @Autowired
    private CreateContraparteCasoUseCase createContraparteCasoUseCase;

    @Autowired
    private GetContraparteCasoUseCase getContraparteCasoUseCase;

    @Autowired
    private UpdateContraparteCasoUseCase updateContraparteCasoUseCase;

    @Autowired
    private DeleteContraparteCasoUseCase deleteContraparteCasoUseCase;

    @Operation(summary = "Crear nueva relación Contraparte-Caso")
    @PostMapping
    public ResponseEntity<Map<String, Object>> createContraparteCaso(@Valid @RequestBody CreateContraparteCasoDTO dto) {
        String id = createContraparteCasoUseCase.execute(dto, "system");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Relación Contraparte-Caso creada exitosamente", "id", id));
    }

    @Operation(summary = "Obtener relación Contraparte-Caso por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getContraparteCaso(@PathVariable String id) {
        Map<String, Object> contraparteCaso = getContraparteCasoUseCase.execute(id);
        return ResponseEntity.ok(Map.of("success", true, "data", contraparteCaso));
    }

    @Operation(summary = "Listar todas las relaciones Contraparte-Caso")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllContrapartesCaso(Pageable pageable) {
        Map<String, Object> contrapartesCaso = getContraparteCasoUseCase.executeAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", contrapartesCaso));
    }

    @Operation(summary = "Obtener contrapartes por caso")
    @GetMapping("/caso/{idCaso}")
    public ResponseEntity<Map<String, Object>> getContrapartesByCaso(@PathVariable String idCaso) {
        var contrapartes = getContraparteCasoUseCase.executeByCaso(idCaso);
        return ResponseEntity.ok(Map.of("success", true, "data", contrapartes));
    }

    @Operation(summary = "Obtener casos por contraparte")
    @GetMapping("/contraparte/{idContraparte}")
    public ResponseEntity<Map<String, Object>> getCasosByContraparte(@PathVariable String idContraparte) {
        var casos = getContraparteCasoUseCase.executeByContraparte(idContraparte);
        return ResponseEntity.ok(Map.of("success", true, "data", casos));
    }

    @Operation(summary = "Actualizar relación Contraparte-Caso")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateContraparteCaso(@PathVariable String id,
                                                                @Valid @RequestBody UpdateContraparteCasoDTO dto) {
        updateContraparteCasoUseCase.execute(id, dto, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Relación Contraparte-Caso actualizada exitosamente"));
    }

    @Operation(summary = "Eliminar relación Contraparte-Caso")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteContraparteCaso(@PathVariable String id) {
        deleteContraparteCasoUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Relación Contraparte-Caso eliminada exitosamente"));
    }
}