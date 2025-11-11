package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.AbogadoExternoDTO;
import com.bancoldex.abogadosexternos.domain.entities.AbogadoExterno;
import com.bancoldex.abogadosexternos.domain.repositories.AbogadoExternoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Caso de uso para obtener AbogadoExterno.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
public class GetAbogadoExternoUseCase {

    private final AbogadoExternoRepository repository;
    private final EntityManager entityManager;

    @Autowired
    public GetAbogadoExternoUseCase(AbogadoExternoRepository repository, EntityManager entityManager) {
        this.repository = repository;
        this.entityManager = entityManager;
    }

    public Optional<AbogadoExternoDTO> findById(String id) {
        return repository.findById(id).map(this::convertToDTO);
    }

    public List<AbogadoExternoDTO> findAll() {
        return repository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @SuppressWarnings("unchecked")
    public Page<AbogadoExternoDTO> findAll(Pageable pageable) {
        String sql = """
            SELECT 
                ae.id_abogado_externo,
                ae.tipo_identificacion,
                ae.num_identificacion,
                ae.id_usuario,
                ae.genero,
                ae.num_tarjeta_profesional,
                ae.id_ciudad,
                ae.telefono,
                ae.direccion,
                ae.id_empresa_asesora,
                COALESCE(u.nombres || ' ' || u.apellidos, ae.num_identificacion) as nombre_completo,
                COALESCE(ea.razon_social, ea.nombre_completo, 'Sin empresa') as nombre_empresa,
                ae.fec_creacion,
                ae.usuario_creacion,
                ae.fec_modificacion,
                ae.usuario_modificacion,
                ae.activo
            FROM abogados_externos ae
            LEFT JOIN usuarios u ON ae.id_usuario = u.id_usuario
            LEFT JOIN empresas_asesoras ea ON ae.id_empresa_asesora = ea.id_empresa_asesora
            WHERE ae.activo = 'S'
            ORDER BY COALESCE(u.nombres || ' ' || u.apellidos, ae.num_identificacion)
            OFFSET :offset ROWS FETCH NEXT :limit ROWS ONLY
            """;
        
        jakarta.persistence.Query query = entityManager.createNativeQuery(sql);
        query.setParameter("offset", pageable.getOffset());
        query.setParameter("limit", pageable.getPageSize());
        
        List<Object[]> results = query.getResultList();
        List<AbogadoExternoDTO> dtos = results.stream()
                .map(this::convertEnriquecidoToDTO)
                .collect(Collectors.toList());
        
        long total = repository.count();
        return new PageImpl<>(dtos, pageable, total);
    }

    public List<AbogadoExternoDTO> findActivos() {
        return repository.findByActivo("S").stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<AbogadoExternoDTO> findByNumIdentificacion(String numIdentificacion) {
        return repository.findByNumIdentificacion(numIdentificacion).map(this::convertToDTO);
    }

    public Optional<AbogadoExternoDTO> findByNumTarjetaProfesional(String numTarjetaProfesional) {
        return repository.findByNumTarjetaProfesional(numTarjetaProfesional).map(this::convertToDTO);
    }

    public Optional<AbogadoExternoDTO> findByIdUsuario(String idUsuario) {
        return repository.findByIdUsuario(idUsuario).map(this::convertToDTO);
    }

    private AbogadoExternoDTO convertToDTO(AbogadoExterno abogado) {
        AbogadoExternoDTO dto = new AbogadoExternoDTO();
        dto.setIdAbogadoExterno(abogado.getIdAbogadoExterno());
        dto.setTipoIdentificacion(abogado.getTipoIdentificacion());
        dto.setNumIdentificacion(abogado.getNumIdentificacion());
        dto.setIdUsuario(abogado.getIdUsuario());
        dto.setGenero(abogado.getGenero());
        dto.setNumTarjetaProfesional(abogado.getNumTarjetaProfesional());
        dto.setIdCiudad(abogado.getIdCiudad());
        dto.setTelefono(abogado.getTelefono());
        dto.setDireccion(abogado.getDireccion());
        dto.setIdEmpresaAsesora(abogado.getIdEmpresaAsesora());
        dto.setFecCreacion(abogado.getFecCreacion());
        dto.setUsuarioCreacion(abogado.getUsuarioCreacion());
        dto.setFecModificacion(abogado.getFecModificacion());
        dto.setUsuarioModificacion(abogado.getUsuarioModificacion());
        dto.setActivo(abogado.getActivo());
        return dto;
    }
    
    private AbogadoExternoDTO convertEnriquecidoToDTO(Object[] row) {
        AbogadoExternoDTO dto = new AbogadoExternoDTO();
        dto.setIdAbogadoExterno(toString(row[0]));
        dto.setTipoIdentificacion(toString(row[1]));
        dto.setNumIdentificacion(toString(row[2]));
        dto.setIdUsuario(toString(row[3]));
        dto.setGenero(toString(row[4]));
        dto.setNumTarjetaProfesional(toString(row[5]));
        dto.setIdCiudad(toString(row[6]));
        dto.setTelefono(toString(row[7]));
        dto.setDireccion(toString(row[8]));
        dto.setIdEmpresaAsesora(toString(row[9]));
        dto.setNombreCompleto(toString(row[10]));
        dto.setNombreEmpresa(toString(row[11]));
        dto.setFecCreacion(toLocalDate(row[12]));
        dto.setUsuarioCreacion(toString(row[13]));
        dto.setFecModificacion(toLocalDate(row[14]));
        dto.setUsuarioModificacion(toString(row[15]));
        dto.setActivo(toString(row[16]));
        return dto;
    }
    
    private String toString(Object obj) {
        return obj != null ? obj.toString() : null;
    }
    
    private java.time.LocalDate toLocalDate(Object obj) {
        if (obj == null) return null;
        if (obj instanceof java.sql.Date) {
            return ((java.sql.Date) obj).toLocalDate();
        }
        if (obj instanceof java.sql.Timestamp) {
            return ((java.sql.Timestamp) obj).toLocalDateTime().toLocalDate();
        }
        return null;
    }
}