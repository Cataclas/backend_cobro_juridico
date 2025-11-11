package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.*;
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
 * Controlador REST para gestión de casos.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@RestController
@RequestMapping("/casos")
@Tag(name = "Casos", description = "Gestión de casos legales")
public class CasoController {

    @Autowired
    private CreateCasoUseCase createCasoUseCase;

    @Autowired
    private GetCasoUseCase getCasoUseCase;

    @Autowired
    private UpdateCasoUseCase updateCasoUseCase;

    @Autowired
    private DeleteCasoUseCase deleteCasoUseCase;

    @Autowired
    private CreateCasoCompletoUseCase createCasoCompletoUseCase;

    @Autowired
    private CreateEtapasCamposCasoUseCase createEtapasCamposCasoUseCase;

    @Autowired
    private ExportCasosUseCase exportCasosUseCase;

    @Autowired
    private GenerateExcelUseCase generateExcelUseCase;



    @Operation(summary = "Crear un nuevo caso")
    @PostMapping
    public ResponseEntity<Map<String, Object>> createCaso(@Valid @RequestBody CreateCasoDTO createCasoDTO,
                                                         @RequestHeader(value = "X-Usuario", required = false, defaultValue = "system") String usuario) {
        String idCaso = createCasoUseCase.execute(createCasoDTO, usuario);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Caso creado exitosamente", "id", idCaso));
    }

    @Operation(summary = "Crear etapas y campos automáticamente para un caso")
    @PostMapping("/{idCaso}/etapas-campos")
    public ResponseEntity<Map<String, Object>> createEtapasCampos(@PathVariable String idCaso,
                                                                 @RequestParam String idTipoProceso,
                                                                 @RequestHeader(value = "X-Usuario", required = false, defaultValue = "system") String usuario) {
        createEtapasCamposCasoUseCase.execute(idCaso, idTipoProceso, usuario);
        return ResponseEntity.ok(Map.of("success", true, "message", "Etapas y campos creados exitosamente"));
    }

    @Operation(summary = "Crear caso completo con contrapartes, avalistas y contratos")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
        description = "Datos del caso completo con entidades relacionadas",
        content = @io.swagger.v3.oas.annotations.media.Content(
            examples = @io.swagger.v3.oas.annotations.media.ExampleObject(
                name = "Ejemplo completo",
                summary = "Caso con todas las entidades",
                value = "{\n" +
                    "  \"idTipoProceso\": \"3256D5B4-5CAF-F20C-5F66-EF9BC27A91D9\",\n" +
                    "  \"grupo\": \"A FAVOR\",\n" +
                    "  \"jurisdiccion\": \"BOGOTA\",\n" +
                    "  \"idAccion\": \"759AC778-FE93-41B0-4E58-039002ADFA55\",\n" +
                    "  \"descripcionActivo\": \"Préstamo comercial incumplido\",\n" +
                    "  \"idAbogadoExterno\": \"9A20ADA6-27FC-678A-0AE5-16C56B6B8241\",\n" +
                    "  \"fechaRadicacionInterna\": \"2024-01-15\",\n" +
                    "  \"fechaEnvioAbogadoExterno\": \"2024-01-20\",\n" +
                    "  \"valPretensiones\": 90000,\n" +
                    "  \"valProvision\": 80000,\n" +
                    "  \"valContingencia\": 60000,\n" +
                    "  \"castigado\": \"S\",\n" +
                    "  \"calificacionRiesgo\": \"ALTO\",\n" +
                    "  \"indice\": 85.5,\n" +
                    "  \"idCiudad\": \"11001\",\n" +
                    "  \"observaciones\": \"Caso prioritario\",\n" +
                    "  \"estadoInventario\": \"ACTIVO\",\n" +
                    "  \"fechaEstadoProceso\": \"2025-11-10\",\n" +
                    "  \"fechaAdmisionConcursal\": \"2025-11-10\",\n" +
                    "  \"entidadEncargada\": \"Superintendencia\",\n" +
                    "  \"numeroExpediente\": \"EXP-2024-001\",\n" +
                    "  \"valorCertificacionCartera\": 89000,\n" +
                    "  \"juzgadoInicial\": \"Juzgado Civil del Circuito\",\n" +
                    "  \"juzgadoActual\": \"Juzgado Civil del Circuito\",\n" +
                    "  \"numeroProceso\": \"PROC-2024-001\",\n" +
                    "  \"estadoRama\": \"ACTIVO\",\n" +
                    "  \"numeroEkogui\": \"EK-2024-001\",\n" +
                    "  \"fechaMandamientoAdmision\": \"2024-03-01\",\n" +
                    "  \"fechaPresentacionDemanda\": \"2024-02-15\",\n" +
                    "  \"abogadoInterno\": \"Juan Pérez\",\n" +
                    "  \"borrador\": \"N\",\n" +
                    "  \"contrapartes\": [{\n" +
                    "    \"tipoIdentificacion\": \"NIT\",\n" +
                    "    \"numIdentificacion\": \"900123456-7\",\n" +
                    "    \"razonSocial\": \"EMPRESA XYZ S.A.S.\",\n" +
                    "    \"nombreCompleto\": \"EMPRESA XYZ S.A.S.\"\n" +
                    "  }],\n" +
                    "  \"avalistas\": [{\n" +
                    "    \"tipoIdentificacion\": \"CC\",\n" +
                    "    \"numIdentificacion\": \"12345678\",\n" +
                    "    \"nombreCompleto\": \"Juan Pérez García\"\n" +
                    "  }],\n" +
                    "  \"contratos\": [{\n" +
                    "    \"claseContrato\": \"PRESTAMO\",\n" +
                    "    \"numContrato\": \"CT-2024-001\"\n" +
                    "  }]\n" +
                    "}"
            )
        )
    )
    @PostMapping("/completo")
    public ResponseEntity<Map<String, Object>> createCasoCompleto(@RequestBody Map<String, Object> requestData,
                                                                @RequestHeader(value = "X-Usuario", required = false, defaultValue = "system") String usuario) {
        String idCaso = createCasoCompletoUseCase.execute(requestData, usuario);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Caso completo creado exitosamente", "id", idCaso));
    }



    @Operation(summary = "Obtener caso por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getCaso(@PathVariable String id) {
        return getCasoUseCase.findById(id)
                .map(caso -> ResponseEntity.ok(Map.of("success", true, "data", caso)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Caso no encontrado")));
    }

    @Operation(summary = "Listar todos los casos")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllCasos(
            Pageable pageable,
            @RequestParam(required = false) String idAbogadoExterno,
            @RequestParam(required = false) String borrador) {
        Page<CasoDTO> casos = getCasoUseCase.findAll(pageable, idAbogadoExterno, borrador);
        return ResponseEntity.ok(Map.of("success", true, "data", casos));
    }

    @Operation(summary = "Obtener casos por abogado")
    @GetMapping("/abogado/{idAbogado}")
    public ResponseEntity<Map<String, Object>> getCasosByAbogado(@PathVariable String idAbogado) {
        List<CasoDTO> casos = getCasoUseCase.findByAbogado(idAbogado);
        return ResponseEntity.ok(Map.of("success", true, "data", casos));
    }

    @Operation(summary = "Actualizar un caso")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateCaso(@PathVariable String id,
                                                         @Valid @RequestBody CasoDTO casoDTO) {
        updateCasoUseCase.execute(id, casoDTO, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Caso actualizado exitosamente"));
    }

    @Operation(summary = "Eliminar un caso")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteCaso(@PathVariable String id) {
        deleteCasoUseCase.execute(id, "system");
        return ResponseEntity.ok(Map.of("success", true, "message", "Caso eliminado exitosamente"));
    }

    @Operation(summary = "Exportar todos los casos con campos dinámicos")
    @PostMapping("/export")
    public ResponseEntity<Map<String, Object>> exportCasos(@RequestBody(required = false) ExportCasosFilterDTO filters) {
        List<ExportCasoDTO> casos = exportCasosUseCase.execute(filters);
        return ResponseEntity.ok(Map.of("success", true, "data", casos));
    }

    @Operation(summary = "Generar archivo Excel con todos los casos")
    @PostMapping("/export/excel")
    public ResponseEntity<byte[]> exportCasosExcel(@RequestBody(required = false) ExportCasosFilterDTO filters) {
        try {
            byte[] excelData = generateExcelUseCase.execute(filters);
            return ResponseEntity.ok()
                    .header("Content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
                    .header("Content-Disposition", "attachment; filename=casos_export.xlsx")
                    .body(excelData);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}