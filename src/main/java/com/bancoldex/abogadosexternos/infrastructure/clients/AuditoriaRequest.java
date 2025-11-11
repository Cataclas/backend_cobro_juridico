package com.bancoldex.abogadosexternos.infrastructure.clients;

/**
 * Request para registro de auditoría.
 */
public class AuditoriaRequest {
    private String codigoApi;
    private String codigoOpcion;
    private String idUsuario;
    private String direccionIP;
    private String peticion;
    private String respuesta;
    private String headers;

    public AuditoriaRequest() {}

    public AuditoriaRequest(String codigoApi, String codigoOpcion, String idUsuario, 
                           String direccionIP, String peticion, String respuesta, String headers) {
        this.codigoApi = codigoApi;
        this.codigoOpcion = codigoOpcion;
        this.idUsuario = idUsuario;
        this.direccionIP = direccionIP;
        this.peticion = peticion;
        this.respuesta = respuesta;
        this.headers = headers;
    }

    // Getters y Setters
    public String getCodigoApi() { return codigoApi; }
    public void setCodigoApi(String codigoApi) { this.codigoApi = codigoApi; }
    public String getCodigoOpcion() { return codigoOpcion; }
    public void setCodigoOpcion(String codigoOpcion) { this.codigoOpcion = codigoOpcion; }
    public String getIdUsuario() { return idUsuario; }
    public void setIdUsuario(String idUsuario) { this.idUsuario = idUsuario; }
    public String getDireccionIP() { return direccionIP; }
    public void setDireccionIP(String direccionIP) { this.direccionIP = direccionIP; }
    public String getPeticion() { return peticion; }
    public void setPeticion(String peticion) { this.peticion = peticion; }
    public String getRespuesta() { return respuesta; }
    public void setRespuesta(String respuesta) { this.respuesta = respuesta; }
    public String getHeaders() { return headers; }
    public void setHeaders(String headers) { this.headers = headers; }
}