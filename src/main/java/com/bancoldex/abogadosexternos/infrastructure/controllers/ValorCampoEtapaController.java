package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.CreateValorCampoEtapaDTO;
import com.bancoldex.abogadosexternos.application.dtos.ValorCampoEtapaDTO;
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
@RequestMapping("/valores-campos-etapa")
@Tag(name = "Valores Campos Etapa", description = "Gestión de valores de campos por caso y etapa")
public class ValorCampoEtapaController {

    @Autowired
    private CreateValorCampoEtapaUseCase createValorCampoEtapaUseCase;

    @Autowired
    private GetValorCampoEtapaUseCase getValorCampoEtapaUseCase;

    @Autowired
    private UpdateValorCampoEtapaUseCase updateValorCampoEtapaUseCase;

    @Autowired
    private DeleteValorCampoEtapaUseCase deleteValorCampoEtapaUseCase;

    @Operation(summary = "Crear nuevo valor de campo")
    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@Valid @RequestBody CreateValorCampoEtapaDTO dto) {
        String id = createValorCampoEtapaUseCase.execute(dto, "system");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Valor de campo creado exitosamente", "id", id));
    }

    @Operation(summary = "Obtener valor de campo por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable String id) {
        return getValorCampoEtapaUseCase.findById(id)
                .map(data -> ResponseEntity.ok(Map.of("success", true, "data", data)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Valor de campo no encontrado")));
    }

    @Operation(summary = "Listar todos los valores de campos")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll(Pageable pageable) {
        Page<ValorCampoEtapaDTO> data = getValorCampoEtapaUseCase.findAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Obtener valores por caso")
    @GetMapping("/caso/{idCaso}")
    public ResponseEntity<Map<String, Object>> getByCaso(@PathVariable String idCaso) {
        List<ValorCampoEtapaDTO> data = getValorCampoEtapaUseCase.findByCaso(idCaso);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Actualizar valor de campo")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable String id,
                                                    @Valid @RequestBody ValorCampoEtapaDTO dto) {
        updateValorCampoEtapaUseCase.execute(id, dto, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Valor de campo actualizado exitosamente"));
    }

    @Operation(summary = "Eliminar valor de campo")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable String id) {
        deleteValorCampoEtapaUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Valor de campo eliminado exitosamente"));
    }
}