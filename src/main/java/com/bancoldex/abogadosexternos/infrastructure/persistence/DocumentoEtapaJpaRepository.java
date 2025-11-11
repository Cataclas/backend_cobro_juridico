package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.DocumentoEtapa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio JPA para DocumentoEtapa.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Repository
public interface DocumentoEtapaJpaRepository extends JpaRepository<DocumentoEtapa, String> {
    
    List<DocumentoEtapa> findByEtapaCaso_IdEtapaCasoAndActivo(String idEtapaCaso, String activo);
    
    List<DocumentoEtapa> findByEtapaCaso_IdEtapaCaso(String idEtapaCaso);
    
    List<DocumentoEtapa> findByActivo(String activo);
    
    List<DocumentoEtapa> findByTipoDocumento(String tipoDocumento);
}