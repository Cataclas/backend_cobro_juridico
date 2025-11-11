package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.CreateEtapaTipoProcesoDTO;
import com.bancoldex.abogadosexternos.application.dtos.EtapaTipoProcesoDTO;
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
@RequestMapping("/etapas-tipo-proceso")
@Tag(name = "Etapas Tipo Proceso", description = "Gestión de relación etapas-tipos de proceso")
public class EtapaTipoProcesoController {

    @Autowired
    private CreateEtapaTipoProcesoUseCase createEtapaTipoProcesoUseCase;

    @Autowired
    private GetEtapaTipoProcesoUseCase getEtapaTipoProcesoUseCase;

    @Autowired
    private UpdateEtapaTipoProcesoUseCase updateEtapaTipoProcesoUseCase;

    @Autowired
    private DeleteEtapaTipoProcesoUseCase deleteEtapaTipoProcesoUseCase;

    @Operation(summary = "Crear nueva relación etapa-tipo proceso")
    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@Valid @RequestBody CreateEtapaTipoProcesoDTO dto) {
        String id = createEtapaTipoProcesoUseCase.execute(dto, "system");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Relación creada exitosamente", "id", id));
    }

    @Operation(summary = "Obtener relación por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable String id) {
        return getEtapaTipoProcesoUseCase.findById(id)
                .map(data -> ResponseEntity.ok(Map.of("success", true, "data", data)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Relación no encontrada")));
    }

    @Operation(summary = "Listar todas las relaciones")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll(Pageable pageable) {
        Page<EtapaTipoProcesoDTO> data = getEtapaTipoProcesoUseCase.findAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Obtener etapas por tipo de proceso")
    @GetMapping("/tipo-proceso/{idTipoProceso}")
    public ResponseEntity<Map<String, Object>> getByTipoProceso(@PathVariable String idTipoProceso) {
        List<EtapaTipoProcesoDTO> data = getEtapaTipoProcesoUseCase.findByTipoProceso(idTipoProceso);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Actualizar relación")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable String id,
                                                    @Valid @RequestBody EtapaTipoProcesoDTO dto) {
        updateEtapaTipoProcesoUseCase.execute(id, dto, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Relación actualizada exitosamente"));
    }

    @Operation(summary = "Eliminar relación")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable String id) {
        deleteEtapaTipoProcesoUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Relación eliminada exitosamente"));
    }
}