package com.bancoldex.abogadosexternos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Aplicación principal del servicio de abogados externos.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@SpringBootApplication(scanBasePackages = "com.bancoldex.abogadosexternos")
@EnableFeignClients
@EnableTransactionManagement
@EnableScheduling
public class AbogadosExternosApplication {

    public static void main(String[] args) {
        SpringApplication.run(AbogadosExternosApplication.class, args);
    }
}