package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.ContratoCaso;
import com.bancoldex.abogadosexternos.domain.repositories.ContratoCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Caso de uso para obtener ContratoCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional(readOnly = true)
public class GetContratoCasoUseCase {

    @Autowired
    private ContratoCasoRepository contratoCasoRepository;

    public Map<String, Object> execute(String id) {
        ContratoCaso contratoCaso = contratoCasoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ContratoCaso no encontrado con ID: " + id));

        Map<String, Object> result = new HashMap<>();
        result.put("idContratoCaso", contratoCaso.getIdContratoCaso());
        result.put("idContrato", contratoCaso.getIdContrato());
        result.put("idCaso", contratoCaso.getIdCaso());
        result.put("fecCreacion", contratoCaso.getFecCreacion());
        result.put("usuarioCreacion", contratoCaso.getUsuarioCreacion());
        result.put("fecModificacion", contratoCaso.getFecModificacion());
        result.put("usuarioModificacion", contratoCaso.getUsuarioModificacion());
        result.put("activo", contratoCaso.getActivo());

        return result;
    }

    public Map<String, Object> executeAll(Pageable pageable) {
        Page<ContratoCaso> page = contratoCasoRepository.findByActivoOrderByFecCreacionDesc("S", pageable);
        
        Map<String, Object> result = new HashMap<>();
        result.put("content", page.getContent());
        result.put("totalElements", page.getTotalElements());
        result.put("totalPages", page.getTotalPages());
        result.put("size", page.getSize());
        result.put("number", page.getNumber());

        return result;
    }

    public List<ContratoCaso> executeByCaso(String idCaso) {
        return contratoCasoRepository.findByIdCaso(idCaso);
    }

    public List<ContratoCaso> executeByContrato(String idContrato) {
        return contratoCasoRepository.findByIdContrato(idContrato);
    }
}