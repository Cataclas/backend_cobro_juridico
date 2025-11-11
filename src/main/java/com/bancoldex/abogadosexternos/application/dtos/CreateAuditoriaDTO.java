package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateAuditoriaDTO {
    
    @NotBlank(message = "El endpoint es obligatorio")
    @Size(max = 255, message = "El endpoint no puede exceder 255 caracteres")
    private String endpoint;

    @NotBlank(message = "El método HTTP es obligatorio")
    @Size(max = 10, message = "El método HTTP no puede exceder 10 caracteres")
    private String metodoHttp;

    @NotBlank(message = "El ID de usuario es obligatorio")
    @Size(max = 36, message = "El ID de usuario no puede exceder 36 caracteres")
    private String idUsuario;

    @Size(max = 45, message = "La IP de usuario no puede exceder 45 caracteres")
    private String ipUsuario;

    @NotBlank(message = "El módulo es obligatorio")
    @Size(max = 100, message = "El módulo no puede exceder 100 caracteres")
    private String modulo;

    @NotBlank(message = "La acción es obligatoria")
    @Size(max = 100, message = "La acción no puede exceder 100 caracteres")
    private String accion;

    // Getters y Setters
    public String getEndpoint() { return endpoint; }
    public void setEndpoint(String endpoint) { this.endpoint = endpoint; }

    public String getMetodoHttp() { return metodoHttp; }
    public void setMetodoHttp(String metodoHttp) { this.metodoHttp = metodoHttp; }

    public String getIdUsuario() { return idUsuario; }
    public void setIdUsuario(String idUsuario) { this.idUsuario = idUsuario; }

    public String getIpUsuario() { return ipUsuario; }
    public void setIpUsuario(String ipUsuario) { this.ipUsuario = ipUsuario; }

    public String getModulo() { return modulo; }
    public void setModulo(String modulo) { this.modulo = modulo; }

    public String getAccion() { return accion; }
    public void setAccion(String accion) { this.accion = accion; }
}