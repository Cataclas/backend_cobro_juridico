package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CreateCampoEtapaDTO {
    
    @NotBlank(message = "El ID del campo es obligatorio")
    private String idCampo;

    @NotBlank(message = "El ID de etapa tipo proceso es obligatorio")
    private String idEtapasTipoProceso;

    private String obligatorio = "N";

    @NotNull(message = "El orden es obligatorio")
    private Integer orden;

    @NotBlank(message = "El ID del rol responsable es obligatorio")
    private String idRolResponsable;

    @NotBlank(message = "El tamaño del input es obligatorio")
    @Size(max = 100, message = "El tamaño del input no puede exceder 100 caracteres")
    private String tamanioInput;

    // Getters y Setters
    public String getIdCampo() { return idCampo; }
    public void setIdCampo(String idCampo) { this.idCampo = idCampo; }

    public String getIdEtapasTipoProceso() { return idEtapasTipoProceso; }
    public void setIdEtapasTipoProceso(String idEtapasTipoProceso) { this.idEtapasTipoProceso = idEtapasTipoProceso; }

    public String getObligatorio() { return obligatorio; }
    public void setObligatorio(String obligatorio) { this.obligatorio = obligatorio; }

    public Integer getOrden() { return orden; }
    public void setOrden(Integer orden) { this.orden = orden; }

    public String getIdRolResponsable() { return idRolResponsable; }
    public void setIdRolResponsable(String idRolResponsable) { this.idRolResponsable = idRolResponsable; }

    public String getTamanioInput() { return tamanioInput; }
    public void setTamanioInput(String tamanioInput) { this.tamanioInput = tamanioInput; }
}