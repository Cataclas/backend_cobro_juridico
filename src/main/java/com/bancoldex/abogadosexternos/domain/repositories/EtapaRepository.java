package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.Etapa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface EtapaRepository {
    Etapa save(Etapa etapa);
    Optional<Etapa> findById(String id);
    List<Etapa> findAll();
    Page<Etapa> findAll(Pageable pageable);
    List<Etapa> findByActivo(String activo);
    Optional<Etapa> findByNombreEtapa(String nombre);
    void deleteById(String id);
}