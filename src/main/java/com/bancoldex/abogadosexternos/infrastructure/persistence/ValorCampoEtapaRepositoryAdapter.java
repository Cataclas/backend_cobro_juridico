package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.ValorCampoEtapa;
import com.bancoldex.abogadosexternos.domain.repositories.ValorCampoEtapaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ValorCampoEtapaRepositoryAdapter implements ValorCampoEtapaRepository {

    @Autowired
    private ValorCampoEtapaJpaRepository jpaRepository;

    @Override
    public ValorCampoEtapa save(ValorCampoEtapa valorCampoEtapa) {
        return jpaRepository.save(valorCampoEtapa);
    }

    @Override
    public Optional<ValorCampoEtapa> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<ValorCampoEtapa> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Page<ValorCampoEtapa> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable);
    }

    @Override
    public List<ValorCampoEtapa> findByActivo(String activo) {
        return jpaRepository.findByActivo(activo);
    }

    @Override
    public List<ValorCampoEtapa> findByIdCaso(String idCaso) {
        return jpaRepository.findByIdCaso(idCaso);
    }

    @Override
    public List<ValorCampoEtapa> findByIdCamposEtapa(String idCamposEtapa) {
        return jpaRepository.findByIdCamposEtapa(idCamposEtapa);
    }

    @Override
    public Optional<ValorCampoEtapa> findByIdCasoAndIdCamposEtapa(String idCaso, String idCamposEtapa) {
        return jpaRepository.findByIdCasoAndIdCamposEtapa(idCaso, idCamposEtapa);
    }

    @Override
    public List<ValorCampoEtapa> findByIdCasoAndIdCamposEtapaList(String idCaso, String idCamposEtapa) {
        return jpaRepository.findByIdCasoAndIdCamposEtapa(idCaso, idCamposEtapa)
                .map(List::of)
                .orElse(List.of());
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }
}