package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UploadDocumentoDTO {

    @NotBlank(message = "El ID de etapa caso es obligatorio")
    @Size(max = 36, message = "El ID de etapa caso no puede exceder 36 caracteres")
    private String idEtapaCaso;

    @Size(max = 50, message = "El tipo de documento no puede exceder 50 caracteres")
    private String tipoDocumento;

    public UploadDocumentoDTO() {}

    public UploadDocumentoDTO(String idEtapaCaso, String tipoDocumento) {
        this.idEtapaCaso = idEtapaCaso;
        this.tipoDocumento = tipoDocumento;
    }

    public String getIdEtapaCaso() {
        return idEtapaCaso;
    }

    public void setIdEtapaCaso(String idEtapaCaso) {
        this.idEtapaCaso = idEtapaCaso;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }
}