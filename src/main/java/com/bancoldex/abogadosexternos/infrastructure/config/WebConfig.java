package com.bancoldex.abogadosexternos.infrastructure.config;

import com.bancoldex.abogadosexternos.infrastructure.security.TokenValidationInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuración web de la aplicación.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private TokenValidationInterceptor tokenValidationInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(tokenValidationInterceptor)
                .addPathPatterns(
                    "/casos/**", "/contrapartes/**", "/avalistas/**", "/contratos/**",
                    "/tipos-proceso/**", "/etapas/**", "/campos/**", "/etapas-tipo-proceso/**",
                    "/parametros/**", "/campos-etapa/**", "/etapas-casos/**", "/valores-campos-etapa/**",
                    "/notificaciones-param/**", "/notificaciones-caso/**", "/documentos-etapa/**",
                    "/empresas-asesoras/**", "/juzgados/**", "/acciones/**", "/historico-valores-campos/**"
                )
                .excludePathPatterns(
                    "/swagger-ui/**",
                    "/api-docs/**",
                    "/actuator/**"
                );
    }
}