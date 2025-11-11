package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO para crear documento de etapa.
 */
public class CreateDocumentoEtapaRequest {
    
    @NotBlank(message = "El tipo de documento es obligatorio")
    private String tipoDocumento;
    
    private String descripcion;
    private Integer version = 1;

    // Getters y Setters
    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }
}