package com.bancoldex.abogadosexternos.infrastructure.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class LocationService {
    
    private final RestTemplate restTemplate;
    
    public LocationService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    
    @Value("${api.parameter.base-url}")
    private String parameterApiUrl;
    
    public String getCiudadNombre(String idCiudad) {
        try {
            String url = parameterApiUrl + "/parametros/ciudades/ciudad/" + idCiudad;
            LocationInfoResponse response = restTemplate.getForObject(url, LocationInfoResponse.class);
            if (response != null && response.isExitoso() && response.getData() != null && !response.getData().isEmpty()) {
                return response.getData().get(0).getNombreCiudad();
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }
    
    private static class LocationInfoResponse {
        private boolean exitoso;
        private java.util.List<CiudadData> data;
        
        public boolean isExitoso() { return exitoso; }
        public void setExitoso(boolean exitoso) { this.exitoso = exitoso; }
        public java.util.List<CiudadData> getData() { return data; }
        public void setData(java.util.List<CiudadData> data) { this.data = data; }
    }
    
    private static class CiudadData {
        private String nombreCiudad;
        
        public String getNombreCiudad() { return nombreCiudad; }
        public void setNombreCiudad(String nombreCiudad) { this.nombreCiudad = nombreCiudad; }
    }
}