package com.bancoldex.abogadosexternos.application.usecases;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.bancoldex.abogadosexternos.application.dtos.HistoricoValoresCamposDTO;
import com.bancoldex.abogadosexternos.domain.entities.Campo;
import com.bancoldex.abogadosexternos.domain.entities.CampoEtapa;
import com.bancoldex.abogadosexternos.domain.entities.Caso;
import com.bancoldex.abogadosexternos.domain.entities.HistoricoValoresCampos;
import com.bancoldex.abogadosexternos.domain.entities.ValorCampoEtapa;
import com.bancoldex.abogadosexternos.domain.repositories.CampoEtapaRepository;
import com.bancoldex.abogadosexternos.domain.repositories.CampoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.CasoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaRepository;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaTipoProcesoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.HistoricoValoresCamposRepository;
import com.bancoldex.abogadosexternos.domain.repositories.ValorCampoEtapaRepository;
import com.bancoldex.abogadosexternos.infrastructure.persistence.HistoricoValoresCamposRepositoryAdapter;
import com.bancoldex.abogadosexternos.domain.entities.Etapa;
import com.bancoldex.abogadosexternos.domain.entities.EtapaTipoProceso;

@Service
public class GetHistoricoValoresCamposUseCase {

    @Autowired
    private HistoricoValoresCamposRepository historicoRepository;
    
    @Autowired
    private HistoricoValoresCamposRepositoryAdapter historicoAdapter;
    
    @Autowired
    private ValorCampoEtapaRepository valorCampoEtapaRepository;
    
    @Autowired
    private CampoEtapaRepository campoEtapaRepository;
    
    @Autowired
    private CampoRepository campoRepository;
    

    
    @Autowired
    private CasoRepository casoRepository;
    
    @Autowired
    private EtapaTipoProcesoRepository etapaTipoProcesoRepository;
    
    @Autowired
    private EtapaRepository etapaRepository;

    public List<HistoricoValoresCamposDTO> findByValor(String idValor) {
        return historicoRepository.findByIdValorOrderByFechaCambioDesc(idValor)
                .stream()
                .map(this::convertToEnrichedDTO)
                .collect(Collectors.toList());
    }

    public Page<HistoricoValoresCamposDTO> findByValor(String idValor, Pageable pageable) {
        Page<HistoricoValoresCampos> page = historicoRepository.findByIdValorOrderByFechaCambioDesc(idValor, pageable);
        List<HistoricoValoresCamposDTO> dtos = page.getContent()
                .stream()
                .map(this::convertToEnrichedDTO)
                .collect(Collectors.toList());
        return new PageImpl<>(dtos, pageable, page.getTotalElements());
    }

    public List<HistoricoValoresCamposDTO> findByCaso(String idCaso) {
        return historicoAdapter.findByCasoOrderByFechaCambioDesc(idCaso)
                .stream()
                .map(this::convertToEnrichedDTO)
                .collect(Collectors.toList());
    }

    public Page<HistoricoValoresCamposDTO> findAll(Pageable pageable) {
        Page<HistoricoValoresCampos> page = historicoRepository.findAllByActivoOrderByFechaCambioDesc("S", pageable);
        List<HistoricoValoresCamposDTO> dtos = page.getContent()
                .stream()
                .map(this::convertToEnrichedDTO)
                .collect(Collectors.toList());
        return new PageImpl<>(dtos, pageable, page.getTotalElements());
    }
    
    private String obtenerNombreEtapa(String idEtapaTipoProceso) {
        try {
            Optional<EtapaTipoProceso> etapaTipoOpt = etapaTipoProcesoRepository.findById(idEtapaTipoProceso);
            if (etapaTipoOpt.isPresent()) {
                String idEtapa = etapaTipoOpt.get().getIdEtapa();
                Optional<Etapa> etapaOpt = etapaRepository.findById(idEtapa);
                if (etapaOpt.isPresent()) {
                    return etapaOpt.get().getNombreEtapa();
                }
            }
        } catch (Exception e) {
            // Ignorar error
        }
        return "Etapa no identificada";
    }

    private HistoricoValoresCamposDTO convertToEnrichedDTO(HistoricoValoresCampos historico) {
        HistoricoValoresCamposDTO dto = new HistoricoValoresCamposDTO();
        dto.setIdHistorico(historico.getIdHistorico());
        dto.setIdValorCampoEtapa(historico.getIdValor());
        dto.setValorAnterior(historico.getValorAnterior());
        dto.setValorNuevo(historico.getValorNuevo());
        dto.setFechaCambio(historico.getFechaCambio());
        dto.setTipoOperacion(historico.getTipoOperacion());

        // Enriquecer con información contextual
        enrichWithContextualInfo(dto, historico.getIdValor());

        return dto;
    }

    private void enrichWithContextualInfo(HistoricoValoresCamposDTO dto, String idValor) {
        try {
            Optional<ValorCampoEtapa> valorCampoOpt = valorCampoEtapaRepository.findById(idValor);
            if (valorCampoOpt.isPresent()) {
                ValorCampoEtapa valorCampo = valorCampoOpt.get();
                dto.setIdCaso(valorCampo.getIdCaso());
                // ValorCampoEtapa no tiene idEtapaCaso directamente
                // dto.setIdEtapaCaso(valorCampo.getIdEtapaCaso());

                // Obtener información del campo y etapa
                Optional<CampoEtapa> campoEtapaOpt = campoEtapaRepository.findById(valorCampo.getIdCamposEtapa());
                if (campoEtapaOpt.isPresent()) {
                    CampoEtapa campoEtapa = campoEtapaOpt.get();
                    
                    // Nombre del campo
                    Optional<Campo> campoOpt = campoRepository.findById(campoEtapa.getIdCampo());
                    if (campoOpt.isPresent()) {
                        dto.setNombreCampo(campoOpt.get().getNombreCampo());
                    }
                    
                    // Nombre de la etapa
                    String nombreEtapa = obtenerNombreEtapa(campoEtapa.getIdEtapasTipoProceso());
                    dto.setNombreEtapa(nombreEtapa);
                }

                // Obtener información del caso
                Optional<Caso> casoOpt = casoRepository.findById(valorCampo.getIdCaso());
                if (casoOpt.isPresent()) {
                    // Caso no tiene numCaso, usar descripcionActivo o idCaso
                    Caso caso = casoOpt.get();
                    dto.setNumCaso(caso.getDescripcionActivo() != null ? caso.getDescripcionActivo() : caso.getIdCaso());
                }
            }
        } catch (Exception e) {
            // Si falla el enriquecimiento, continuar con los datos básicos
        }
    }
}