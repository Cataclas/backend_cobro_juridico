package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.Contraparte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio JPA para Contraparte.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Repository
public interface ContraparteJpaRepository extends JpaRepository<Contraparte, String> {

    List<Contraparte> findByTipoIdentificacion(String tipoIdentificacion);
    
    Optional<Contraparte> findByNumIdentificacion(String numIdentificacion);
    
    Optional<Contraparte> findByTipoIdentificacionAndNumIdentificacion(String tipoIdentificacion, String numIdentificacion);
    
    @Query("SELECT c FROM Contraparte c WHERE c.activo = 'S' ORDER BY c.fechaCreacion DESC")
    List<Contraparte> findAllActive();
}