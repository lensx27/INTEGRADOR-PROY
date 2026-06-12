package com.utp.integrador.repositories;

import com.utp.integrador.models.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Long> {
    List<Tarea> findByEstadoTareaIgnoreCase(String estadoTarea);

    long countByUsuario_IdUsuario(Long idUsuario);

    long countByUsuario_IdUsuarioAndEstadoTareaIgnoreCase(Long idUsuario, String estadoTarea);
}
