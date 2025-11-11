package com.bancoldex.abogadosexternos.application.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;

@Schema(description = "DTO para documentos de etapa")
public class DocumentoEtapaDTO {
    
    @Schema(description = "ID del documento")
    private String idDocumentoEtapa;
    
    @Schema(description = "ID de la etapa del caso")
    private String idEtapaCaso;
    
    @Schema(description = "Nombre del documento")
    private String nombreDocumento;
    
    @Schema(description = "Tipo de documento")
    private String tipoDocumento;
    
    @Schema(description = "URL en S3")
    private String urlS3;
    
    @Schema(description = "Tamaño del archivo en bytes")
    private Long tamanioArchivo;
    
    @Schema(description = "Hash del archivo")
    private String hashArchivo;
    
    @Schema(description = "Versión del documento")
    private Integer version;
    
    @Schema(description = "Fecha de creación")
    private LocalDate fechaCreacion;
    
    @Schema(description = "Usuario que creó el documento")
    private String usuarioCreacion;
    
    @Schema(description = "Fecha de modificación")
    private LocalDate fechaModificacion;
    
    @Schema(description = "Usuario que modificó el documento")
    private String usuarioModificacion;
    
    @Schema(description = "Estado activo/inactivo")
    private String activo;

    // Getters y Setters
    public String getIdDocumentoEtapa() { return idDocumentoEtapa; }
    public void setIdDocumentoEtapa(String idDocumentoEtapa) { this.idDocumentoEtapa = idDocumentoEtapa; }

    public String getIdEtapaCaso() { return idEtapaCaso; }
    public void setIdEtapaCaso(String idEtapaCaso) { this.idEtapaCaso = idEtapaCaso; }

    public String getNombreDocumento() { return nombreDocumento; }
    public void setNombreDocumento(String nombreDocumento) { this.nombreDocumento = nombreDocumento; }

    public String getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(String tipoDocumento) { this.tipoDocumento = tipoDocumento; }

    public String getUrlS3() { return urlS3; }
    public void setUrlS3(String urlS3) { this.urlS3 = urlS3; }

    public Long getTamanioArchivo() { return tamanioArchivo; }
    public void setTamanioArchivo(Long tamanioArchivo) { this.tamanioArchivo = tamanioArchivo; }

    public String getHashArchivo() { return hashArchivo; }
    public void setHashArchivo(String hashArchivo) { this.hashArchivo = hashArchivo; }

    public Integer getVersion() { return version; }
    public void setVersion(Integer version) { this.version = version; }

    public LocalDate getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDate fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public String getUsuarioCreacion() { return usuarioCreacion; }
    public void setUsuarioCreacion(String usuarioCreacion) { this.usuarioCreacion = usuarioCreacion; }

    public LocalDate getFechaModificacion() { return fechaModificacion; }
    public void setFechaModificacion(LocalDate fechaModificacion) { this.fechaModificacion = fechaModificacion; }

    public String getUsuarioModificacion() { return usuarioModificacion; }
    public void setUsuarioModificacion(String usuarioModificacion) { this.usuarioModificacion = usuarioModificacion; }

    public String getActivo() { return activo; }
    public void setActivo(String activo) { this.activo = activo; }
}