package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.AbogadoExternoDTO;
import com.bancoldex.abogadosexternos.application.dtos.CreateAbogadoExternoDTO;
import com.bancoldex.abogadosexternos.application.dtos.UpdateAbogadoExternoDTO;
import com.bancoldex.abogadosexternos.application.usecases.CreateAbogadoExternoUseCase;
import com.bancoldex.abogadosexternos.application.usecases.DeleteAbogadoExternoUseCase;
import com.bancoldex.abogadosexternos.application.usecases.GetAbogadoExternoUseCase;
import com.bancoldex.abogadosexternos.application.usecases.UpdateAbogadoExternoUseCase;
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

/**
 * Controlador REST para AbogadoExterno.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@RestController
@RequestMapping("/abogados-externos")
@Tag(name = "Abogados Externos", description = "Gestión de abogados externos")
public class AbogadoExternoController {

    private final CreateAbogadoExternoUseCase createUseCase;
    private final GetAbogadoExternoUseCase getUseCase;
    private final UpdateAbogadoExternoUseCase updateUseCase;
    private final DeleteAbogadoExternoUseCase deleteUseCase;

    @Autowired
    public AbogadoExternoController(CreateAbogadoExternoUseCase createUseCase,
                                   GetAbogadoExternoUseCase getUseCase,
                                   UpdateAbogadoExternoUseCase updateUseCase,
                                   DeleteAbogadoExternoUseCase deleteUseCase) {
        this.createUseCase = createUseCase;
        this.getUseCase = getUseCase;
        this.updateUseCase = updateUseCase;
        this.deleteUseCase = deleteUseCase;
    }

    @PostMapping
    @Operation(summary = "Crear abogado externo")
    public ResponseEntity<AbogadoExternoDTO> create(@Valid @RequestBody CreateAbogadoExternoDTO dto,
                                                   @RequestHeader("X-Usuario") String usuario) {
        AbogadoExternoDTO result = createUseCase.execute(dto, usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener abogado externo por ID")
    public ResponseEntity<java.util.Map<String, Object>> getById(@PathVariable String id) {
        return getUseCase.findById(id)
                .map(dto -> ResponseEntity.ok(java.util.Map.of(
                    "success", true,
                    "data", dto,
                    "message", "Abogado externo encontrado exitosamente"
                )))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(java.util.Map.of(
                    "success", false,
                    "message", "Abogado externo no encontrado"
                )));
    }

    @GetMapping
    @Operation(summary = "Listar todos los abogados externos")
    public ResponseEntity<List<AbogadoExternoDTO>> getAll() {
        List<AbogadoExternoDTO> result = getUseCase.findAll();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/paginado")
    @Operation(summary = "Listar abogados externos paginado")
    public ResponseEntity<Page<AbogadoExternoDTO>> getAllPaginated(Pageable pageable) {
        Page<AbogadoExternoDTO> result = getUseCase.findAll(pageable);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/activos")
    @Operation(summary = "Listar abogados externos activos")
    public ResponseEntity<List<AbogadoExternoDTO>> getActivos() {
        List<AbogadoExternoDTO> result = getUseCase.findActivos();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/identificacion/{numIdentificacion}")
    @Operation(summary = "Buscar por número de identificación")
    public ResponseEntity<AbogadoExternoDTO> getByNumIdentificacion(@PathVariable String numIdentificacion) {
        return getUseCase.findByNumIdentificacion(numIdentificacion)
                .map(dto -> ResponseEntity.ok(dto))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/tarjeta/{numTarjeta}")
    @Operation(summary = "Buscar por número de tarjeta profesional")
    public ResponseEntity<AbogadoExternoDTO> getByNumTarjeta(@PathVariable String numTarjeta) {
        return getUseCase.findByNumTarjetaProfesional(numTarjeta)
                .map(dto -> ResponseEntity.ok(dto))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/usuario/{idUsuario}")
    @Operation(summary = "Buscar por ID de usuario")
    public ResponseEntity<java.util.Map<String, Object>> getByIdUsuario(@PathVariable String idUsuario) {
        return getUseCase.findByIdUsuario(idUsuario)
                .map(dto -> ResponseEntity.ok(java.util.Map.of(
                    "success", true,
                    "data", dto,
                    "message", "Abogado externo encontrado exitosamente"
                )))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(java.util.Map.of(
                    "success", false,
                    "message", "Abogado externo no encontrado para el usuario"
                )));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar abogado externo")
    public ResponseEntity<AbogadoExternoDTO> update(@PathVariable String id,
                                                   @Valid @RequestBody UpdateAbogadoExternoDTO dto,
                                                   @RequestHeader("X-Usuario") String usuario) {
        try {
            AbogadoExternoDTO result = updateUseCase.execute(id, dto, usuario);
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Desactivar abogado externo")
    public ResponseEntity<Void> delete(@PathVariable String id,
                                      @RequestHeader("X-Usuario") String usuario) {
        try {
            deleteUseCase.execute(id, usuario);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}