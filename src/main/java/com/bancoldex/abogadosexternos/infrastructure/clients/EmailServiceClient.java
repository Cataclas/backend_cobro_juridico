package com.bancoldex.abogadosexternos.infrastructure.clients;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class EmailServiceClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public EmailServiceClient(@Value("${external.email-service.url:http://localhost:8083}") String baseUrl) {
        this.restTemplate = new RestTemplate();
        this.baseUrl = baseUrl;
    }

    public boolean enviarNotificacionCaso(String destinatario, String numeroCaso, String nombreAbogado) {
        try {
            Map<String, Object> variables = Map.of(
                "numeroCaso", numeroCaso,
                "nombreAbogado", nombreAbogado,
                "urlSistema", "https://cobro-juridico.bancoldex.com"
            );

            Map<String, Object> request = Map.of(
                "to", new String[]{destinatario},
                "subject", "Nuevo Caso Asignado - " + numeroCaso,
                "title", "Caso Asignado",
                "message", construirMensaje(variables),
                "template", "CASO_ASIGNADO",
                "requiereCifrado", false
            );

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(request, headers);
            
            Map resultado = restTemplate.postForObject(baseUrl + "/servicios", entity, Map.class);

            return resultado != null;
        } catch (Exception e) {
            System.err.println("Error enviando correo: " + e.getMessage());
            return false;
        }
    }

    private String construirMensaje(Map<String, Object> variables) {
        return String.format(
            "Estimado/a %s,\n\n" +
            "Se le ha asignado un nuevo caso para gestión:\n" +
            "Número de caso: %s\n\n" +
            "Por favor, ingrese al sistema para revisar los detalles:\n" +
            "%s\n\n" +
            "Saludos,\n" +
            "Sistema de Cobro Jurídico",
            variables.get("nombreAbogado"),
            variables.get("numeroCaso"),
            variables.get("urlSistema")
        );
    }
}