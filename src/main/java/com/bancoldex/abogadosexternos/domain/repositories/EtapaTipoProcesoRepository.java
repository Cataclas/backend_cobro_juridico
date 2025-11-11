package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.EtapaTipoProceso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface EtapaTipoProcesoRepository {
    EtapaTipoProceso save(EtapaTipoProceso etapaTipoProceso);
    Optional<EtapaTipoProceso> findById(String id);
    List<EtapaTipoProceso> findAll();
    Page<EtapaTipoProceso> findAll(Pageable pageable);
    List<EtapaTipoProceso> findByActivo(String activo);
    List<EtapaTipoProceso> findByIdTipoProceso(String idTipoProceso);
    List<EtapaTipoProceso> findByIdTipoProcesoAndActivo(String idTipoProceso, String activo);
    List<EtapaTipoProceso> findByIdEtapa(String idEtapa);
    void deleteById(String id);
}