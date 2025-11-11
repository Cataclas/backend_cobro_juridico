package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.CreateTipoProcesoDTO;
import com.bancoldex.abogadosexternos.application.dtos.TipoProcesoDTO;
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
@RequestMapping("/tipos-proceso")
@Tag(name = "Tipos de Proceso", description = "Gestión de tipos de procesos legales")
public class TipoProcesoController {

    @Autowired
    private CreateTipoProcesoUseCase createTipoProcesoUseCase;

    @Autowired
    private GetTipoProcesoUseCase getTipoProcesoUseCase;

    @Autowired
    private UpdateTipoProcesoUseCase updateTipoProcesoUseCase;

    @Autowired
    private DeleteTipoProcesoUseCase deleteTipoProcesoUseCase;

    @Operation(summary = "Crear un nuevo tipo de proceso")
    @PostMapping
    public ResponseEntity<Map<String, Object>> createTipoProceso(@Valid @RequestBody CreateTipoProcesoDTO createTipoProcesoDTO) {
        String id = createTipoProcesoUseCase.execute(createTipoProcesoDTO, "system");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Tipo de proceso creado exitosamente", "id", id));
    }

    @Operation(summary = "Obtener tipo de proceso por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getTipoProceso(@PathVariable String id) {
        return getTipoProcesoUseCase.findById(id)
                .map(tipoProceso -> ResponseEntity.ok(Map.of("success", true, "data", tipoProceso)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Tipo de proceso no encontrado")));
    }

    @Operation(summary = "Listar todos los tipos de proceso")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllTiposProceso(Pageable pageable) {
        Page<TipoProcesoDTO> tiposProceso = getTipoProcesoUseCase.findAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", tiposProceso));
    }

    @Operation(summary = "Listar tipos de proceso activos")
    @GetMapping("/activos")
    public ResponseEntity<Map<String, Object>> getTiposProcesoActivos() {
        List<TipoProcesoDTO> tiposProceso = getTipoProcesoUseCase.findAll();
        return ResponseEntity.ok(Map.of("success", true, "data", tiposProceso));
    }

    @Operation(summary = "Actualizar un tipo de proceso")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateTipoProceso(@PathVariable String id,
                                                               @Valid @RequestBody TipoProcesoDTO tipoProcesoDTO) {
        updateTipoProcesoUseCase.execute(id, tipoProcesoDTO, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Tipo de proceso actualizado exitosamente"));
    }

    @Operation(summary = "Eliminar un tipo de proceso")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteTipoProceso(@PathVariable String id) {
        deleteTipoProcesoUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Tipo de proceso eliminado exitosamente"));
    }
}