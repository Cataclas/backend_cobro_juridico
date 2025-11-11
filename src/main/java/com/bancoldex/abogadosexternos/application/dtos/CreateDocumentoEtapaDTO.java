package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateDocumentoEtapaDTO {
    
    @NotBlank(message = "El ID de etapa caso es obligatorio")
    private String idEtapaCaso;

    @NotBlank(message = "El nombre del documento es obligatorio")
    @Size(max = 200, message = "El nombre del documento no puede exceder 200 caracteres")
    private String nombreDocumento;

    @Size(max = 50, message = "El tipo de documento no puede exceder 50 caracteres")
    private String tipoDocumento;

    @Size(max = 500, message = "La URL S3 no puede exceder 500 caracteres")
    private String urlS3;

    private Long tamanioArchivo;

    @Size(max = 64, message = "El hash del archivo no puede exceder 64 caracteres")
    private String hashArchivo;

    private Integer version = 1;

    // Getters y Setters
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
}