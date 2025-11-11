package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.Caso;
import com.bancoldex.abogadosexternos.domain.repositories.CasoRepository;
import com.bancoldex.abogadosexternos.infrastructure.clients.EmailServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificarAbogadoExternoUseCase {

    @Autowired
    private CasoRepository casoRepository;
    
    @Autowired
    private EmailServiceClient emailServiceClient;

    public void execute(String idCaso, String emailAbogado, String nombreAbogado) {
        if (emailAbogado == null || emailAbogado.isEmpty()) {
            return;
        }
        
        Caso caso = casoRepository.findById(idCaso)
            .orElseThrow(() -> new RuntimeException("Caso no encontrado"));
            
        // Solo enviar si no es borrador
        if (!"N".equals(caso.getBorrador())) {
            return;
        }
        
        // Enviar correo usando service-email
        String numeroCaso = String.format("caso-%06d", caso.getNumCaso());
        boolean enviado = emailServiceClient.enviarNotificacionCaso(emailAbogado, numeroCaso, nombreAbogado);
        
        if (enviado) {
            System.out.println("Correo enviado exitosamente a: " + emailAbogado + " para caso: " + numeroCaso);
        } else {
            System.err.println("Error enviando correo a: " + emailAbogado + " para caso: " + numeroCaso);
        }
    }
}