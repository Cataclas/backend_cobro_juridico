package com.bancoldex.abogadosexternos.infrastructure.clients;

/**
 * Request para validación de token.
 */
public class ValidacionRequest {
    private Long codigoOpcion;
    private String codigoApp;

    public ValidacionRequest() {}

    public ValidacionRequest(Long codigoOpcion, String codigoApp) {
        this.codigoOpcion = codigoOpcion;
        this.codigoApp = codigoApp;
    }

    public Long getCodigoOpcion() { return codigoOpcion; }
    public void setCodigoOpcion(Long codigoOpcion) { this.codigoOpcion = codigoOpcion; }
    public String getCodigoApp() { return codigoApp; }
    public void setCodigoApp(String codigoApp) { this.codigoApp = codigoApp; }
}