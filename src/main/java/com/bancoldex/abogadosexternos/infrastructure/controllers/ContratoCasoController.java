package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.CreateContratoCasoDTO;
import com.bancoldex.abogadosexternos.application.dtos.UpdateContratoCasoDTO;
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
 * Controlador REST para gestión de ContratoCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@RestController
@RequestMapping("/contratos-caso")
@Tag(name = "Contratos-Caso", description = "Gestión de relaciones Contrato-Caso")
public class ContratoCasoController {

    @Autowired
    private CreateContratoCasoUseCase createContratoCasoUseCase;

    @Autowired
    private GetContratoCasoUseCase getContratoCasoUseCase;

    @Autowired
    private UpdateContratoCasoUseCase updateContratoCasoUseCase;

    @Autowired
    private DeleteContratoCasoUseCase deleteContratoCasoUseCase;

    @Operation(summary = "Crear nueva relación Contrato-Caso")
    @PostMapping
    public ResponseEntity<Map<String, Object>> createContratoCaso(@Valid @RequestBody CreateContratoCasoDTO dto) {
        String id = createContratoCasoUseCase.execute(dto, "system");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Relación Contrato-Caso creada exitosamente", "id", id));
    }

    @Operation(summary = "Obtener relación Contrato-Caso por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getContratoCaso(@PathVariable String id) {
        Map<String, Object> contratoCaso = getContratoCasoUseCase.execute(id);
        return ResponseEntity.ok(Map.of("success", true, "data", contratoCaso));
    }

    @Operation(summary = "Listar todas las relaciones Contrato-Caso")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllContratosCaso(Pageable pageable) {
        Map<String, Object> contratosCaso = getContratoCasoUseCase.executeAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", contratosCaso));
    }

    @Operation(summary = "Obtener contratos por caso")
    @GetMapping("/caso/{idCaso}")
    public ResponseEntity<Map<String, Object>> getContratosByCaso(@PathVariable String idCaso) {
        var contratos = getContratoCasoUseCase.executeByCaso(idCaso);
        return ResponseEntity.ok(Map.of("success", true, "data", contratos));
    }

    @Operation(summary = "Obtener casos por contrato")
    @GetMapping("/contrato/{idContrato}")
    public ResponseEntity<Map<String, Object>> getCasosByContrato(@PathVariable String idContrato) {
        var casos = getContratoCasoUseCase.executeByContrato(idContrato);
        return ResponseEntity.ok(Map.of("success", true, "data", casos));
    }

    @Operation(summary = "Actualizar relación Contrato-Caso")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateContratoCaso(@PathVariable String id,
                                                                @Valid @RequestBody UpdateContratoCasoDTO dto) {
        updateContratoCasoUseCase.execute(id, dto, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Relación Contrato-Caso actualizada exitosamente"));
    }

    @Operation(summary = "Eliminar relación Contrato-Caso")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteContratoCaso(@PathVariable String id) {
        deleteContratoCasoUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Relación Contrato-Caso eliminada exitosamente"));
    }
}