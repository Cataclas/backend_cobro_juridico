package com.bancoldex.abogadosexternos.application.usecases;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bancoldex.abogadosexternos.application.dtos.ExportCasoDTO;
import com.bancoldex.abogadosexternos.application.dtos.ExportCasosFilterDTO;
import com.bancoldex.abogadosexternos.domain.entities.AvalistaCaso;
import com.bancoldex.abogadosexternos.domain.entities.Campo;
import com.bancoldex.abogadosexternos.domain.entities.Caso;
import com.bancoldex.abogadosexternos.domain.entities.ContraparteCaso;
import com.bancoldex.abogadosexternos.domain.entities.ContratoCaso;
import com.bancoldex.abogadosexternos.domain.entities.ValorCampoEtapa;
import com.bancoldex.abogadosexternos.domain.repositories.AbogadoExternoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.AccionRepository;
import com.bancoldex.abogadosexternos.domain.repositories.AvalistaCasoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.AvalistaRepository;
import com.bancoldex.abogadosexternos.domain.repositories.CampoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.CampoEtapaRepository;
import com.bancoldex.abogadosexternos.domain.repositories.CasoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.ContraparteCasoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.ContraparteRepository;
import com.bancoldex.abogadosexternos.domain.repositories.ContratoCasoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.ContratoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaCasoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.TipoProcesoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.ValorCampoEtapaRepository;
import com.bancoldex.abogadosexternos.infrastructure.services.LocationService;

@Service
public class ExportCasosUseCase {
    
    private final CasoRepository casoRepository;
    private final ValorCampoEtapaRepository valorCampoEtapaRepository;
    private final CampoRepository campoRepository;
    private final EtapaCasoRepository etapaCasoRepository;
    private final ContraparteCasoRepository contraparteCasoRepository;
    private final AvalistaCasoRepository avalistaCasoRepository;
    private final ContratoCasoRepository contratoCasoRepository;
    private final TipoProcesoRepository tipoProcesoRepository;
    private final AccionRepository accionRepository;
    private final LocationService locationService;
    private final ContraparteRepository contraparteRepository;
    private final AvalistaRepository avalistaRepository;
    private final ContratoRepository contratoRepository;
    private final AbogadoExternoRepository abogadoExternoRepository;
    private final CampoEtapaRepository campoEtapaRepository;
    public ExportCasosUseCase(CasoRepository casoRepository, ValorCampoEtapaRepository valorCampoEtapaRepository,
                             CampoRepository campoRepository, EtapaCasoRepository etapaCasoRepository,
                             ContraparteCasoRepository contraparteCasoRepository, AvalistaCasoRepository avalistaCasoRepository,
                             ContratoCasoRepository contratoCasoRepository, TipoProcesoRepository tipoProcesoRepository,
                             AccionRepository accionRepository, LocationService locationService,
                             ContraparteRepository contraparteRepository, AvalistaRepository avalistaRepository,
                             ContratoRepository contratoRepository, AbogadoExternoRepository abogadoExternoRepository,
                             CampoEtapaRepository campoEtapaRepository) {
        this.casoRepository = casoRepository;
        this.valorCampoEtapaRepository = valorCampoEtapaRepository;
        this.campoRepository = campoRepository;
        this.etapaCasoRepository = etapaCasoRepository;
        this.contraparteCasoRepository = contraparteCasoRepository;
        this.avalistaCasoRepository = avalistaCasoRepository;
        this.contratoCasoRepository = contratoCasoRepository;
        this.tipoProcesoRepository = tipoProcesoRepository;
        this.accionRepository = accionRepository;
        this.locationService = locationService;
        this.contraparteRepository = contraparteRepository;
        this.avalistaRepository = avalistaRepository;
        this.contratoRepository = contratoRepository;
        this.abogadoExternoRepository = abogadoExternoRepository;
        this.campoEtapaRepository = campoEtapaRepository;
    }
    
    private boolean campoCorrespondeAEtapa(String idCamposEtapa, String idCampo) {
        return campoEtapaRepository.findById(idCamposEtapa)
                .map(campoEtapa -> campoEtapa.getIdCampo().equals(idCampo))
                .orElse(false);
    }

    public List<ExportCasoDTO> execute(ExportCasosFilterDTO filters) {
        List<Caso> casos = casoRepository.findAll();
        List<Campo> todosCampos = campoRepository.findAll();
        
        return casos.stream()
                .filter(caso -> applyFilters(caso, filters))
                .map(caso -> mapToExportDTO(caso, todosCampos))
                .collect(Collectors.toList());
    }
    
    private boolean applyFilters(Caso caso, ExportCasosFilterDTO filters) {
        if (filters == null) return true;
        
        if (filters.getNumCaso() != null && caso.getNumCaso() != null &&
            !caso.getNumCaso().toString().contains(filters.getNumCaso())) {
            return false;
        }
        
        if (filters.getGrupo() != null && 
            !filters.getGrupo().equals(caso.getGrupo())) {
            return false;
        }
        
        if (filters.getJurisdiccion() != null && 
            !filters.getJurisdiccion().equals(caso.getJurisdiccion())) {
            return false;
        }
        
        if (filters.getEstadoInventario() != null && 
            !filters.getEstadoInventario().equals(caso.getEstadoInventario())) {
            return false;
        }
        
        if (filters.getAbogadoExterno() != null && 
            !filters.getAbogadoExterno().equals(caso.getIdAbogadoExterno())) {
            return false;
        }
        
        if (filters.getAbogadoInterno() != null && 
            !filters.getAbogadoInterno().equals(caso.getAbogadoInterno())) {
            return false;
        }
        
        if (filters.getBorrador() != null && 
            !filters.getBorrador().equals(caso.getBorrador())) {
            return false;
        }
        
        if (filters.getFechaEnvioAbogadoExternoDesde() != null && caso.getFechaEnvioAbogadoExterno() != null &&
            caso.getFechaEnvioAbogadoExterno().isBefore(filters.getFechaEnvioAbogadoExternoDesde())) {
            return false;
        }
        
        if (filters.getFechaEnvioAbogadoExternoHasta() != null && caso.getFechaEnvioAbogadoExterno() != null &&
            caso.getFechaEnvioAbogadoExterno().isAfter(filters.getFechaEnvioAbogadoExternoHasta())) {
            return false;
        }
        
        return true;
    }
    
    private ExportCasoDTO mapToExportDTO(Caso caso, List<Campo> todosCampos) {
        ExportCasoDTO dto = new ExportCasoDTO();
        
        // Datos fijos del caso
        dto.setNumCaso(caso.getNumCaso() != null ? caso.getNumCaso().toString() : null);
        dto.setGrupo(caso.getGrupo());
        dto.setJurisdiccion(caso.getJurisdiccion());
        dto.setDescripcionActivo(caso.getDescripcionActivo());
        dto.setFecRadicacionInterna(caso.getFechaRadicacionInterna());
        dto.setFecEnvioAbogadoExterno(caso.getFechaEnvioAbogadoExterno());
        dto.setValPretensiones(caso.getValorPretensiones() != null ? caso.getValorPretensiones().doubleValue() : null);
        dto.setValProvision(caso.getValorProvision() != null ? caso.getValorProvision().doubleValue() : null);
        dto.setValContingencia(caso.getValorContingencia() != null ? caso.getValorContingencia().doubleValue() : null);
        dto.setCastigado(caso.getCastigado());
        dto.setCalificacionRiesgo(caso.getCalificacionRiesgo());
        dto.setIndice(caso.getIndice() != null ? caso.getIndice().doubleValue() : null);
        dto.setObservaciones(caso.getObservaciones());
        dto.setEstadoInventario(caso.getEstadoInventario());
        dto.setFecEstadoProceso(caso.getFechaEstadoProceso());
        dto.setFecAdmisionConcursal(caso.getFechaAdmisionConcursal());
        dto.setEntidadEncargada(caso.getEntidadEncargada());
        dto.setNumExpediente(caso.getNumeroExpediente());
        dto.setValCertificacionCartera(caso.getValorCertificacionCartera() != null ? caso.getValorCertificacionCartera().doubleValue() : null);
        dto.setJuzgadoInicial(caso.getJuzgadoInicial());
        dto.setJuzgadoActual(caso.getJuzgadoActual());
        dto.setNumProceso(caso.getNumeroProceso());
        dto.setEstadoRama(caso.getEstadoRama());
        dto.setNumEkogui(caso.getNumeroEkogui());
        dto.setFecMandamientoAdmision(caso.getFechaMandamientoAdmision());
        dto.setFecPresentacionDemanda(caso.getFechaPresentacionDemanda());
        dto.setAbogadoInterno(caso.getAbogadoInterno());
        
        // Obtener datos relacionados con nombres
        setRelatedData(dto, caso);
        setLookupData(dto, caso);
        
        // Mapear campos dinámicos - necesitamos hacer JOIN con campos_etapa
        Map<String, Object> camposDinamicos = new HashMap<>();
        
        // Obtener todos los valores de campos para este caso
        List<ValorCampoEtapa> valoresCampo = valorCampoEtapaRepository.findByIdCaso(caso.getIdCaso());
        
        // Para cada campo, buscar si tiene valor en alguna etapa de este caso
        for (Campo campo : todosCampos) {
            String valorEncontrado = null;
            
            // Buscar valor en cualquier etapa que tenga este campo
            for (ValorCampoEtapa valorCampo : valoresCampo) {
            	
                // Aquí necesitamos verificar si el id_campos_etapa corresponde a este campo
                // Esto requiere hacer JOIN con la tabla campos_etapa
                if (campoCorrespondeAEtapa(valorCampo.getIdCamposEtapa(), campo.getIdCampo())) {
                    valorEncontrado = valorCampo.getValor();
                    break; // Tomar el primer valor encontrado
                }
            }
            
            camposDinamicos.put(campo.getNombreCampo(), valorEncontrado);
        }
        
        dto.setCamposDinamicos(camposDinamicos);
        
        return dto;
    }
    
    private void setRelatedData(ExportCasoDTO dto, Caso caso) {
        String idCaso = caso.getIdCaso();
        
        // Contrapartes
        List<ContraparteCaso> contrapartes = contraparteCasoRepository.findByCaso(idCaso);
        if (!contrapartes.isEmpty()) {
            contraparteRepository.findById(contrapartes.get(0).getIdContraparte())
                .ifPresent(c -> {
                    String nombre = c.getRazonSocial() != null ? c.getRazonSocial() : c.getNombreCompleto();
                    dto.setContraparte1(c.getNumIdentificacion() + " " + nombre);
                });
            if (contrapartes.size() > 1) {
                String otrasContrapartes = contrapartes.stream()
                    .skip(1)
                    .map(cc -> contraparteRepository.findById(cc.getIdContraparte())
                        .map(c -> {
                            String nombre = c.getRazonSocial() != null ? c.getRazonSocial() : c.getNombreCompleto();
                            return c.getNumIdentificacion() + " " + nombre;
                        }).orElse(""))
                    .filter(texto -> !texto.isEmpty())
                    .collect(Collectors.joining(" / "));
                dto.setContraparte2(otrasContrapartes);
            }
        }
        
        // Avalistas
        List<AvalistaCaso> avalistas = avalistaCasoRepository.findByIdCaso(idCaso);
        if (!avalistas.isEmpty()) {
            avalistaRepository.findById(avalistas.get(0).getIdAvalista())
                .ifPresent(a -> dto.setAvalista1(a.getNumIdentificacion() + " " + a.getNombreCompleto()));
            if (avalistas.size() > 1) {
                String otrosAvalistas = avalistas.stream()
                    .skip(1)
                    .map(ac -> avalistaRepository.findById(ac.getIdAvalista())
                        .map(a -> a.getNumIdentificacion() + " " + a.getNombreCompleto()).orElse(""))
                    .filter(texto -> !texto.isEmpty())
                    .collect(Collectors.joining(" / "));
                dto.setAvalista2(otrosAvalistas);
            }
        }
        
        // Contratos
        List<ContratoCaso> contratos = contratoCasoRepository.findByIdCaso(idCaso);
        if (!contratos.isEmpty()) {
            contratoRepository.findById(contratos.get(0).getIdContrato())
                .ifPresent(c -> dto.setContratos1(c.getClaseContrato() + " # " + c.getNumContrato()));
            if (contratos.size() > 1) {
                String otrosContratos = contratos.stream()
                    .skip(1)
                    .map(cc -> contratoRepository.findById(cc.getIdContrato())
                        .map(c -> c.getClaseContrato() + " # " + c.getNumContrato()).orElse(""))
                    .filter(contrato -> !contrato.isEmpty())
                    .collect(Collectors.joining(" / "));
                dto.setContratos2(otrosContratos);
            }
        }
    }
    
    private void setLookupData(ExportCasoDTO dto, Caso caso) {
        // Tipo Proceso
        if (caso.getIdTipoProceso() != null) {
            tipoProcesoRepository.findById(caso.getIdTipoProceso())
                .ifPresent(tp -> dto.setTipoProceso(tp.getNombreTipoProceso()));
        }
        
        // Acción
        if (caso.getIdAccion() != null) {
            accionRepository.findById(caso.getIdAccion())
                .ifPresent(a -> dto.setAccion(a.getNombreAccion()));
        }
        
        // Ciudad
        if (caso.getIdCiudad() != null) {
            String ciudadNombre = locationService.getCiudadNombre(caso.getIdCiudad());
            dto.setCiudad(ciudadNombre);
        }
        
        // Abogado Externo
        if (caso.getIdAbogadoExterno() != null) {
            abogadoExternoRepository.findByIdWithUsuario(caso.getIdAbogadoExterno())
                .ifPresent(abogado -> {
                    dto.setAbogadoExterno(abogado.getNombreCompleto());
                    dto.setAbogadoExternoIdentificacion(abogado.getNumIdentificacion());
                    dto.setAbogadoExternoGenero(abogado.getGenero());
                    dto.setAbogadoExternoTelefono(abogado.getTelefono());
                    dto.setAbogadoExternoDireccion(abogado.getDireccion());
                    dto.setAbogadoExternoEmail(abogado.getEmail());
                    
                    // Ciudad del abogado
                    if (abogado.getIdCiudad() != null) {
                        String ciudadAbogado = locationService.getCiudadNombre(abogado.getIdCiudad());
                        dto.setAbogadoExternoCiudad(ciudadAbogado);
                    }
                });
        }
    }
}