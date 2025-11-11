package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.ContraparteCasoDTO;
import com.bancoldex.abogadosexternos.domain.entities.ContraparteCaso;
import com.bancoldex.abogadosexternos.domain.repositories.ContraparteCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Caso de uso para obtener ContraparteCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
public class GetContraparteCasoUseCase {

    @Autowired
    private ContraparteCasoRepository contraparteCasoRepository;

    public Map<String, Object> execute(String id) {
        Optional<ContraparteCaso> contraparteCaso = contraparteCasoRepository.findById(id);
        if (contraparteCaso.isEmpty()) {
            throw new RuntimeException("Relación Contraparte-Caso no encontrada");
        }
        
        return convertToMap(contraparteCaso.get());
    }

    public Map<String, Object> executeAll(Pageable pageable) {
        Page<ContraparteCaso> page = contraparteCasoRepository.findAll(pageable);
        
        List<Map<String, Object>> content = page.getContent().stream()
            .map(this::convertToMap)
            .collect(Collectors.toList());
        
        Map<String, Object> result = new HashMap<>();
        result.put("content", content);
        result.put("totalElements", page.getTotalElements());
        result.put("totalPages", page.getTotalPages());
        result.put("size", page.getSize());
        result.put("number", page.getNumber());
        
        return result;
    }

    public List<Map<String, Object>> executeByCaso(String idCaso) {
        List<ContraparteCaso> contrapartes = contraparteCasoRepository.findByCaso(idCaso);
        return contrapartes.stream()
            .map(this::convertToMap)
            .collect(Collectors.toList());
    }

    public List<Map<String, Object>> executeByContraparte(String idContraparte) {
        List<ContraparteCaso> casos = contraparteCasoRepository.findByContraparte(idContraparte);
        return casos.stream()
            .map(this::convertToMap)
            .collect(Collectors.toList());
    }

    private Map<String, Object> convertToMap(ContraparteCaso contraparteCaso) {
        Map<String, Object> map = new HashMap<>();
        map.put("idContraparteCaso", contraparteCaso.getIdContraparteCaso());
        map.put("idContraparte", contraparteCaso.getIdContraparte());
        map.put("idCaso", contraparteCaso.getIdCaso());
        map.put("fecCreacion", contraparteCaso.getFecCreacion());
        map.put("usuarioCreacion", contraparteCaso.getUsuarioCreacion());
        map.put("fecModificacion", contraparteCaso.getFecModificacion());
        map.put("usuarioModificacion", contraparteCaso.getUsuarioModificacion());
        map.put("activo", contraparteCaso.getActivo());
        return map;
    }
}