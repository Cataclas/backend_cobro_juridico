package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.Contrato;
import com.bancoldex.abogadosexternos.domain.repositories.ContratoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Caso de uso para obtener contratos.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional(readOnly = true)
public class GetContratoUseCase {

    @Autowired
    private ContratoRepository contratoRepository;

    public Map<String, Object> execute(String idContrato) {
        Contrato contrato = contratoRepository.findById(idContrato)
            .orElseThrow(() -> new RuntimeException("Contrato no encontrado con ID: " + idContrato));

        return convertToMap(contrato);
    }

    public Map<String, Object> executeAll(Pageable pageable) {
        Page<Contrato> contratos = contratoRepository.findByActivoOrderByFechaCreacionDesc("S", pageable);
        
        List<Map<String, Object>> contratosList = contratos.getContent().stream()
            .map(this::convertToMap)
            .collect(Collectors.toList());

        Map<String, Object> response = new HashMap<>();
        response.put("contratos", contratosList);
        response.put("totalElements", contratos.getTotalElements());
        response.put("totalPages", contratos.getTotalPages());
        response.put("currentPage", contratos.getNumber());
        response.put("pageSize", contratos.getSize());

        return response;
    }

    public List<Map<String, Object>> executeByNumContrato(String numContrato) {
        List<Contrato> contratos = contratoRepository.findByNumContratoContainingIgnoreCaseAndActivo(numContrato, "S");
        
        return contratos.stream()
            .map(this::convertToMap)
            .collect(Collectors.toList());
    }

    private Map<String, Object> convertToMap(Contrato contrato) {
        Map<String, Object> contratoMap = new HashMap<>();
        contratoMap.put("idContrato", contrato.getIdContrato());
        contratoMap.put("claseContrato", contrato.getClaseContrato());
        contratoMap.put("numContrato", contrato.getNumContrato());
        contratoMap.put("fechaCreacion", contrato.getFechaCreacion());
        contratoMap.put("usuarioCreacion", contrato.getUsuarioCreacion());
        contratoMap.put("fechaModificacion", contrato.getFechaModificacion());
        contratoMap.put("usuarioModificacion", contrato.getUsuarioModificacion());
        contratoMap.put("activo", contrato.getActivo());
        
        return contratoMap;
    }
}