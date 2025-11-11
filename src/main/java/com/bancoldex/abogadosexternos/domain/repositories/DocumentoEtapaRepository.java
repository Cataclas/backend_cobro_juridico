package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.DocumentoEtapa;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio de dominio para DocumentoEtapa.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public interface DocumentoEtapaRepository {
    
    DocumentoEtapa save(DocumentoEtapa documento);
    
    Optional<DocumentoEtapa> findById(String id);
    
    List<DocumentoEtapa> findByIdEtapaCasoAndActivo(String idEtapaCaso, String activo);
    
    List<DocumentoEtapa> findByIdEtapaCaso(String idEtapaCaso);
    
    List<DocumentoEtapa> findByActivo(String activo);
    
    org.springframework.data.domain.Page<DocumentoEtapa> findAll(org.springframework.data.domain.Pageable pageable);
    
    List<DocumentoEtapa> findByTipoDocumento(String tipoDocumento);
    
    void deleteById(String id);
}