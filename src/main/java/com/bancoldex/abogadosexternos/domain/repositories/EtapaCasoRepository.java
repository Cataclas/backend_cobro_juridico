package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.EtapaCaso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface EtapaCasoRepository {
    EtapaCaso save(EtapaCaso etapaCaso);
    Optional<EtapaCaso> findById(String id);
    List<EtapaCaso> findAll();
    Page<EtapaCaso> findAll(Pageable pageable);
    List<EtapaCaso> findByActivo(String activo);
    List<EtapaCaso> findByIdCaso(String idCaso);
    List<EtapaCaso> findByEstado(String estado);
    void deleteById(String id);
}