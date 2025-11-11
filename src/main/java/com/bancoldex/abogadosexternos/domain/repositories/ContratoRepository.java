package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.Contrato;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de dominio para Contrato.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public interface ContratoRepository {

    Contrato save(Contrato contrato);
    
    Optional<Contrato> findById(String id);
    
    List<Contrato> findAll();
    
    Page<Contrato> findByActivoOrderByFechaCreacionDesc(String activo, Pageable pageable);
    
    Optional<Contrato> findByNumContrato(String numContrato);
    
    List<Contrato> findByNumContratoContainingIgnoreCaseAndActivo(String numContrato, String activo);
    
    boolean existsById(String id);
    
    void deleteById(String id);
}