package com.bancoldex.abogadosexternos.domain.exceptions;

/**
 * Excepción cuando no se encuentra un caso.
 */
public class CasoNotFoundException extends RuntimeException {
    public CasoNotFoundException(String id) {
        super("Caso con ID " + id + " no encontrado");
    }
}