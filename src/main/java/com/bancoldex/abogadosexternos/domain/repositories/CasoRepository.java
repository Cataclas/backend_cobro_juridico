package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.Caso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de dominio para Caso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public interface CasoRepository {

    Caso save(Caso caso);
    
    Optional<Caso> findById(String id);
    
    List<Caso> findAll();
    
    Page<Caso> findAll(Pageable pageable);
    
    List<Caso> findByIdAbogadoExterno(String idAbogadoExterno);
    
    List<Caso> findByActivo(String activo);
    
    Page<Caso> findByActivo(String activo, Pageable pageable);
    
    Page<Caso> findWithFilters(Pageable pageable, String idAbogadoExterno, String borrador);
    
    boolean existsById(String id);
    
    void deleteById(String id);
}