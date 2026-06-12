package com.utp.integrador.services;

import com.utp.integrador.models.Notificacion;
import com.utp.integrador.repositories.NotificacionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificacionService {

    private final NotificacionRepository notificacionRepository;

    public NotificacionService(NotificacionRepository notificacionRepository) {
        this.notificacionRepository = notificacionRepository;
    }

    public List<Notificacion> listar() {
        return notificacionRepository.findAll();
    }

    public Notificacion buscarPorId(Long id) {
        return notificacionRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Notificacion no encontrada"));
    }

    public Notificacion guardar(Notificacion notificacion) {
        if (notificacion.getFechaEnvio() == null) {
            notificacion.setFechaEnvio(LocalDateTime.now());
        }
        if (notificacion.getTarea() != null && notificacion.getTarea().getIdTarea() == null) {
            notificacion.setTarea(null);
        }
        return notificacionRepository.save(notificacion);
    }

    public void eliminar(Long id) {
        notificacionRepository.deleteById(id);
    }
}
