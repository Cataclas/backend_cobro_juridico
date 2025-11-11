package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.Accion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface AccionRepository {
    Accion save(Accion accion);
    Optional<Accion> findById(String id);
    List<Accion> findAll();
    Page<Accion> findAll(Pageable pageable);
    List<Accion> findByActivo(String activo);
    List<Accion> findByNombreContaining(String nombre);
    void deleteById(String id);
}