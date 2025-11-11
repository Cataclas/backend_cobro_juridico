package com.bancoldex.abogadosexternos.infrastructure.controllers;

import com.bancoldex.abogadosexternos.application.dtos.CreateDocumentoEtapaDTO;
import com.bancoldex.abogadosexternos.application.dtos.DocumentoEtapaDTO;
import com.bancoldex.abogadosexternos.application.dtos.UploadDocumentoDTO;
import com.bancoldex.abogadosexternos.application.usecases.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/documentos-etapa")
@Tag(name = "Documentos Etapa", description = "Gestión de documentos por etapa de caso")
public class DocumentoEtapaController {

    @Autowired
    private GetDocumentoEtapaUseCase getDocumentoEtapaUseCase;

    @Autowired
    private UpdateDocumentoEtapaUseCase updateDocumentoEtapaUseCase;

    @Autowired
    private DeleteDocumentoEtapaUseCase deleteDocumentoEtapaUseCase;

    @Autowired
    private DocumentoEtapaUseCase documentoEtapaUseCase;

    @Operation(summary = "Obtener documento de etapa por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable String id) {
        return getDocumentoEtapaUseCase.findById(id)
                .map(data -> ResponseEntity.ok(Map.of("success", true, "data", data)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "error", "Documento de etapa no encontrado")));
    }

    @Operation(summary = "Listar todos los documentos de etapa")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll(Pageable pageable) {
        Page<DocumentoEtapaDTO> data = getDocumentoEtapaUseCase.findAll(pageable);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Obtener documentos por etapa de caso")
    @GetMapping("/etapa-caso/{idEtapaCaso}")
    public ResponseEntity<Map<String, Object>> getByEtapaCaso(@PathVariable String idEtapaCaso) {
        List<DocumentoEtapaDTO> data = getDocumentoEtapaUseCase.findByEtapaCaso(idEtapaCaso);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Obtener documentos por tipo")
    @GetMapping("/tipo/{tipoDocumento}")
    public ResponseEntity<Map<String, Object>> getByTipo(@PathVariable String tipoDocumento) {
        List<DocumentoEtapaDTO> data = getDocumentoEtapaUseCase.findByTipo(tipoDocumento);
        return ResponseEntity.ok(Map.of("success", true, "data", data));
    }

    @Operation(summary = "Actualizar documento de etapa")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable String id,
                                                    @Valid @RequestBody DocumentoEtapaDTO dto,
                                                    @RequestHeader("X-Usuario") String usuario) {
        updateDocumentoEtapaUseCase.execute(id, dto, usuario);
        return ResponseEntity.ok(Map.of("success", true, "message", "Documento de etapa actualizado exitosamente"));
    }

    @Operation(summary = "Eliminar documento de etapa")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable String id,
                                                     @RequestHeader("X-Usuario") String usuario) {
        deleteDocumentoEtapaUseCase.execute(id, usuario);
        return ResponseEntity.ok(Map.of("success", true, "message", "Documento de etapa eliminado exitosamente"));
    }

    @Operation(summary = "Subir archivo de documento")
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Map<String, Object>> uploadFile(
            @RequestParam("archivo") MultipartFile archivo,
            @RequestParam("idEtapaCaso") String idEtapaCaso,
            @RequestParam(value = "descripcion", required = false) String descripcion,
            @RequestHeader(value = "X-Usuario", required = true) String usuario) {
        try {
            DocumentoEtapaDTO documento = documentoEtapaUseCase.subirDocumento(idEtapaCaso, archivo, descripcion, usuario);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of("success", true, "message", "Archivo subido exitosamente", "data", documento));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("success", false, "error", e.getMessage()));
        }
    }

    @Operation(summary = "Descargar archivo de documento")
    @GetMapping("/download/{id}")
    public ResponseEntity<org.springframework.core.io.Resource> downloadFile(@PathVariable String id) {
        try {
            org.springframework.core.io.Resource resource = documentoEtapaUseCase.descargarDocumento(id);
            DocumentoEtapaDTO documento = documentoEtapaUseCase.getDocumentoById(id);
            
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + documento.getNombreDocumento() + "\"")
                    .body(resource);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}