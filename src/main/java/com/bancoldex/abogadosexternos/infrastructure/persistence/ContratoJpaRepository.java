package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.Contrato;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio JPA para Contrato.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Repository
public interface ContratoJpaRepository extends JpaRepository<Contrato, String> {

    Optional<Contrato> findByNumContrato(String numContrato);
    
    Page<Contrato> findByActivoOrderByFechaCreacionDesc(String activo, Pageable pageable);
    
    List<Contrato> findByNumContratoContainingIgnoreCaseAndActivo(String numContrato, String activo);
}