package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.ContraparteCaso;
import com.bancoldex.abogadosexternos.domain.repositories.ContraparteCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Adaptador del repositorio para ContraparteCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Component
public class ContraparteCasoRepositoryAdapter implements ContraparteCasoRepository {

    @Autowired
    private ContraparteCasoJpaRepository jpaRepository;

    @Override
    public String save(ContraparteCaso contraparteCaso) {
        if (contraparteCaso.getIdContraparteCaso() == null) {
            contraparteCaso.setIdContraparteCaso(UUID.randomUUID().toString());
        }
        jpaRepository.save(contraparteCaso);
        return contraparteCaso.getIdContraparteCaso();
    }

    @Override
    public Optional<ContraparteCaso> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Page<ContraparteCaso> findAll(Pageable pageable) {
        return jpaRepository.findAllActive(pageable);
    }

    @Override
    public List<ContraparteCaso> findByCaso(String idCaso) {
        return jpaRepository.findByCasoAndActive(idCaso);
    }

    @Override
    public List<ContraparteCaso> findByContraparte(String idContraparte) {
        return jpaRepository.findByContraparteAndActive(idContraparte);
    }

    @Override
    public void update(ContraparteCaso contraparteCaso) {
        jpaRepository.save(contraparteCaso);
    }

    @Override
    public void delete(String id, String usuario) {
        Optional<ContraparteCaso> contraparteCaso = jpaRepository.findById(id);
        if (contraparteCaso.isPresent()) {
            contraparteCaso.get().desactivar(usuario);
            jpaRepository.save(contraparteCaso.get());
        }
    }
}