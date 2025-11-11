package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.ContraparteDTO;
import com.bancoldex.abogadosexternos.application.dtos.CreateContraparteDTO;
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

/**
 * Controlador REST para gestión de contrapartes.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@RestController
@RequestMapping("/contrapartes")
@Tag(name = "Contrapartes", description = "Gestión de contrapartes")
public class ContraparteController {

    @Autowired
    private CreateContraparteUseCase createContraparteUseCase;

    @Autowired
    private GetContraparteUseCase getContraparteUseCase;

    @Autowired
    private UpdateContraparteUseCase updateContraparteUseCase;

    @Autowired
    private DeleteContraparteUseCase deleteContraparteUseCase;

    @Operation(summary = "Crear una nueva contraparte")
    @PostMapping
    public ResponseEntity<Map<String, Object>> createContraparte(@Valid @RequestBody CreateContraparteDTO createContraparteDTO) {
        String idContraparte = createContraparteUseCase.execute(createContraparteDTO, "system");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Contraparte creada exitosamente", "id", idContraparte));
    }

    @Operation(summary = "Obtener contraparte por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getContraparte(@PathVariable String id) {
        return getContraparteUseCase.findById(id)
                .map(contraparte -> ResponseEntity.ok(Map.of("success", true, "data", contraparte)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Contraparte no encontrada")));
    }

    @Operation(summary = "Listar todas las contrapartes")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllContrapartes(Pageable pageable) {
        Page<ContraparteDTO> contrapartes = getContraparteUseCase.findAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", contrapartes));
    }

    @Operation(summary = "Obtener contrapartes por tipo de identificación")
    @GetMapping("/tipo/{tipoIdentificacion}")
    public ResponseEntity<Map<String, Object>> getContrapartesByTipo(@PathVariable String tipoIdentificacion) {
        List<ContraparteDTO> contrapartes = getContraparteUseCase.findByTipoIdentificacion(tipoIdentificacion);
        return ResponseEntity.ok(Map.of("success", true, "data", contrapartes));
    }

    @Operation(summary = "Buscar contraparte por número de identificación")
    @GetMapping("/identificacion/{numIdentificacion}")
    public ResponseEntity<Map<String, Object>> getContraparteByIdentificacion(@PathVariable String numIdentificacion) {
        return getContraparteUseCase.findByNumIdentificacion(numIdentificacion)
                .map(contraparte -> ResponseEntity.ok(Map.of("success", true, "data", contraparte)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Contraparte no encontrada")));
    }

    @Operation(summary = "Actualizar una contraparte")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateContraparte(@PathVariable String id,
                                                               @Valid @RequestBody ContraparteDTO contraparteDTO) {
        updateContraparteUseCase.execute(id, contraparteDTO, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Contraparte actualizada exitosamente"));
    }

    @Operation(summary = "Eliminar una contraparte")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteContraparte(@PathVariable String id) {
        deleteContraparteUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Contraparte eliminada exitosamente"));
    }
}