package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.DocumentoEtapa;
import com.bancoldex.abogadosexternos.domain.repositories.DocumentoEtapaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador del repositorio de DocumentoEtapa.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Component
public class DocumentoEtapaRepositoryAdapter implements DocumentoEtapaRepository {

    @Autowired
    private DocumentoEtapaJpaRepository jpaRepository;

    @Override
    public DocumentoEtapa save(DocumentoEtapa documento) {
        return jpaRepository.save(documento);
    }

    @Override
    public Optional<DocumentoEtapa> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<DocumentoEtapa> findByIdEtapaCasoAndActivo(String idEtapaCaso, String activo) {
        return jpaRepository.findByEtapaCaso_IdEtapaCasoAndActivo(idEtapaCaso, activo);
    }

    @Override
    public List<DocumentoEtapa> findByIdEtapaCaso(String idEtapaCaso) {
        return jpaRepository.findByEtapaCaso_IdEtapaCaso(idEtapaCaso);
    }

    @Override
    public List<DocumentoEtapa> findByActivo(String activo) {
        return jpaRepository.findByActivo(activo);
    }

    @Override
    public org.springframework.data.domain.Page<DocumentoEtapa> findAll(org.springframework.data.domain.Pageable pageable) {
        return jpaRepository.findAll(pageable);
    }

    @Override
    public List<DocumentoEtapa> findByTipoDocumento(String tipoDocumento) {
        return jpaRepository.findByTipoDocumento(tipoDocumento);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }
}