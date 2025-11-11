package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.*;
import com.bancoldex.abogadosexternos.domain.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class CreateEtapasCamposCasoUseCase {

    @Autowired
    private EtapaTipoProcesoRepository etapaTipoProcesoRepository;
    
    @Autowired
    private EtapaCasoRepository etapaCasoRepository;
    
    @Autowired
    private CampoEtapaRepository campoEtapaRepository;
    
    @Autowired
    private ValorCampoEtapaRepository valorCampoEtapaRepository;
    
    @Autowired
    private CasoRepository casoRepository;

    public void execute(String idCaso, String idTipoProceso, String usuarioCreacion) {
        // Obtener caso para fecha de envío al abogado externo
        Caso caso = casoRepository.findById(idCaso)
            .orElseThrow(() -> new RuntimeException("Caso no encontrado"));
        
        LocalDate fechaBase = caso.getFechaEnvioAbogadoExterno();
        if (fechaBase == null) {
            fechaBase = LocalDate.now();
        }
        
        // Obtener etapas del tipo de proceso ordenadas
        List<EtapaTipoProceso> etapasTipoProceso = etapaTipoProcesoRepository.findByIdTipoProcesoAndActivo(idTipoProceso, "S");
        etapasTipoProceso.sort(Comparator.comparing(EtapaTipoProceso::getOrden));
        
        LocalDate fechaInicioActual = fechaBase;
        
        for (EtapaTipoProceso etapaTipoProceso : etapasTipoProceso) {
            // Crear EtapaCaso con fechas calculadas
            String idEtapaCaso = UUID.randomUUID().toString();
            EtapaCaso etapaCaso = new EtapaCaso(idEtapaCaso, etapaTipoProceso.getIdEtapasTipoProceso(), idCaso, usuarioCreacion);
            etapaCaso.setEstado("PENDIENTE");
            etapaCaso.setFechaInicio(fechaInicioActual);
            
            // Calcular fecha vencimiento
            Integer duracionDias = etapaTipoProceso.getDuracionDias();
            if (duracionDias == null) {
                duracionDias = 0;
            }
            LocalDate fechaVencimiento = fechaInicioActual.plusDays(duracionDias);
            etapaCaso.setFechaVencimiento(fechaVencimiento);
            
            etapaCasoRepository.save(etapaCaso);
            
            // Obtener campos de la etapa y crear valores
            List<CampoEtapa> camposEtapa = campoEtapaRepository.findByIdEtapasTipoProcesoAndActivo(etapaTipoProceso.getIdEtapasTipoProceso(), "S");
            
            for (CampoEtapa campoEtapa : camposEtapa) {
                String idValorCampo = UUID.randomUUID().toString();
                ValorCampoEtapa valorCampo = new ValorCampoEtapa(idValorCampo, idCaso, campoEtapa.getIdCampoEtapa(), usuarioCreacion);
                valorCampoEtapaRepository.save(valorCampo);
            }
            
            // La siguiente etapa inicia cuando vence la actual
            fechaInicioActual = fechaVencimiento;
        }
    }
}