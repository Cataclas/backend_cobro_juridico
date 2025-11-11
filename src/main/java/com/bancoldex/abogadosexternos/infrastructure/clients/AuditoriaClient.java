package com.bancoldex.abogadosexternos.infrastructure.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Cliente para el servicio de auditoría.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
// @FeignClient(name = "auditoria-service", url = "${external.auditoria-service.url}")
public interface AuditoriaClient {

    @PostMapping("/auditoria")
    void registrarAuditoria(@RequestBody AuditoriaRequest request);
}