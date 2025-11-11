package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateCasoDTO;
import com.bancoldex.abogadosexternos.domain.entities.Caso;
import com.bancoldex.abogadosexternos.domain.repositories.CasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Caso de uso para crear un caso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class CreateCasoUseCase {

    @Autowired
    private CasoRepository casoRepository;

    public String execute(CreateCasoDTO casoDTO, String usuarioCreacion) {
        // Generar ID único
        String idCaso = UUID.randomUUID().toString();

        // Crear entidad
        Caso caso = new Caso(
            idCaso,
            casoDTO.getIdTipoProceso(),
            casoDTO.getIdAccion(),
            usuarioCreacion
        );

        // Mapear campos opcionales
        caso.setGrupo(casoDTO.getGrupo());
        caso.setJurisdiccion(casoDTO.getJurisdiccion());
        caso.setIdAbogadoExterno(casoDTO.getIdAbogadoExterno());
        caso.setDescripcionActivo(casoDTO.getDescripcionActivo());
        caso.setFechaRadicacionInterna(casoDTO.getFechaRadicacionInterna());
        caso.setFechaEnvioAbogadoExterno(casoDTO.getFechaEnvioAbogadoExterno());
        caso.setValorPretensiones(casoDTO.getValorPretensiones());
        caso.setValorProvision(casoDTO.getValorProvision());
        caso.setValorContingencia(casoDTO.getValorContingencia());
        caso.setCastigado(casoDTO.getCastigado() != null ? casoDTO.getCastigado() : "N");
        caso.setCalificacionRiesgo(casoDTO.getCalificacionRiesgo());
        caso.setIndice(casoDTO.getIndice());
        caso.setIdCiudad(casoDTO.getIdCiudad());
        caso.setObservaciones(casoDTO.getObservaciones());
        caso.setEstadoInventario(casoDTO.getEstadoInventario());
        caso.setFechaEstadoProceso(casoDTO.getFechaEstadoProceso());
        caso.setFechaAdmisionConcursal(casoDTO.getFechaAdmisionConcursal());
        caso.setEntidadEncargada(casoDTO.getEntidadEncargada());
        caso.setNumeroExpediente(casoDTO.getNumeroExpediente());
        caso.setValorCertificacionCartera(casoDTO.getValorCertificacionCartera());
        caso.setJuzgadoInicial(casoDTO.getJuzgadoInicial());
        caso.setJuzgadoActual(casoDTO.getJuzgadoActual());
        caso.setNumeroProceso(casoDTO.getNumeroProceso());
        caso.setEstadoRama(casoDTO.getEstadoRama());
        caso.setNumeroEkogui(casoDTO.getNumeroEkogui());
        caso.setFechaMandamientoAdmision(casoDTO.getFechaMandamientoAdmision());
        caso.setFechaPresentacionDemanda(casoDTO.getFechaPresentacionDemanda());
        caso.setAbogadoInterno(casoDTO.getAbogadoInterno());
        caso.setBorrador(casoDTO.getBorrador() != null ? casoDTO.getBorrador() : "S");

        // Guardar
        casoRepository.save(caso);

        return idCaso;
    }
}