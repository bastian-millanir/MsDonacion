package com.donaton.msnotificaciones.service;

import com.donaton.msnotificaciones.model.DonacionEvent;
import com.donaton.msnotificaciones.model.Notificacion;
import com.donaton.msnotificaciones.repository.NotificacionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class NotificacionService {

    private final NotificacionRepository notificacionRepository;

    public void procesarAlerta(DonacionEvent event) {
        String mensaje = String.format(
                "Nueva donación: %d unidades de %s en %s",
                event.getCantidad(), event.getTipoDonacion(), event.getCentroAcopio()
        );
        Notificacion guardada = notificacionRepository.save(new Notificacion(mensaje));
        log.info("Notificación registrada (id={}): {}", guardada.getId(), mensaje);
    }

    public List<Notificacion> obtenerNotificaciones() {
        return notificacionRepository.findAll();
    }

    public void eliminarNotificacion(Long id) {
        notificacionRepository.deleteById(id);
    }
}