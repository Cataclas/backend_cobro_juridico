package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.Contraparte;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de dominio para Contraparte.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public interface ContraparteRepository {

    Contraparte save(Contraparte contraparte);
    
    Optional<Contraparte> findById(String id);
    
    List<Contraparte> findAll();
    
    Page<Contraparte> findAll(Pageable pageable);
    
    List<Contraparte> findByTipoIdentificacion(String tipoIdentificacion);
    
    Optional<Contraparte> findByNumIdentificacion(String numIdentificacion);
    
    Optional<Contraparte> findByTipoIdentificacionAndNumIdentificacion(String tipoIdentificacion, String numIdentificacion);
    
    boolean existsById(String id);
    
    void deleteById(String id);
}