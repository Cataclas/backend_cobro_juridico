package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.CreateJuzgadoDTO;
import com.bancoldex.abogadosexternos.application.dtos.JuzgadoDTO;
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
@RequestMapping("/juzgados")
@Tag(name = "Juzgados", description = "Gestión de juzgados asociados a los casos")
public class JuzgadoController {

    @Autowired
    private CreateJuzgadoUseCase createJuzgadoUseCase;

    @Autowired
    private GetJuzgadoUseCase getJuzgadoUseCase;

    @Autowired
    private UpdateJuzgadoUseCase updateJuzgadoUseCase;

    @Autowired
    private DeleteJuzgadoUseCase deleteJuzgadoUseCase;

    @Operation(summary = "Crear nuevo juzgado")
    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@Valid @RequestBody CreateJuzgadoDTO dto) {
        String id = createJuzgadoUseCase.execute(dto, "system");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Juzgado creado exitosamente", "id", id));
    }

    @Operation(summary = "Obtener juzgado por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable String id) {
        return getJuzgadoUseCase.findById(id)
                .map(data -> ResponseEntity.ok(Map.of("success", true, "data", data)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Juzgado no encontrado")));
    }

    @Operation(summary = "Listar todos los juzgados")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll(Pageable pageable) {
        Page<JuzgadoDTO> data = getJuzgadoUseCase.findAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Listar juzgados activos")
    @GetMapping("/activos")
    public ResponseEntity<Map<String, Object>> getActivos() {
        List<JuzgadoDTO> data = getJuzgadoUseCase.findAll();
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Obtener juzgados por ciudad")
    @GetMapping("/ciudad/{idCiudad}")
    public ResponseEntity<Map<String, Object>> getByCiudad(@PathVariable String idCiudad) {
        List<JuzgadoDTO> data = getJuzgadoUseCase.findByCiudad(idCiudad);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Buscar juzgados por nombre")
    @GetMapping("/buscar")
    public ResponseEntity<Map<String, Object>> buscarPorNombre(@RequestParam String nombre) {
        List<JuzgadoDTO> data = getJuzgadoUseCase.findByNombre(nombre);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Actualizar juzgado")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable String id,
                                                    @Valid @RequestBody JuzgadoDTO dto) {
        updateJuzgadoUseCase.execute(id, dto, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Juzgado actualizado exitosamente"));
    }

    @Operation(summary = "Eliminar juzgado")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable String id) {
        deleteJuzgadoUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Juzgado eliminado exitosamente"));
    }
}