package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.AbogadoExterno;
import com.bancoldex.abogadosexternos.domain.entities.AbogadoExternoConUsuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de dominio para AbogadoExterno.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public interface AbogadoExternoRepository {
    
    AbogadoExterno save(AbogadoExterno abogadoExterno);
    
    Optional<AbogadoExterno> findById(String id);
    
    List<AbogadoExterno> findAll();
    
    Page<AbogadoExterno> findAll(Pageable pageable);
    
    List<AbogadoExterno> findByActivo(String activo);
    
    Optional<AbogadoExterno> findByNumIdentificacion(String numIdentificacion);
    
    Optional<AbogadoExterno> findByNumTarjetaProfesional(String numTarjetaProfesional);
    
    Optional<AbogadoExterno> findByIdUsuario(String idUsuario);
    
    boolean existsByNumIdentificacion(String numIdentificacion);
    
    boolean existsByNumTarjetaProfesional(String numTarjetaProfesional);
    
    long count();
    
    void deleteById(String id);
    
    // Método para obtener abogado con datos de usuario via JOIN
    Optional<AbogadoExternoConUsuario> findByIdWithUsuario(String id);
}