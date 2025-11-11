package com.bancoldex.abogadosexternos.domain.exceptions;

/**
 * Excepción para cuando no se encuentra un AbogadoExterno.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public class AbogadoExternoNotFoundException extends RuntimeException {
    
    public AbogadoExternoNotFoundException(String message) {
        super(message);
    }
    
    public AbogadoExternoNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}