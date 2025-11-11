package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.AvalistaCaso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de dominio para AvalistaCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public interface AvalistaCasoRepository {

    AvalistaCaso save(AvalistaCaso avalistaCaso);
    
    Optional<AvalistaCaso> findById(String id);
    
    List<AvalistaCaso> findAll();
    
    Page<AvalistaCaso> findByActivoOrderByFecCreacionDesc(String activo, Pageable pageable);
    
    List<AvalistaCaso> findByIdCaso(String idCaso);
    
    List<AvalistaCaso> findByIdAvalista(String idAvalista);
    
    Optional<AvalistaCaso> findByIdAvalistaAndIdCaso(String idAvalista, String idCaso);
    
    boolean existsById(String id);
    
    void deleteById(String id);
}