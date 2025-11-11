package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.CreateParametroDTO;
import com.bancoldex.abogadosexternos.application.dtos.ParametroDTO;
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
@RequestMapping("/parametros")
@Tag(name = "Parámetros", description = "Gestión de parámetros del sistema")
public class ParametroController {

    @Autowired
    private CreateParametroUseCase createParametroUseCase;

    @Autowired
    private GetParametroUseCase getParametroUseCase;

    @Autowired
    private UpdateParametroUseCase updateParametroUseCase;

    @Autowired
    private DeleteParametroUseCase deleteParametroUseCase;

    @Operation(summary = "Crear un nuevo parámetro")
    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@Valid @RequestBody CreateParametroDTO dto) {
        String id = createParametroUseCase.execute(dto, "system");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Parámetro creado exitosamente", "id", id));
    }

    @Operation(summary = "Obtener parámetro por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable String id) {
        return getParametroUseCase.findById(id)
                .map(data -> ResponseEntity.ok(Map.of("success", true, "data", data)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Parámetro no encontrado")));
    }

    @Operation(summary = "Listar todos los parámetros")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll(Pageable pageable) {
        Page<ParametroDTO> data = getParametroUseCase.findAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Listar parámetros activos")
    @GetMapping("/activos")
    public ResponseEntity<Map<String, Object>> getActivos() {
        List<ParametroDTO> data = getParametroUseCase.findAll();
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Obtener parámetros por categoría")
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<Map<String, Object>> getByCategoria(@PathVariable String categoria) {
        List<ParametroDTO> data = getParametroUseCase.findByCategoria(categoria);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Actualizar un parámetro")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable String id,
                                                    @Valid @RequestBody ParametroDTO dto) {
        updateParametroUseCase.execute(id, dto, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Parámetro actualizado exitosamente"));
    }

    @Operation(summary = "Eliminar un parámetro")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable String id) {
        deleteParametroUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Parámetro eliminado exitosamente"));
    }
}