package com.bancoldex.abogadosexternos.application.usecases;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bancoldex.abogadosexternos.application.dtos.CreateCasoCompletoDTO;
import com.bancoldex.abogadosexternos.domain.entities.Avalista;
import com.bancoldex.abogadosexternos.domain.entities.AvalistaCaso;
import com.bancoldex.abogadosexternos.domain.entities.Campo;
import com.bancoldex.abogadosexternos.domain.entities.CampoEtapa;
import com.bancoldex.abogadosexternos.domain.entities.Caso;
import com.bancoldex.abogadosexternos.domain.entities.Contraparte;
import com.bancoldex.abogadosexternos.domain.entities.ContraparteCaso;
import com.bancoldex.abogadosexternos.domain.entities.Contrato;
import com.bancoldex.abogadosexternos.domain.entities.ContratoCaso;
import com.bancoldex.abogadosexternos.domain.entities.EtapaCaso;
import com.bancoldex.abogadosexternos.domain.entities.EtapaTipoProceso;
import com.bancoldex.abogadosexternos.domain.entities.ValorCampoEtapa;
import com.bancoldex.abogadosexternos.domain.repositories.AvalistaCasoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.AvalistaRepository;
import com.bancoldex.abogadosexternos.domain.repositories.CampoEtapaRepository;
import com.bancoldex.abogadosexternos.domain.repositories.CampoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.CasoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.ContraparteCasoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.ContraparteRepository;
import com.bancoldex.abogadosexternos.domain.repositories.ContratoCasoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.ContratoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaCasoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaTipoProcesoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.ValorCampoEtapaRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
@Transactional
public class CreateCasoCompletoUseCase {

	@Autowired
	private CasoRepository casoRepository;

	@Autowired
	private ContraparteRepository contraparteRepository;

	@Autowired
	private AvalistaRepository avalistaRepository;

	@Autowired
	private ContratoRepository contratoRepository;

	@Autowired
	private ContraparteCasoRepository contraparteCasoRepository;

	@Autowired
	private AvalistaCasoRepository avalistaCasoRepository;

	@Autowired
	private ContratoCasoRepository contratoCasoRepository;

	@Autowired
	private EtapaTipoProcesoRepository etapaTipoProcesoRepository;

	@Autowired
	private EtapaCasoRepository etapaCasoRepository;

	@Autowired
	private CampoEtapaRepository campoEtapaRepository;

	@Autowired
	private CampoRepository campoRepository;

	@Autowired
	private ValorCampoEtapaRepository valorCampoEtapaRepository;

	private final ObjectMapper objectMapper = new ObjectMapper()
			.findAndRegisterModules()
			.disable(com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

	public String execute(Map<String, Object> requestData, String usuarioCreacion) {
		// Convertir Map a DTO para campos conocidos
		CreateCasoCompletoDTO dto = objectMapper.convertValue(requestData, CreateCasoCompletoDTO.class);
		// 1. Crear el caso
		String idCaso = UUID.randomUUID().toString();
		Caso caso = crearCaso(dto, idCaso, usuarioCreacion);
		casoRepository.save(caso);

		// 2. Procesar contrapartes
		if (dto.getContrapartes() != null) {
			for (CreateCasoCompletoDTO.ContraparteDTO contraparteDto : dto.getContrapartes()) {
				String idContraparte = buscarOCrearContraparte(contraparteDto, usuarioCreacion);
				crearRelacionContraparteCaso(idCaso, idContraparte, usuarioCreacion);
			}
		}

		// 3. Procesar avalistas
		if (dto.getAvalistas() != null) {
			for (CreateCasoCompletoDTO.AvalistaDTO avalistaDto : dto.getAvalistas()) {
				String idAvalista = buscarOCrearAvalista(avalistaDto, usuarioCreacion);
				crearRelacionAvalistaCaso(idCaso, idAvalista, usuarioCreacion);
			}
		}

		// 4. Procesar contratos
		if (dto.getContratos() != null) {
			for (CreateCasoCompletoDTO.ContratoDTO contratoDto : dto.getContratos()) {
				String idContrato = buscarOCrearContrato(contratoDto, usuarioCreacion);
				crearRelacionContratoCaso(idCaso, idContrato, usuarioCreacion);
			}
		}

		// 5. Crear etapas y campos automáticamente con valores dinámicos
		crearEtapasCampos(idCaso, dto.getIdTipoProceso(), requestData, usuarioCreacion);

		return idCaso;
	}

	private Caso crearCaso(CreateCasoCompletoDTO dto, String idCaso, String usuarioCreacion) {
		Caso caso = new Caso(idCaso, dto.getIdTipoProceso(), dto.getIdAccion(), usuarioCreacion);

		caso.setGrupo(dto.getGrupo());
		caso.setJurisdiccion(dto.getJurisdiccion());
		caso.setIdAbogadoExterno(dto.getIdAbogadoExterno());
		caso.setDescripcionActivo(dto.getDescripcionActivo());
		caso.setFechaRadicacionInterna(dto.getFechaRadicacionInterna());
		caso.setFechaEnvioAbogadoExterno(dto.getFechaEnvioAbogadoExterno());
		caso.setValorPretensiones(dto.getValPretensiones());
		caso.setValorProvision(dto.getValProvision());
		caso.setValorContingencia(dto.getValContingencia());
		caso.setCastigado(dto.getCastigado() != null ? dto.getCastigado() : "N");
		caso.setCalificacionRiesgo(dto.getCalificacionRiesgo());
		caso.setIndice(dto.getIndice());
		caso.setIdCiudad(dto.getIdCiudad());
		caso.setObservaciones(dto.getObservaciones());
		caso.setEstadoInventario(dto.getEstadoInventario());
		caso.setFechaEstadoProceso(dto.getFechaEstadoProceso());
		caso.setFechaAdmisionConcursal(dto.getFechaAdmisionConcursal());
		caso.setEntidadEncargada(dto.getEntidadEncargada());
		caso.setNumeroExpediente(dto.getNumeroExpediente());
		caso.setValorCertificacionCartera(dto.getValorCertificacionCartera());
		caso.setJuzgadoInicial(dto.getJuzgadoInicial());
		caso.setJuzgadoActual(dto.getJuzgadoActual());
		caso.setNumeroProceso(dto.getNumeroProceso());
		caso.setEstadoRama(dto.getEstadoRama());
		caso.setNumeroEkogui(dto.getNumeroEkogui());
		caso.setFechaMandamientoAdmision(dto.getFechaMandamientoAdmision());
		caso.setFechaPresentacionDemanda(dto.getFechaPresentacionDemanda());
		caso.setAbogadoInterno(dto.getAbogadoInterno());
		caso.setBorrador(dto.getBorrador() != null ? dto.getBorrador() : "S");

		return caso;
	}

	private String buscarOCrearContraparte(CreateCasoCompletoDTO.ContraparteDTO dto, String usuarioCreacion) {
		// Buscar por tipo y número de identificación
		return contraparteRepository
				.findByTipoIdentificacionAndNumIdentificacion(dto.getTipoIdentificacion(), dto.getNumIdentificacion())
				.map(Contraparte::getIdContraparte).orElseGet(() -> {
					// No existe, crear nueva
					String id = UUID.randomUUID().toString();
					Contraparte contraparte = new Contraparte(id, dto.getTipoIdentificacion(),
							dto.getNumIdentificacion(), usuarioCreacion);
					contraparte.setNombreCompleto(dto.getNombreCompleto());
					contraparte.setRazonSocial(dto.getRazonSocial());
					contraparteRepository.save(contraparte);
					return id;
				});
	}

	private String buscarOCrearAvalista(CreateCasoCompletoDTO.AvalistaDTO dto, String usuarioCreacion) {
		return avalistaRepository
				.findByTipoIdentificacionAndNumIdentificacion(dto.getTipoIdentificacion(), dto.getNumIdentificacion())
				.map(Avalista::getIdAvalista).orElseGet(() -> {
					String id = UUID.randomUUID().toString();
					Avalista avalista = new Avalista(id, dto.getTipoIdentificacion(), dto.getNumIdentificacion(),
							usuarioCreacion);
					avalista.setNombreCompleto(dto.getNombreCompleto());
					avalistaRepository.save(avalista);
					return id;
				});
	}

	private String buscarOCrearContrato(CreateCasoCompletoDTO.ContratoDTO dto, String usuarioCreacion) {
		return contratoRepository.findByNumContrato(dto.getNumContrato()).map(Contrato::getIdContrato).orElseGet(() -> {
			String id = UUID.randomUUID().toString();
			Contrato contrato = new Contrato(id, dto.getClaseContrato(), dto.getNumContrato(), usuarioCreacion);
			contratoRepository.save(contrato);
			return id;
		});
	}

	private void crearRelacionContraparteCaso(String idCaso, String idContraparte, String usuarioCreacion) {
		String id = UUID.randomUUID().toString();
		ContraparteCaso relacion = new ContraparteCaso(id, idContraparte, idCaso, usuarioCreacion);
		contraparteCasoRepository.save(relacion);
	}

	private void crearRelacionAvalistaCaso(String idCaso, String idAvalista, String usuarioCreacion) {
		String id = UUID.randomUUID().toString();
		AvalistaCaso relacion = new AvalistaCaso(id, idAvalista, idCaso, usuarioCreacion);
		avalistaCasoRepository.save(relacion);
	}

	private void crearRelacionContratoCaso(String idCaso, String idContrato, String usuarioCreacion) {
		String id = UUID.randomUUID().toString();
		ContratoCaso relacion = new ContratoCaso(id, idContrato, idCaso, usuarioCreacion);
		contratoCasoRepository.save(relacion);
	}

	private void crearEtapasCampos(String idCaso, String idTipoProceso, Map<String, Object> requestData, String usuarioCreacion) {
		// Lógica copiada de CreateEtapasCamposCasoUseCase
		Caso caso = casoRepository.findById(idCaso)
			.orElseThrow(() -> new RuntimeException("Caso no encontrado"));
		
		LocalDate fechaBase = caso.getFechaEnvioAbogadoExterno();
		if (fechaBase == null) {
			fechaBase = LocalDate.now();
		}
		
		List<EtapaTipoProceso> etapasTipoProceso = etapaTipoProcesoRepository.findByIdTipoProcesoAndActivo(idTipoProceso, "S");
		etapasTipoProceso.sort(java.util.Comparator.comparing(EtapaTipoProceso::getOrden));
		
		LocalDate fechaInicioActual = fechaBase;
		
		for (EtapaTipoProceso etapaTipoProceso : etapasTipoProceso) {
			String idEtapaCaso = UUID.randomUUID().toString();
			EtapaCaso etapaCaso = new EtapaCaso(idEtapaCaso, etapaTipoProceso.getIdEtapasTipoProceso(), idCaso, usuarioCreacion);
			etapaCaso.setEstado("PENDIENTE");
			etapaCaso.setFechaInicio(fechaInicioActual);
			
			Integer duracionDias = etapaTipoProceso.getDuracionDias();
			if (duracionDias == null) {
				duracionDias = 0;
			}
			LocalDate fechaVencimiento = fechaInicioActual.plusDays(duracionDias);
			etapaCaso.setFechaVencimiento(fechaVencimiento);
			
			etapaCasoRepository.save(etapaCaso);
			
			List<CampoEtapa> camposEtapa = campoEtapaRepository.findByIdEtapasTipoProcesoAndActivo(etapaTipoProceso.getIdEtapasTipoProceso(), "S");
			
			for (CampoEtapa campoEtapa : camposEtapa) {
				String idValorCampo = UUID.randomUUID().toString();
				ValorCampoEtapa valorCampo = new ValorCampoEtapa(idValorCampo, idCaso, campoEtapa.getIdCampoEtapa(), usuarioCreacion);
				
				// Verificar si hay valor dinámico para este campo
				Campo campo = campoRepository.findById(campoEtapa.getIdCampo()).orElse(null);
				if (campo != null && campo.getCampoJson() != null) {
					Object valorDinamico = requestData.get(campo.getCampoJson());
					if (valorDinamico != null) {
						valorCampo.setValor(valorDinamico.toString());
					}
				}
				
				valorCampoEtapaRepository.save(valorCampo);
			}
			
			fechaInicioActual = fechaVencimiento;
		}
	}
}