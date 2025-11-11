package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.ValorCampoEtapa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface ValorCampoEtapaRepository {
    ValorCampoEtapa save(ValorCampoEtapa valorCampoEtapa);
    Optional<ValorCampoEtapa> findById(String id);
    List<ValorCampoEtapa> findAll();
    Page<ValorCampoEtapa> findAll(Pageable pageable);
    List<ValorCampoEtapa> findByActivo(String activo);
    List<ValorCampoEtapa> findByIdCaso(String idCaso);
    List<ValorCampoEtapa> findByIdCamposEtapa(String idCamposEtapa);
    Optional<ValorCampoEtapa> findByIdCasoAndIdCamposEtapa(String idCaso, String idCamposEtapa);
    List<ValorCampoEtapa> findByIdCasoAndIdCamposEtapaList(String idCaso, String idCamposEtapa);
    void deleteById(String id);
}