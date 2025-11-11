package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.Avalista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio JPA para Avalista.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Repository
public interface AvalistaJpaRepository extends JpaRepository<Avalista, String> {

    List<Avalista> findByTipoIdentificacion(String tipoIdentificacion);
    
    Optional<Avalista> findByNumIdentificacion(String numIdentificacion);
    
    Optional<Avalista> findByTipoIdentificacionAndNumIdentificacion(String tipoIdentificacion, String numIdentificacion);
    
    @Query("SELECT a FROM Avalista a WHERE a.activo = 'S' ORDER BY a.fechaCreacion DESC")
    List<Avalista> findAllActive();
}