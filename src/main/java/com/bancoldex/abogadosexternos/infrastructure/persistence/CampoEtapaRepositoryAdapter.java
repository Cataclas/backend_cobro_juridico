package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.CampoEtapa;
import com.bancoldex.abogadosexternos.domain.repositories.CampoEtapaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class CampoEtapaRepositoryAdapter implements CampoEtapaRepository {

    @Autowired
    private CampoEtapaJpaRepository jpaRepository;

    @Override
    public CampoEtapa save(CampoEtapa campoEtapa) {
        return jpaRepository.save(campoEtapa);
    }

    @Override
    public Optional<CampoEtapa> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<CampoEtapa> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Page<CampoEtapa> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable);
    }

    @Override
    public List<CampoEtapa> findByActivo(String activo) {
        return jpaRepository.findByActivo(activo);
    }

    @Override
    public List<CampoEtapa> findByIdEtapasTipoProceso(String idEtapasTipoProceso) {
        return jpaRepository.findByIdEtapasTipoProcesoOrderByOrden(idEtapasTipoProceso);
    }

    @Override
    public List<CampoEtapa> findByIdEtapasTipoProcesoAndActivo(String idEtapasTipoProceso, String activo) {
        return jpaRepository.findByIdEtapasTipoProcesoAndActivoOrderByOrden(idEtapasTipoProceso, activo);
    }

    @Override
    public List<CampoEtapa> findByIdCampo(String idCampo) {
        return jpaRepository.findByIdCampo(idCampo);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }
}