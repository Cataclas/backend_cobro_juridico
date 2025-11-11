package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.CreateEtapaCasoDTO;
import com.bancoldex.abogadosexternos.application.dtos.EtapaCasoDTO;
import com.bancoldex.abogadosexternos.application.usecases.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/etapas-casos")
@Tag(name = "Etapas Casos", description = "Gestión de etapas específicas de casos")
public class EtapaCasoController {

    @Autowired
    private CreateEtapaCasoUseCase createEtapaCasoUseCase;

    @Autowired
    private GetEtapaCasoUseCase getEtapaCasoUseCase;

    @Autowired
    private UpdateEtapaCasoUseCase updateEtapaCasoUseCase;

    @Autowired
    private DeleteEtapaCasoUseCase deleteEtapaCasoUseCase;

    @Operation(summary = "Crear nueva etapa de caso")
    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@Valid @RequestBody CreateEtapaCasoDTO dto) {
        String id = createEtapaCasoUseCase.execute(dto, "system");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Etapa de caso creada exitosamente", "id", id));
    }

    @Operation(summary = "Obtener etapa de caso por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable String id) {
        return getEtapaCasoUseCase.findById(id)
                .map(data -> ResponseEntity.ok(Map.of("success", true, "data", data)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Etapa de caso no encontrada")));
    }

    @Operation(summary = "Listar todas las etapas de casos")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll(Pageable pageable) {
        Page<EtapaCasoDTO> data = getEtapaCasoUseCase.findAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Obtener etapas por caso")
    @GetMapping("/caso/{idCaso}")
    public ResponseEntity<Map<String, Object>> getByCaso(@PathVariable String idCaso) {
        List<EtapaCasoDTO> data = getEtapaCasoUseCase.findByCaso(idCaso);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Obtener etapas por estado")
    @GetMapping("/estado/{estado}")
    public ResponseEntity<Map<String, Object>> getByEstado(@PathVariable String estado) {
        List<EtapaCasoDTO> data = getEtapaCasoUseCase.findByEstado(estado);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Actualizar etapa de caso")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable String id,
                                                    @Valid @RequestBody EtapaCasoDTO dto) {
        updateEtapaCasoUseCase.execute(id, dto, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Etapa de caso actualizada exitosamente"));
    }

    @Operation(summary = "Eliminar etapa de caso")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable String id) {
        deleteEtapaCasoUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Etapa de caso eliminada exitosamente"));
    }
}