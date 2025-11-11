package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CasoDTO;
import com.bancoldex.abogadosexternos.domain.entities.Caso;
import com.bancoldex.abogadosexternos.domain.exceptions.CasoNotFoundException;
import com.bancoldex.abogadosexternos.domain.repositories.CasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de uso para actualizar un caso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class UpdateCasoUseCase {

    @Autowired
    private CasoRepository casoRepository;

    public void execute(String id, CasoDTO casoDTO, String usuarioModificacion) {
        Caso caso = casoRepository.findById(id)
                .orElseThrow(() -> new CasoNotFoundException(id));

        if (!caso.estaActivo()) {
            throw new RuntimeException("No se puede actualizar un caso inactivo");
        }

        // Actualizar campos
        caso.setIdTipoProceso(casoDTO.getIdTipoProceso());
        caso.setGrupo(casoDTO.getGrupo());
        caso.setJurisdiccion(casoDTO.getJurisdiccion());
        caso.setIdAccion(casoDTO.getIdAccion());
        caso.setDescripcionActivo(casoDTO.getDescripcionActivo());

        caso.setIdAbogadoExterno(casoDTO.getIdAbogadoExterno());
        caso.setFechaRadicacionInterna(casoDTO.getFechaRadicacionInterna());
        caso.setFechaEnvioAbogadoExterno(casoDTO.getFechaEnvioAbogadoExterno());
        caso.setValorPretensiones(casoDTO.getValorPretensiones());
        caso.setValorProvision(casoDTO.getValorProvision());
        caso.setValorContingencia(casoDTO.getValorContingencia());
        caso.setCastigado(casoDTO.getCastigado());
        caso.setCalificacionRiesgo(casoDTO.getCalificacionRiesgo());
        caso.setIndice(casoDTO.getIndice());
        caso.setIdCiudad(casoDTO.getIdCiudad());
        caso.setObservaciones(casoDTO.getObservaciones());

        // Actualizar auditoría
        caso.actualizar(usuarioModificacion);

        // Guardar
        casoRepository.save(caso);
    }
}