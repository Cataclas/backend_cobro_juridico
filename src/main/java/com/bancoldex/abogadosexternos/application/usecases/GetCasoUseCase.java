package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CasoDTO;
import com.bancoldex.abogadosexternos.domain.entities.Caso;
import com.bancoldex.abogadosexternos.domain.repositories.CasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Caso de uso para obtener casos.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional(readOnly = true)
public class GetCasoUseCase {

    @Autowired
    private CasoRepository casoRepository;

    public Optional<CasoDTO> findById(String id) {
        return casoRepository.findById(id)
                .filter(Caso::estaActivo)
                .map(this::mapToDTO);
    }

    public List<CasoDTO> findAll() {
        return casoRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public Page<CasoDTO> findAll(Pageable pageable) {
        return casoRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    public Page<CasoDTO> findAll(Pageable pageable, String idAbogadoExterno, String borrador) {
        return casoRepository.findWithFilters(pageable, idAbogadoExterno, borrador)
                .map(this::mapToDTO);
    }

    public List<CasoDTO> findByAbogado(String idAbogado) {
        return casoRepository.findByIdAbogadoExterno(idAbogado).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private CasoDTO mapToDTO(Caso caso) {
        CasoDTO dto = new CasoDTO();
        dto.setIdCaso(caso.getIdCaso());
        dto.setNumCaso(caso.getNumCaso());
        dto.setIdTipoProceso(caso.getIdTipoProceso());
        dto.setGrupo(caso.getGrupo());
        dto.setJurisdiccion(caso.getJurisdiccion());
        dto.setIdAccion(caso.getIdAccion());
        dto.setDescripcionActivo(caso.getDescripcionActivo());
        dto.setIdAbogadoExterno(caso.getIdAbogadoExterno());
        dto.setFechaRadicacionInterna(caso.getFechaRadicacionInterna());
        dto.setFechaEnvioAbogadoExterno(caso.getFechaEnvioAbogadoExterno());
        dto.setValorPretensiones(caso.getValorPretensiones());
        dto.setValorProvision(caso.getValorProvision());
        dto.setValorContingencia(caso.getValorContingencia());
        dto.setCastigado(caso.getCastigado());
        dto.setCalificacionRiesgo(caso.getCalificacionRiesgo());
        dto.setIndice(caso.getIndice());
        dto.setIdCiudad(caso.getIdCiudad());
        dto.setObservaciones(caso.getObservaciones());
        dto.setEstadoInventario(caso.getEstadoInventario());
        dto.setFechaEstadoProceso(caso.getFechaEstadoProceso());
        dto.setFechaAdmisionConcursal(caso.getFechaAdmisionConcursal());
        dto.setEntidadEncargada(caso.getEntidadEncargada());
        dto.setNumeroExpediente(caso.getNumeroExpediente());
        dto.setValorCertificacionCartera(caso.getValorCertificacionCartera());
        dto.setJuzgadoInicial(caso.getJuzgadoInicial());
        dto.setJuzgadoActual(caso.getJuzgadoActual());
        dto.setNumeroProceso(caso.getNumeroProceso());
        dto.setEstadoRama(caso.getEstadoRama());
        dto.setNumeroEkogui(caso.getNumeroEkogui());
        dto.setFechaMandamientoAdmision(caso.getFechaMandamientoAdmision());
        dto.setFechaPresentacionDemanda(caso.getFechaPresentacionDemanda());
        dto.setAbogadoInterno(caso.getAbogadoInterno());
        dto.setBorrador(caso.getBorrador());
        return dto;
    }
}