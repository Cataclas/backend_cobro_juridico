package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.CampoDTO;
import com.bancoldex.abogadosexternos.application.dtos.CreateCampoDTO;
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
@RequestMapping("/campos")
@Tag(name = "Campos", description = "Gestión de campos dinámicos")
public class CampoController {

    @Autowired
    private CreateCampoUseCase createCampoUseCase;

    @Autowired
    private GetCampoUseCase getCampoUseCase;

    @Autowired
    private UpdateCampoUseCase updateCampoUseCase;

    @Autowired
    private DeleteCampoUseCase deleteCampoUseCase;

    @Operation(summary = "Crear un nuevo campo")
    @PostMapping
    public ResponseEntity<Map<String, Object>> createCampo(@Valid @RequestBody CreateCampoDTO createCampoDTO) {
        String id = createCampoUseCase.execute(createCampoDTO, "system");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Campo creado exitosamente", "id", id));
    }

    @Operation(summary = "Obtener campo por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getCampo(@PathVariable String id) {
        return getCampoUseCase.findById(id)
                .map(campo -> ResponseEntity.ok(Map.of("success", true, "data", campo)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Campo no encontrado")));
    }

    @Operation(summary = "Listar todos los campos")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllCampos(Pageable pageable) {
        Page<CampoDTO> campos = getCampoUseCase.findAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", campos));
    }

    @Operation(summary = "Listar campos activos")
    @GetMapping("/activos")
    public ResponseEntity<Map<String, Object>> getCamposActivos() {
        List<CampoDTO> campos = getCampoUseCase.findAll();
        return ResponseEntity.ok(Map.of("success", true, "data", campos));
    }

    @Operation(summary = "Obtener campos por tipo de dato")
    @GetMapping("/tipo/{tipoDato}")
    public ResponseEntity<Map<String, Object>> getCamposByTipo(@PathVariable String tipoDato) {
        List<CampoDTO> campos = getCampoUseCase.findByTipoDato(tipoDato);
        return ResponseEntity.ok(Map.of("success", true, "data", campos));
    }

    @Operation(summary = "Actualizar un campo")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateCampo(@PathVariable String id,
                                                         @Valid @RequestBody CampoDTO campoDTO) {
        updateCampoUseCase.execute(id, campoDTO, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Campo actualizado exitosamente"));
    }

    @Operation(summary = "Eliminar un campo")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteCampo(@PathVariable String id) {
        deleteCampoUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Campo eliminado exitosamente"));
    }
}