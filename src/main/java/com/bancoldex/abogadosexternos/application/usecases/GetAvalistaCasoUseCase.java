package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.AvalistaCaso;
import com.bancoldex.abogadosexternos.domain.repositories.AvalistaCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Caso de uso para obtener AvalistaCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional(readOnly = true)
public class GetAvalistaCasoUseCase {

    @Autowired
    private AvalistaCasoRepository avalistaCasoRepository;

    public Map<String, Object> execute(String id) {
        AvalistaCaso avalistaCaso = avalistaCasoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AvalistaCaso no encontrado con ID: " + id));

        Map<String, Object> result = new HashMap<>();
        result.put("idAvalistasCaso", avalistaCaso.getIdAvalistasCaso());
        result.put("idAvalista", avalistaCaso.getIdAvalista());
        result.put("idCaso", avalistaCaso.getIdCaso());

        result.put("fecCreacion", avalistaCaso.getFecCreacion());
        result.put("usuarioCreacion", avalistaCaso.getUsuarioCreacion());
        result.put("fecModificacion", avalistaCaso.getFecModificacion());
        result.put("usuarioModificacion", avalistaCaso.getUsuarioModificacion());
        result.put("activo", avalistaCaso.getActivo());

        return result;
    }

    public Map<String, Object> executeAll(Pageable pageable) {
        Page<AvalistaCaso> page = avalistaCasoRepository.findByActivoOrderByFecCreacionDesc("S", pageable);
        
        Map<String, Object> result = new HashMap<>();
        result.put("content", page.getContent());
        result.put("totalElements", page.getTotalElements());
        result.put("totalPages", page.getTotalPages());
        result.put("size", page.getSize());
        result.put("number", page.getNumber());

        return result;
    }

    public List<AvalistaCaso> executeByCaso(String idCaso) {
        return avalistaCasoRepository.findByIdCaso(idCaso);
    }

    public List<AvalistaCaso> executeByAvalista(String idAvalista) {
        return avalistaCasoRepository.findByIdAvalista(idAvalista);
    }
}