package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.ContraparteCaso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio JPA para ContraparteCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Repository
public interface ContraparteCasoJpaRepository extends JpaRepository<ContraparteCaso, String> {
    
    @Query("SELECT cc FROM ContraparteCaso cc WHERE cc.activo = 'S'")
    Page<ContraparteCaso> findAllActive(Pageable pageable);
    
    @Query("SELECT cc FROM ContraparteCaso cc WHERE cc.idCaso = :idCaso AND cc.activo = 'S'")
    List<ContraparteCaso> findByCasoAndActive(@Param("idCaso") String idCaso);
    
    @Query("SELECT cc FROM ContraparteCaso cc WHERE cc.idContraparte = :idContraparte AND cc.activo = 'S'")
    List<ContraparteCaso> findByContraparteAndActive(@Param("idContraparte") String idContraparte);
}