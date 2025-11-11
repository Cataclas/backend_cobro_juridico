package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.TipoProceso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface TipoProcesoRepository {
    TipoProceso save(TipoProceso tipoProceso);
    Optional<TipoProceso> findById(String id);
    List<TipoProceso> findAll();
    Page<TipoProceso> findAll(Pageable pageable);
    List<TipoProceso> findByActivo(String activo);
    Optional<TipoProceso> findByNombreTipoProceso(String nombre);
    void deleteById(String id);
}