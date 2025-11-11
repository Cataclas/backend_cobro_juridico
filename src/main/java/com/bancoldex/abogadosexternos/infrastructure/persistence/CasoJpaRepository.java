package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.Caso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio JPA para Caso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Repository
public interface CasoJpaRepository extends JpaRepository<Caso, String> {

    List<Caso> findByIdAbogadoExterno(String idAbogadoExterno);
    
    List<Caso> findByActivo(String activo);
    
    Page<Caso> findByActivo(String activo, Pageable pageable);
    
    @Query("SELECT c FROM Caso c WHERE c.activo = 'S' ORDER BY c.fechaCreacion DESC")
    List<Caso> findAllActive();
    
    @Query("SELECT c FROM Caso c WHERE c.activo = 'S' AND " +
           "(:idAbogado IS NULL OR c.idAbogadoExterno = :idAbogado) AND " +
           "(:borrador IS NULL OR c.borrador = :borrador)")
    Page<Caso> findWithFilters(Pageable pageable,
                              @Param("idAbogado") String idAbogado, 
                              @Param("borrador") String borrador);
    
    @Query("SELECT c FROM Caso c WHERE c.numCaso = :numCaso AND c.activo = 'S'")
    Caso findByNumCaso(@Param("numCaso") Long numCaso);
}