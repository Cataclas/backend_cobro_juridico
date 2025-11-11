package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.CreateNotificacionParamDTO;
import com.bancoldex.abogadosexternos.application.dtos.NotificacionParamDTO;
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
@RequestMapping("/notificaciones-param")
@Tag(name = "Notificaciones Parámetros", description = "Gestión de parámetros de notificaciones por etapa")
public class NotificacionParamController {

    @Autowired
    private CreateNotificacionParamUseCase createNotificacionParamUseCase;

    @Autowired
    private GetNotificacionParamUseCase getNotificacionParamUseCase;

    @Autowired
    private UpdateNotificacionParamUseCase updateNotificacionParamUseCase;

    @Autowired
    private DeleteNotificacionParamUseCase deleteNotificacionParamUseCase;

    @Operation(summary = "Crear nuevo parámetro de notificación")
    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@Valid @RequestBody CreateNotificacionParamDTO dto) {
        String id = createNotificacionParamUseCase.execute(dto, "system");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Parámetro de notificación creado exitosamente", "id", id));
    }

    @Operation(summary = "Obtener parámetro de notificación por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable String id) {
        return getNotificacionParamUseCase.findById(id)
                .map(data -> ResponseEntity.ok(Map.of("success", true, "data", data)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Parámetro de notificación no encontrado")));
    }

    @Operation(summary = "Listar todos los parámetros de notificación")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll(Pageable pageable) {
        Page<NotificacionParamDTO> data = getNotificacionParamUseCase.findAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Obtener parámetros por etapa-tipo-proceso")
    @GetMapping("/etapa-tipo-proceso/{idEtapasTipoProceso}")
    public ResponseEntity<Map<String, Object>> getByEtapaTipoProceso(@PathVariable String idEtapasTipoProceso) {
        List<NotificacionParamDTO> data = getNotificacionParamUseCase.findByEtapaTipoProceso(idEtapasTipoProceso);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Actualizar parámetro de notificación")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable String id,
                                                    @Valid @RequestBody NotificacionParamDTO dto) {
        updateNotificacionParamUseCase.execute(id, dto, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Parámetro de notificación actualizado exitosamente"));
    }

    @Operation(summary = "Eliminar parámetro de notificación")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable String id) {
        deleteNotificacionParamUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Parámetro de notificación eliminado exitosamente"));
    }
}