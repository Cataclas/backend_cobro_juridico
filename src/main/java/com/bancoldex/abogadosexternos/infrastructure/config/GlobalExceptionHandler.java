package com.bancoldex.abogadosexternos.infrastructure.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Manejador global de excepciones.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        String errorId = UUID.randomUUID().toString();
        logger.error("Error de validación [{}]: {}", errorId, ex.getMessage());
        
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("error", "Datos de entrada inválidos");
        response.put("details", errors);
        response.put("errorId", errorId);

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> handleDataIntegrityViolation(DataIntegrityViolationException ex) {
        String errorId = UUID.randomUUID().toString();
        logger.error("Error de integridad de datos [{}]: {}", errorId, ex.getMessage());

        String userMessage = "Error al procesar la solicitud";
        
        // Identificar tipos específicos de errores
        String message = ex.getMessage().toLowerCase();
        if (message.contains("foreign key") || message.contains("fk_")) {
            userMessage = "Referencia inválida: uno o más identificadores no existen";
        } else if (message.contains("unique") || message.contains("uk_")) {
            userMessage = "Ya existe un registro con estos datos";
        } else if (message.contains("check") || message.contains("ck_") || message.contains("ora-02290")) {
            if (message.contains("castigado") || message.contains("activo")) {
                userMessage = "Valores permitidos: 'S' o 'N' (mayúsculas)";
            } else {
                userMessage = "Valor no permitido en uno de los campos";
            }
        } else if (message.contains("not null") || message.contains("nn_")) {
            userMessage = "Faltan campos obligatorios";
        }

        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("error", userMessage);
        response.put("errorId", errorId);

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, Object>> handleRuntimeException(RuntimeException ex) {
        String errorId = UUID.randomUUID().toString();
        logger.error("Error de negocio [{}]: {}", errorId, ex.getMessage());

        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("error", ex.getMessage());
        response.put("errorId", errorId);

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGenericException(Exception ex) {
        String errorId = UUID.randomUUID().toString();
        logger.error("Error interno del servidor [{}]: {}", errorId, ex.getMessage(), ex);

        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("error", "Error interno del servidor");
        response.put("errorId", errorId);

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}