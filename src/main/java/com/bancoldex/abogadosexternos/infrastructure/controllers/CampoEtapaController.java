package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.CampoEtapaDTO;
import com.bancoldex.abogadosexternos.application.dtos.CreateCampoEtapaDTO;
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
@RequestMapping("/campos-etapa")
@Tag(name = "Campos Etapa", description = "Gestión de configuración de campos por etapa")
public class CampoEtapaController {

    @Autowired
    private CreateCampoEtapaUseCase createCampoEtapaUseCase;

    @Autowired
    private GetCampoEtapaUseCase getCampoEtapaUseCase;

    @Autowired
    private UpdateCampoEtapaUseCase updateCampoEtapaUseCase;

    @Autowired
    private DeleteCampoEtapaUseCase deleteCampoEtapaUseCase;

    @Operation(summary = "Crear nueva configuración campo-etapa")
    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@Valid @RequestBody CreateCampoEtapaDTO dto) {
        String id = createCampoEtapaUseCase.execute(dto, "system");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Configuración creada exitosamente", "id", id));
    }

    @Operation(summary = "Obtener configuración por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable String id) {
        return getCampoEtapaUseCase.findById(id)
                .map(data -> ResponseEntity.ok(Map.of("success", true, "data", data)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Configuración no encontrada")));
    }

    @Operation(summary = "Listar todas las configuraciones")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll(Pageable pageable) {
        Page<CampoEtapaDTO> data = getCampoEtapaUseCase.findAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Obtener campos por etapa-tipo-proceso")
    @GetMapping("/etapa-tipo-proceso/{idEtapasTipoProceso}")
    public ResponseEntity<Map<String, Object>> getByEtapaTipoProceso(@PathVariable String idEtapasTipoProceso) {
        List<CampoEtapaDTO> data = getCampoEtapaUseCase.findByEtapaTipoProceso(idEtapasTipoProceso);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Actualizar configuración")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable String id,
                                                    @Valid @RequestBody CampoEtapaDTO dto) {
        updateCampoEtapaUseCase.execute(id, dto, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Configuración actualizada exitosamente"));
    }

    @Operation(summary = "Eliminar configuración")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable String id) {
        deleteCampoEtapaUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Configuración eliminada exitosamente"));
    }
}