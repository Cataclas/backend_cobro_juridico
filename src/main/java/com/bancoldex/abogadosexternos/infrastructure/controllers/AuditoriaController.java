package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.AuditoriaDTO;
import com.bancoldex.abogadosexternos.application.dtos.CreateAuditoriaDTO;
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
@RequestMapping("/auditoria")
@Tag(name = "Auditoría", description = "Gestión de registros de auditoría")
public class AuditoriaController {

    @Autowired
    private CreateAuditoriaUseCase createAuditoriaUseCase;

    @Autowired
    private GetAuditoriaUseCase getAuditoriaUseCase;

    @Autowired
    private UpdateAuditoriaUseCase updateAuditoriaUseCase;

    @Autowired
    private DeleteAuditoriaUseCase deleteAuditoriaUseCase;

    @Operation(summary = "Crear un nuevo registro de auditoría")
    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@Valid @RequestBody CreateAuditoriaDTO dto) {
        String id = createAuditoriaUseCase.execute(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Registro de auditoría creado exitosamente", "id", id));
    }

    @Operation(summary = "Iniciar registro de auditoría", description = "Crea registro inicial de auditoría desde otros servicios")
    @PostMapping("/iniciar")
    public ResponseEntity<Map<String, Object>> iniciarAuditoria(@RequestBody Map<String, Object> auditData) {
        try {
            CreateAuditoriaDTO dto = new CreateAuditoriaDTO();
            dto.setEndpoint((String) auditData.get("endpoint"));
            dto.setMetodoHttp((String) auditData.get("metodoHttp"));
            dto.setIdUsuario((String) auditData.get("idUsuario"));
            dto.setIpUsuario((String) auditData.get("ipCliente"));
            dto.setAccion((String) auditData.get("accion"));
            dto.setModulo((String) auditData.get("modulo"));
            
            String id = createAuditoriaUseCase.execute(dto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of("success", true, "message", "Auditoría iniciada", "id", id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("success", false, "error", "Error al iniciar auditoría: " + e.getMessage()));
        }
    }

    @Operation(summary = "Finalizar auditoría con resultado", description = "Actualiza auditoría con tiempo, estado y error")
    @PutMapping("/finalizar/{id}")
    public ResponseEntity<Map<String, Object>> finalizarAuditoriaCompleta(@PathVariable String id, @RequestBody Map<String, Object> resultData) {
        try {
            Long tiempoEjecucion = ((Number) resultData.get("tiempoEjecucionMs")).longValue();
            Integer estadoRespuesta = ((Number) resultData.get("estadoRespuesta")).intValue();
            String mensajeError = (String) resultData.get("mensajeError");
            
            updateAuditoriaUseCase.finalizarAuditoria(id, tiempoEjecucion, estadoRespuesta, mensajeError);
            return ResponseEntity.ok(Map.of("success", true, "message", "Auditoría finalizada"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("success", false, "error", "Error al finalizar auditoría: " + e.getMessage()));
        }
    }

    @Operation(summary = "Obtener registro de auditoría por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable String id) {
        return getAuditoriaUseCase.findById(id)
                .map(data -> ResponseEntity.ok(Map.of("success", true, "data", data)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Registro de auditoría no encontrado")));
    }

    @Operation(summary = "Listar todos los registros de auditoría")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll(
            Pageable pageable,
            @RequestParam(required = false) String usuario,
            @RequestParam(required = false) String modulo,
            @RequestParam(required = false) String accion,
            @RequestParam(required = false) String fechaDesde,
            @RequestParam(required = false) String fechaHasta) {
        Page<AuditoriaDTO> data = getAuditoriaUseCase.findAllWithFilters(pageable, usuario, modulo, accion, fechaDesde, fechaHasta);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Obtener registros de auditoría por usuario")
    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<Map<String, Object>> getByUsuario(@PathVariable String idUsuario) {
        List<AuditoriaDTO> data = getAuditoriaUseCase.findByUsuario(idUsuario);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Obtener registros de auditoría por módulo")
    @GetMapping("/modulo/{modulo}")
    public ResponseEntity<Map<String, Object>> getByModulo(@PathVariable String modulo) {
        List<AuditoriaDTO> data = getAuditoriaUseCase.findByModulo(modulo);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Finalizar un registro de auditoría")
    @PutMapping("/{id}/finalizar")
    public ResponseEntity<Map<String, Object>> finalizar(@PathVariable String id,
                                                        @RequestParam Integer estadoRespuesta,
                                                        @RequestParam(required = false) String mensajeError) {
        updateAuditoriaUseCase.finalizarAuditoria(id, estadoRespuesta, mensajeError);
        return ResponseEntity.ok(Map.of("success", true, "message", "Registro de auditoría finalizado exitosamente"));
    }

    @Operation(summary = "Obtener estadísticas de auditoría")
    @GetMapping("/estadisticas")
    public ResponseEntity<Map<String, Object>> getEstadisticas(
            @RequestParam(required = false) String fechaDesde,
            @RequestParam(required = false) String fechaHasta) {
        Map<String, Object> estadisticas = getAuditoriaUseCase.getEstadisticas(fechaDesde, fechaHasta);
        return ResponseEntity.ok(Map.of("success", true, "data", estadisticas));
    }

    @Operation(summary = "Eliminar un registro de auditoría")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable String id) {
        deleteAuditoriaUseCase.execute(id);
        return ResponseEntity.ok(Map.of("success", true, "message", "Registro de auditoría eliminado exitosamente"));
    }
}