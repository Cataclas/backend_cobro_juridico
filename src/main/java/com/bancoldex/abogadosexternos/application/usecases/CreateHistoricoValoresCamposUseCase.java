package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.HistoricoValoresCampos;
import com.bancoldex.abogadosexternos.domain.repositories.HistoricoValoresCamposRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateHistoricoValoresCamposUseCase {

    @Autowired
    private HistoricoValoresCamposRepository historicoRepository;

    public void execute(String idValorCampoEtapa, String valorAnterior, String valorNuevo, 
                       String usuarioCreacion, String tipoOperacion) {
        String id = UUID.randomUUID().toString();
        
        HistoricoValoresCampos historico = new HistoricoValoresCampos(
            id,
            idValorCampoEtapa,
            valorAnterior,
            valorNuevo,
            usuarioCreacion,
            tipoOperacion
        );
        
        historicoRepository.save(historico);
    }
}