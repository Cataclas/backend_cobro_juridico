package com.bancoldex.abogadosexternos.infrastructure.config;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.bancoldex.abogadosexternos.domain.entities.AuditoriaAplicacion;
import com.bancoldex.abogadosexternos.infrastructure.persistence.AuditoriaRepositoryAdapter;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class AuditoriaInterceptor implements HandlerInterceptor {

	@Autowired
	private AuditoriaRepositoryAdapter auditoriaRepository;

	@Autowired
	private ObjectMapper objectMapper;

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
		AuditoriaAplicacion auditoria = new AuditoriaAplicacion(request.getRequestURI(), request.getMethod(),
				obtenerIdUsuario(request), obtenerIpCliente(request), extraerAccion(request.getRequestURI()),
				obtenerModulo(request));

		auditoria.setIdAuditoria(UUID.randomUUID().toString());

		request.setAttribute("auditoria", auditoria);
		return true;
	}

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
			Exception ex) {
		AuditoriaAplicacion auditoria = (AuditoriaAplicacion) request.getAttribute("auditoria");
		if (auditoria != null) {
			auditoria.finalizar(response.getStatus());
			if (ex != null) {
				String mensaje = ex.getMessage();
				auditoria.setMensajeError(mensaje != null && mensaje.length() > 500 ? mensaje.substring(0, 500) : mensaje);
				auditoria.setExitoso("N");
			}
			auditoriaRepository.save(auditoria);
		}
	}

	private String obtenerIdUsuario(HttpServletRequest request) {
		String idUsuario = request.getHeader("X-Id-Usuario");
		return idUsuario != null ? idUsuario : "ANONIMO";
	}

	private String obtenerModulo(HttpServletRequest request) {
		String modulo = request.getHeader("X-Modulo");
		return modulo != null ? modulo : "GESTION_COBRO_JUDICIAL";
	}

	private String obtenerIpCliente(HttpServletRequest request) {
		String ip = request.getHeader("X-Forwarded-For");
		if (ip == null)
			ip = request.getHeader("X-Real-IP");
		if (ip == null)
			ip = request.getRemoteAddr();
		return ip;
	}

	private String extraerAccion(String uri) {
		String[] partes = uri.split("/");
		return partes.length > 1 ? partes[partes.length - 1].toUpperCase() : "UNKNOWN";
	}
}