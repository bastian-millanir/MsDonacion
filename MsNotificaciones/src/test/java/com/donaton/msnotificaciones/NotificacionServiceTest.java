package com.donaton.msnotificaciones;

import com.donaton.msnotificaciones.model.DonacionEvent;
import com.donaton.msnotificaciones.model.Notificacion;
import com.donaton.msnotificaciones.repository.NotificacionRepository;
import com.donaton.msnotificaciones.service.NotificacionService;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class NotificacionServiceTest {

    private final NotificacionRepository repository = mock(NotificacionRepository.class);
    private final NotificacionService service = new NotificacionService(repository);

    @Test
    void debeGuardarNotificacionAlProcesarAlerta() {
        DonacionEvent event = new DonacionEvent(1L, "ropa", 5, "Centro Norte", LocalDate.now());
        when(repository.save(any(Notificacion.class)))
                .thenAnswer(inv -> inv.getArgument(0));
        when(repository.findAll())
                .thenReturn(List.of(new Notificacion(1L, "Nueva donación: 5 unidades de ropa en Centro Norte")));

        service.procesarAlerta(event);

        assertFalse(service.obtenerNotificaciones().isEmpty());
    }

    @Test
    void debeMostrarMensajeFormateadoCorrectamente() {
        DonacionEvent event = new DonacionEvent(2L, "alimento", 20, "Centro Sur", LocalDate.now());
        when(repository.save(any(Notificacion.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        service.procesarAlerta(event);

        ArgumentCaptor<Notificacion> captor = ArgumentCaptor.forClass(Notificacion.class);
        verify(repository).save(captor.capture());
        assertEquals("Nueva donación: 20 unidades de alimento en Centro Sur",
                captor.getValue().getMensaje());
    }
}