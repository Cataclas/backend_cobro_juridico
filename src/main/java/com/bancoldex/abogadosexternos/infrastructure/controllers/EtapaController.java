package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.CreateEtapaDTO;
import com.bancoldex.abogadosexternos.application.dtos.EtapaDTO;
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
@RequestMapping("/etapas")
@Tag(name = "Etapas", description = "Gestión de etapas de procesos legales")
public class EtapaController {

    @Autowired
    private CreateEtapaUseCase createEtapaUseCase;

    @Autowired
    private GetEtapaUseCase getEtapaUseCase;

    @Autowired
    private UpdateEtapaUseCase updateEtapaUseCase;

    @Autowired
    private DeleteEtapaUseCase deleteEtapaUseCase;

    @Operation(summary = "Crear una nueva etapa")
    @PostMapping
    public ResponseEntity<Map<String, Object>> createEtapa(@Valid @RequestBody CreateEtapaDTO createEtapaDTO) {
        String id = createEtapaUseCase.execute(createEtapaDTO, "system");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Etapa creada exitosamente", "id", id));
    }

    @Operation(summary = "Obtener etapa por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getEtapa(@PathVariable String id) {
        return getEtapaUseCase.findById(id)
                .map(etapa -> ResponseEntity.ok(Map.of("success", true, "data", etapa)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Etapa no encontrada")));
    }

    @Operation(summary = "Listar todas las etapas")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllEtapas(Pageable pageable) {
        Page<EtapaDTO> etapas = getEtapaUseCase.findAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", etapas));
    }

    @Operation(summary = "Listar etapas activas")
    @GetMapping("/activas")
    public ResponseEntity<Map<String, Object>> getEtapasActivas() {
        List<EtapaDTO> etapas = getEtapaUseCase.findAll();
        return ResponseEntity.ok(Map.of("success", true, "data", etapas));
    }

    @Operation(summary = "Actualizar una etapa")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateEtapa(@PathVariable String id,
                                                         @Valid @RequestBody EtapaDTO etapaDTO) {
        updateEtapaUseCase.execute(id, etapaDTO, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Etapa actualizada exitosamente"));
    }

    @Operation(summary = "Eliminar una etapa")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteEtapa(@PathVariable String id) {
        deleteEtapaUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Etapa eliminada exitosamente"));
    }
}