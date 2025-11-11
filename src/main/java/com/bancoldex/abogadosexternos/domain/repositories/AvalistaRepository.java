package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.Avalista;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de dominio para Avalista.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public interface AvalistaRepository {

    Avalista save(Avalista avalista);
    
    Optional<Avalista> findById(String id);
    
    List<Avalista> findAll();
    
    Page<Avalista> findAll(Pageable pageable);
    
    List<Avalista> findByTipoIdentificacion(String tipoIdentificacion);
    
    Optional<Avalista> findByNumIdentificacion(String numIdentificacion);
    
    Optional<Avalista> findByTipoIdentificacionAndNumIdentificacion(String tipoIdentificacion, String numIdentificacion);
    
    boolean existsById(String id);
    
    void deleteById(String id);
}