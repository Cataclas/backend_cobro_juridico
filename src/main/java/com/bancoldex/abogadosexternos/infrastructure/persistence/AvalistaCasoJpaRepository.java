package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.AvalistaCaso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio JPA para AvalistaCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Repository
public interface AvalistaCasoJpaRepository extends JpaRepository<AvalistaCaso, String> {

    Page<AvalistaCaso> findByActivoOrderByFecCreacionDesc(String activo, Pageable pageable);
    
    List<AvalistaCaso> findByIdCaso(String idCaso);
    
    List<AvalistaCaso> findByIdAvalista(String idAvalista);
    
    Optional<AvalistaCaso> findByIdAvalistaAndIdCaso(String idAvalista, String idCaso);
}