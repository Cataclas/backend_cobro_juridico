package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.ContratoCaso;
import com.bancoldex.abogadosexternos.domain.repositories.ContratoCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador del repositorio de ContratoCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Component
public class ContratoCasoRepositoryAdapter implements ContratoCasoRepository {

    @Autowired
    private ContratoCasoJpaRepository contratoCasoJpaRepository;

    @Override
    public ContratoCaso save(ContratoCaso contratoCaso) {
        return contratoCasoJpaRepository.save(contratoCaso);
    }

    @Override
    public Optional<ContratoCaso> findById(String id) {
        return contratoCasoJpaRepository.findById(id);
    }

    @Override
    public List<ContratoCaso> findAll() {
        return contratoCasoJpaRepository.findAll();
    }

    @Override
    public Page<ContratoCaso> findByActivoOrderByFecCreacionDesc(String activo, Pageable pageable) {
        return contratoCasoJpaRepository.findByActivoOrderByFecCreacionDesc(activo, pageable);
    }

    @Override
    public List<ContratoCaso> findByIdCaso(String idCaso) {
        return contratoCasoJpaRepository.findByIdCaso(idCaso);
    }

    @Override
    public List<ContratoCaso> findByIdContrato(String idContrato) {
        return contratoCasoJpaRepository.findByIdContrato(idContrato);
    }

    @Override
    public Optional<ContratoCaso> findByIdContratoAndIdCaso(String idContrato, String idCaso) {
        return contratoCasoJpaRepository.findByIdContratoAndIdCaso(idContrato, idCaso);
    }

    @Override
    public boolean existsById(String id) {
        return contratoCasoJpaRepository.existsById(id);
    }

    @Override
    public void deleteById(String id) {
        contratoCasoJpaRepository.deleteById(id);
    }
}