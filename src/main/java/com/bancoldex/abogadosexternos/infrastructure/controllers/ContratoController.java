package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.CreateContratoDTO;
import com.bancoldex.abogadosexternos.application.dtos.UpdateContratoDTO;
import com.bancoldex.abogadosexternos.application.usecases.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Controlador REST para gestión de contratos.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@RestController
@RequestMapping("/contratos")
@Tag(name = "Contratos", description = "Gestión de contratos")
public class ContratoController {

    @Autowired
    private CreateContratoUseCase createContratoUseCase;

    @Autowired
    private GetContratoUseCase getContratoUseCase;

    @Autowired
    private UpdateContratoUseCase updateContratoUseCase;

    @Autowired
    private DeleteContratoUseCase deleteContratoUseCase;

    @Operation(summary = "Crear un nuevo contrato")
    @PostMapping
    public ResponseEntity<Map<String, Object>> createContrato(@Valid @RequestBody CreateContratoDTO createContratoDTO) {
        String idContrato = createContratoUseCase.execute(createContratoDTO, "system");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Contrato creado exitosamente", "id", idContrato));
    }

    @Operation(summary = "Obtener contrato por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getContrato(@PathVariable String id) {
        Map<String, Object> contrato = getContratoUseCase.execute(id);
        return ResponseEntity.ok(Map.of("success", true, "data", contrato));
    }

    @Operation(summary = "Listar todos los contratos")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllContratos(Pageable pageable) {
        Map<String, Object> contratos = getContratoUseCase.executeAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", contratos));
    }

    @Operation(summary = "Buscar contrato por número")
    @GetMapping("/numero/{numContrato}")
    public ResponseEntity<Map<String, Object>> getContratoByNumero(@PathVariable String numContrato) {
        var contratos = getContratoUseCase.executeByNumContrato(numContrato);
        return ResponseEntity.ok(Map.of("success", true, "data", contratos));
    }

    @Operation(summary = "Actualizar un contrato")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateContrato(@PathVariable String id,
                                                            @Valid @RequestBody UpdateContratoDTO contratoDTO) {
        updateContratoUseCase.execute(id, contratoDTO, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Contrato actualizado exitosamente"));
    }

    @Operation(summary = "Eliminar un contrato")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteContrato(@PathVariable String id) {
        deleteContratoUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Contrato eliminado exitosamente"));
    }
}