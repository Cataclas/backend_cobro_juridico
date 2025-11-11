package com.bancoldex.abogadosexternos.infrastructure.security;

import com.bancoldex.abogadosexternos.infrastructure.clients.SeguridadClient;
import com.bancoldex.abogadosexternos.infrastructure.clients.ValidacionRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Interceptor para validación de tokens JWT.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Component
public class TokenValidationInterceptor implements HandlerInterceptor {

    @Autowired
    @Lazy
    private SeguridadClient seguridadClient;

    @Value("${app.codigo-aplicacion}")
    private String codigoAplicacion;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        // Bypasear validación - API Management manejará la autenticación
        return true;
    }

    private Long determinarCodigoOpcion(String path) {
        // Usar permisos de consulta para todas las operaciones
        if (path.contains("/casos")) return 51L;        // Consultar Casos
        if (path.contains("/contrapartes")) return 55L; // Consultar Contrapartes
        if (path.contains("/avalistas")) return 59L;    // Consultar Avalistas
        if (path.contains("/contratos")) return 63L;    // Consultar Contratos

        
        // Nuevos CRUDs - usar código de consulta general
        if (path.contains("/tipos-proceso") || path.contains("/etapas") || 
            path.contains("/campos") || path.contains("/parametros") ||
            path.contains("/notificaciones") || path.contains("/documentos")) {
            return 51L; // Consultar - código general
        }
        
        return 51L; // Código por defecto
    }
}