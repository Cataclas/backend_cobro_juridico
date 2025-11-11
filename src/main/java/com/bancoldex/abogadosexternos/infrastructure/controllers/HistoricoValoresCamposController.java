package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.HistoricoValoresCamposDTO;
import com.bancoldex.abogadosexternos.application.usecases.GetHistoricoValoresCamposUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/historico-valores-campos")
@Tag(name = "Histórico Valores Campos", description = "Consulta del histórico de cambios en valores de campos por etapa")
public class HistoricoValoresCamposController {

    @Autowired
    private GetHistoricoValoresCamposUseCase getHistoricoUseCase;

    @Operation(summary = "Obtener histórico por valor", 
               description = "Obtiene el histórico de cambios de un valor específico")
    @GetMapping("/valor/{idValor}")
    public ResponseEntity<Map<String, Object>> getByValor(@PathVariable String idValor) {
        List<HistoricoValoresCamposDTO> historico = getHistoricoUseCase.findByValor(idValor);
        return ResponseEntity.ok(Map.of("success", true, "data", historico));
    }

    @Operation(summary = "Obtener histórico paginado por valor", 
               description = "Obtiene el histórico de cambios paginado de un valor específico")
    @GetMapping("/valor/{idValor}/paginado")
    public ResponseEntity<Map<String, Object>> getByValorPaginado(
            @PathVariable String idValor, 
            Pageable pageable) {
        Page<HistoricoValoresCamposDTO> historico = getHistoricoUseCase.findByValor(idValor, pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", historico));
    }

    @Operation(summary = "Obtener histórico por caso", 
               description = "Obtiene todo el histórico de cambios de valores de campos para un caso específico")
    @GetMapping("/caso/{idCaso}")
    public ResponseEntity<Map<String, Object>> getByCaso(@PathVariable String idCaso) {
        List<HistoricoValoresCamposDTO> historico = getHistoricoUseCase.findByCaso(idCaso);
        return ResponseEntity.ok(Map.of("success", true, "data", historico, 
                                      "message", "Histórico de cambios obtenido exitosamente"));
    }

    @Operation(summary = "Obtener todo el histórico", 
               description = "Obtiene todos los registros del histórico de valores de campos")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll(Pageable pageable) {
        Page<HistoricoValoresCamposDTO> historico = getHistoricoUseCase.findAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", historico));
    }
}