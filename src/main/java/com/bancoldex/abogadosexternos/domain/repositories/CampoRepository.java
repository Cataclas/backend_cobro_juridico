package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.Campo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface CampoRepository {
    Campo save(Campo campo);
    Optional<Campo> findById(String id);
    List<Campo> findAll();
    Page<Campo> findAll(Pageable pageable);
    List<Campo> findByActivo(String activo);
    List<Campo> findByTipoDato(String tipoDato);
    Optional<Campo> findByNombreCampo(String nombre);
    Optional<Campo> findByCampoJsonAndActivo(String campoJson, String activo);
    List<Campo> findByCampoJsonIsNotNullAndActivo(String activo);
    void deleteById(String id);
}