package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.EtapaTipoProceso;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaTipoProcesoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class EtapaTipoProcesoRepositoryAdapter implements EtapaTipoProcesoRepository {

    @Autowired
    private EtapaTipoProcesoJpaRepository jpaRepository;

    @Override
    public EtapaTipoProceso save(EtapaTipoProceso etapaTipoProceso) {
        return jpaRepository.save(etapaTipoProceso);
    }

    @Override
    public Optional<EtapaTipoProceso> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<EtapaTipoProceso> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Page<EtapaTipoProceso> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable);
    }

    @Override
    public List<EtapaTipoProceso> findByActivo(String activo) {
        return jpaRepository.findByActivo(activo);
    }

    @Override
    public List<EtapaTipoProceso> findByIdTipoProceso(String idTipoProceso) {
        return jpaRepository.findByIdTipoProcesoOrderByOrden(idTipoProceso);
    }

    @Override
    public List<EtapaTipoProceso> findByIdTipoProcesoAndActivo(String idTipoProceso, String activo) {
        return jpaRepository.findByIdTipoProcesoAndActivoOrderByOrden(idTipoProceso, activo);
    }

    @Override
    public List<EtapaTipoProceso> findByIdEtapa(String idEtapa) {
        return jpaRepository.findByIdEtapa(idEtapa);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }
}