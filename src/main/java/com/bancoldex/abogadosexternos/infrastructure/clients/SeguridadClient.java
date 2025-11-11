package com.bancoldex.abogadosexternos.infrastructure.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

/**
 * Cliente para el servicio de seguridad.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@FeignClient(name = "seguridad-service", url = "${external.seguridad-service.url}")
public interface SeguridadClient {

    @PostMapping("/validacion/aplicacion")
    ValidacionResponse validarToken(@RequestBody ValidacionRequest request,
                                   @RequestHeader("Authorization") String token);
}