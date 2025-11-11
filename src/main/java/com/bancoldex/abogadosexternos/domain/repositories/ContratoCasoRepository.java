package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.ContratoCaso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de dominio para ContratoCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public interface ContratoCasoRepository {

    ContratoCaso save(ContratoCaso contratoCaso);
    
    Optional<ContratoCaso> findById(String id);
    
    List<ContratoCaso> findAll();
    
    Page<ContratoCaso> findByActivoOrderByFecCreacionDesc(String activo, Pageable pageable);
    
    List<ContratoCaso> findByIdCaso(String idCaso);
    
    List<ContratoCaso> findByIdContrato(String idContrato);
    
    Optional<ContratoCaso> findByIdContratoAndIdCaso(String idContrato, String idCaso);
    
    boolean existsById(String id);
    
    void deleteById(String id);
}