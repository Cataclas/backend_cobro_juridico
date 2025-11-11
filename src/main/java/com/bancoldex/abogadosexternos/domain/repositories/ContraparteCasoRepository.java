package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.ContraparteCaso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de dominio para ContraparteCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public interface ContraparteCasoRepository {
    
    String save(ContraparteCaso contraparteCaso);
    Optional<ContraparteCaso> findById(String id);
    Page<ContraparteCaso> findAll(Pageable pageable);
    List<ContraparteCaso> findByCaso(String idCaso);
    List<ContraparteCaso> findByContraparte(String idContraparte);
    void update(ContraparteCaso contraparteCaso);
    void delete(String id, String usuario);
}