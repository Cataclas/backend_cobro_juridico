package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.CampoEtapa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface CampoEtapaRepository {
    CampoEtapa save(CampoEtapa campoEtapa);
    Optional<CampoEtapa> findById(String id);
    List<CampoEtapa> findAll();
    Page<CampoEtapa> findAll(Pageable pageable);
    List<CampoEtapa> findByActivo(String activo);
    List<CampoEtapa> findByIdEtapasTipoProceso(String idEtapasTipoProceso);
    List<CampoEtapa> findByIdEtapasTipoProcesoAndActivo(String idEtapasTipoProceso, String activo);
    List<CampoEtapa> findByIdCampo(String idCampo);
    void deleteById(String id);
}