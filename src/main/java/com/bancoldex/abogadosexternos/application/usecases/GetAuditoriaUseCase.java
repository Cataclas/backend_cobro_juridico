package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.AuditoriaDTO;
import com.bancoldex.abogadosexternos.domain.entities.AuditoriaAplicacion;
import com.bancoldex.abogadosexternos.domain.repositories.AuditoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import jakarta.persistence.criteria.Predicate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class GetAuditoriaUseCase {

    @Autowired
    private AuditoriaRepository auditoriaRepository;

    public Optional<AuditoriaDTO> findById(String id) {
        return auditoriaRepository.findById(id)
                .map(this::convertToDTO);
    }

    public Page<AuditoriaDTO> findAll(Pageable pageable) {
        return auditoriaRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    public List<AuditoriaDTO> findByUsuario(String idUsuario) {
        return auditoriaRepository.findByIdUsuario(idUsuario)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<AuditoriaDTO> findByModulo(String modulo) {
        return auditoriaRepository.findByModulo(modulo)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<AuditoriaDTO> findAllWithFilters(Pageable pageable, String usuario, String modulo, String accion, String fechaDesde, String fechaHasta) {
        Specification<AuditoriaAplicacion> spec = (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            
            if (usuario != null && !usuario.trim().isEmpty()) {
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("idUsuario")), 
                    "%" + usuario.toLowerCase() + "%"));
            }
            
            if (modulo != null && !modulo.trim().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("modulo"), modulo));
            }
            
            if (accion != null && !accion.trim().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("accion"), accion));
            }
            
            if (fechaDesde != null && !fechaDesde.trim().isEmpty()) {
                LocalDateTime fechaDesdeDateTime = LocalDateTime.parse(fechaDesde + "T00:00:00");
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("fecInicio"), fechaDesdeDateTime));
            }
            
            if (fechaHasta != null && !fechaHasta.trim().isEmpty()) {
                LocalDateTime fechaHastaDateTime = LocalDateTime.parse(fechaHasta + "T23:59:59");
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("fecInicio"), fechaHastaDateTime));
            }
            
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
        
        return auditoriaRepository.findAll(spec, pageable).map(this::convertToDTO);
    }

    public Map<String, Object> getEstadisticas(String fechaDesde, String fechaHasta) {
        Map<String, Object> estadisticas = new HashMap<>();
        
        // Filtros de fecha
        LocalDateTime fechaDesdeDateTime = null;
        LocalDateTime fechaHastaDateTime = null;
        
        if (fechaDesde != null && !fechaDesde.trim().isEmpty()) {
            fechaDesdeDateTime = LocalDateTime.parse(fechaDesde + "T00:00:00");
        }
        
        if (fechaHasta != null && !fechaHasta.trim().isEmpty()) {
            fechaHastaDateTime = LocalDateTime.parse(fechaHasta + "T23:59:59");
        }
        
        // Total de peticiones
        long totalPeticiones = auditoriaRepository.count();
        estadisticas.put("totalPeticiones", totalPeticiones);
        
        // Peticiones exitosas vs fallidas
        long peticionesExitosas = auditoriaRepository.countByExitoso("S");
        long peticionesFallidas = auditoriaRepository.countByExitoso("N");
        estadisticas.put("peticionesExitosas", peticionesExitosas);
        estadisticas.put("peticionesFallidas", peticionesFallidas);
        
        // Porcentaje de éxito
        double porcentajeExito = totalPeticiones > 0 ? (peticionesExitosas * 100.0) / totalPeticiones : 0;
        estadisticas.put("porcentajeExito", Math.round(porcentajeExito * 100.0) / 100.0);
        
        // Top módulos más utilizados
        List<Object[]> topModulos = auditoriaRepository.findTopModulos();
        Map<String, Long> modulosStats = new HashMap<>();
        for (Object[] row : topModulos) {
            modulosStats.put((String) row[0], (Long) row[1]);
        }
        estadisticas.put("topModulos", modulosStats);
        
        // Top acciones más utilizadas
        List<Object[]> topAcciones = auditoriaRepository.findTopAcciones();
        Map<String, Long> accionesStats = new HashMap<>();
        for (Object[] row : topAcciones) {
            accionesStats.put((String) row[0], (Long) row[1]);
        }
        estadisticas.put("topAcciones", accionesStats);
        
        // Tiempo promedio de ejecución
        Double tiempoPromedio = auditoriaRepository.findAverageExecutionTime();
        estadisticas.put("tiempoPromedioMs", tiempoPromedio != null ? Math.round(tiempoPromedio * 100.0) / 100.0 : 0);
        
        return estadisticas;
    }

    private AuditoriaDTO convertToDTO(AuditoriaAplicacion entity) {
        AuditoriaDTO dto = new AuditoriaDTO();
        dto.setIdAuditoria(entity.getIdAuditoria());
        dto.setEndpoint(entity.getEndpoint());
        dto.setMetodoHttp(entity.getMetodoHttp());
        dto.setIdUsuario(entity.getIdUsuario());
        dto.setIpUsuario(entity.getIpUsuario());
        dto.setFecInicio(entity.getFecInicio());
        dto.setTiempoEjecucionMs(entity.getTiempoEjecucionMs());
        dto.setEstadoRespuesta(entity.getEstadoRespuesta());
        dto.setExitoso(entity.getExitoso());
        dto.setMensajeError(entity.getMensajeError());
        dto.setModulo(entity.getModulo());
        dto.setAccion(entity.getAccion());
        return dto;
    }
}