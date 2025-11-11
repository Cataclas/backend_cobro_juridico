package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.ContratoCaso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio JPA para ContratoCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Repository
public interface ContratoCasoJpaRepository extends JpaRepository<ContratoCaso, String> {

    Page<ContratoCaso> findByActivoOrderByFecCreacionDesc(String activo, Pageable pageable);
    
    List<ContratoCaso> findByIdCaso(String idCaso);
    
    List<ContratoCaso> findByIdContrato(String idContrato);
    
    Optional<ContratoCaso> findByIdContratoAndIdCaso(String idContrato, String idCaso);
}