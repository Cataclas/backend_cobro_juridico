package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.AvalistaDTO;
import com.bancoldex.abogadosexternos.application.dtos.CreateAvalistaDTO;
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
 * Controlador REST para gestión de avalistas.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@RestController
@RequestMapping("/avalistas")
@Tag(name = "Avalistas", description = "Gestión de avalistas")
public class AvalistaController {

    @Autowired
    private CreateAvalistaUseCase createAvalistaUseCase;

    @Autowired
    private GetAvalistaUseCase getAvalistaUseCase;

    @Autowired
    private UpdateAvalistaUseCase updateAvalistaUseCase;

    @Autowired
    private DeleteAvalistaUseCase deleteAvalistaUseCase;

    @Operation(summary = "Crear un nuevo avalista")
    @PostMapping
    public ResponseEntity<Map<String, Object>> createAvalista(@Valid @RequestBody CreateAvalistaDTO createAvalistaDTO) {
        String idAvalista = createAvalistaUseCase.execute(createAvalistaDTO, "system");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Avalista creado exitosamente", "id", idAvalista));
    }

    @Operation(summary = "Obtener avalista por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getAvalista(@PathVariable String id) {
        return getAvalistaUseCase.findById(id)
                .map(avalista -> ResponseEntity.ok(Map.of("success", true, "data", avalista)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Avalista no encontrado")));
    }

    @Operation(summary = "Listar todos los avalistas")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllAvalistas(Pageable pageable) {
        Page<AvalistaDTO> avalistas = getAvalistaUseCase.findAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", avalistas));
    }

    @Operation(summary = "Obtener avalistas por tipo de identificación")
    @GetMapping("/tipo/{tipoIdentificacion}")
    public ResponseEntity<Map<String, Object>> getAvalistasByTipo(@PathVariable String tipoIdentificacion) {
        List<AvalistaDTO> avalistas = getAvalistaUseCase.findByTipoIdentificacion(tipoIdentificacion);
        return ResponseEntity.ok(Map.of("success", true, "data", avalistas));
    }

    @Operation(summary = "Buscar avalista por número de identificación")
    @GetMapping("/identificacion/{numIdentificacion}")
    public ResponseEntity<Map<String, Object>> getAvalistaByIdentificacion(@PathVariable String numIdentificacion) {
        return getAvalistaUseCase.findByNumIdentificacion(numIdentificacion)
                .map(avalista -> ResponseEntity.ok(Map.of("success", true, "data", avalista)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Avalista no encontrado")));
    }

    @Operation(summary = "Actualizar un avalista")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateAvalista(@PathVariable String id,
                                                            @Valid @RequestBody AvalistaDTO avalistaDTO) {
        updateAvalistaUseCase.execute(id, avalistaDTO, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Avalista actualizado exitosamente"));
    }

    @Operation(summary = "Eliminar un avalista")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteAvalista(@PathVariable String id) {
        deleteAvalistaUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Avalista eliminado exitosamente"));
    }
}