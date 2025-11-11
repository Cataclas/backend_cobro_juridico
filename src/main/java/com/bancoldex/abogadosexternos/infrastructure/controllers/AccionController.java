package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.CreateAccionDTO;
import com.bancoldex.abogadosexternos.application.dtos.AccionDTO;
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
@RequestMapping("/acciones")
@Tag(name = "Acciones", description = "Gestión de tipos de acciones legales")
public class AccionController {

    @Autowired
    private CreateAccionUseCase createAccionUseCase;

    @Autowired
    private GetAccionUseCase getAccionUseCase;

    @Autowired
    private UpdateAccionUseCase updateAccionUseCase;

    @Autowired
    private DeleteAccionUseCase deleteAccionUseCase;

    @Operation(summary = "Crear nueva acción legal")
    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@Valid @RequestBody CreateAccionDTO dto) {
        String id = createAccionUseCase.execute(dto, "system");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Acción creada exitosamente", "id", id));
    }

    @Operation(summary = "Obtener acción por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable String id) {
        return getAccionUseCase.findById(id)
                .map(data -> ResponseEntity.ok(Map.of("success", true, "data", data)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Acción no encontrada")));
    }

    @Operation(summary = "Listar todas las acciones")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll(Pageable pageable) {
        Page<AccionDTO> data = getAccionUseCase.findAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Listar acciones activas")
    @GetMapping("/activas")
    public ResponseEntity<Map<String, Object>> getActivas() {
        List<AccionDTO> data = getAccionUseCase.findAll();
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Buscar acciones por nombre")
    @GetMapping("/buscar")
    public ResponseEntity<Map<String, Object>> buscarPorNombre(@RequestParam String nombre) {
        List<AccionDTO> data = getAccionUseCase.findByNombre(nombre);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Actualizar acción")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable String id,
                                                    @Valid @RequestBody AccionDTO dto) {
        updateAccionUseCase.execute(id, dto, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Acción actualizada exitosamente"));
    }

    @Operation(summary = "Eliminar acción")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable String id) {
        deleteAccionUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Acción eliminada exitosamente"));
    }
}