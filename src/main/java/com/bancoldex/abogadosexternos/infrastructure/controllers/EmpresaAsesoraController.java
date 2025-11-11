package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.CreateEmpresaAsesoraDTO;
import com.bancoldex.abogadosexternos.application.dtos.EmpresaAsesoraDTO;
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
@RequestMapping("/empresas-asesoras")
@Tag(name = "Empresas Asesoras", description = "Gestión de empresas que asesoran jurídicamente")
public class EmpresaAsesoraController {

    @Autowired
    private CreateEmpresaAsesoraUseCase createEmpresaAsesoraUseCase;

    @Autowired
    private GetEmpresaAsesoraUseCase getEmpresaAsesoraUseCase;

    @Autowired
    private UpdateEmpresaAsesoraUseCase updateEmpresaAsesoraUseCase;

    @Autowired
    private DeleteEmpresaAsesoraUseCase deleteEmpresaAsesoraUseCase;

    @Operation(summary = "Crear nueva empresa asesora")
    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@Valid @RequestBody CreateEmpresaAsesoraDTO dto) {
        String id = createEmpresaAsesoraUseCase.execute(dto, "system");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Empresa asesora creada exitosamente", "id", id));
    }

    @Operation(summary = "Obtener empresa asesora por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable String id) {
        return getEmpresaAsesoraUseCase.findById(id)
                .map(data -> ResponseEntity.ok(Map.of("success", true, "data", data)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Empresa asesora no encontrada")));
    }

    @Operation(summary = "Listar todas las empresas asesoras")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll(Pageable pageable) {
        Page<EmpresaAsesoraDTO> data = getEmpresaAsesoraUseCase.findAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Listar empresas asesoras activas")
    @GetMapping("/activas")
    public ResponseEntity<Map<String, Object>> getActivas() {
        List<EmpresaAsesoraDTO> data = getEmpresaAsesoraUseCase.findAll();
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Buscar empresas por razón social")
    @GetMapping("/buscar")
    public ResponseEntity<Map<String, Object>> buscarPorRazonSocial(@RequestParam String razonSocial) {
        List<EmpresaAsesoraDTO> data = getEmpresaAsesoraUseCase.findByRazonSocial(razonSocial);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Actualizar empresa asesora")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable String id,
                                                    @Valid @RequestBody EmpresaAsesoraDTO dto) {
        updateEmpresaAsesoraUseCase.execute(id, dto, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Empresa asesora actualizada exitosamente"));
    }

    @Operation(summary = "Eliminar empresa asesora")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable String id) {
        deleteEmpresaAsesoraUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Empresa asesora eliminada exitosamente"));
    }
}