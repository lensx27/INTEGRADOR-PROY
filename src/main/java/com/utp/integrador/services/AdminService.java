package com.utp.integrador.services;

import com.utp.integrador.dto.UsuarioProgreso;
import com.utp.integrador.models.Usuario;
import com.utp.integrador.repositories.HabitoRepository;
import com.utp.integrador.repositories.TareaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    private final UsuarioService usuarioService;
    private final TareaRepository tareaRepository;
    private final HabitoRepository habitoRepository;

    public AdminService(UsuarioService usuarioService, TareaRepository tareaRepository, HabitoRepository habitoRepository) {
        this.usuarioService = usuarioService;
        this.tareaRepository = tareaRepository;
        this.habitoRepository = habitoRepository;
    }

    public List<UsuarioProgreso> obtenerProgresoUsuarios() {
        return usuarioService.listar().stream()
                .map(this::crearProgreso)
                .toList();
    }

    private UsuarioProgreso crearProgreso(Usuario usuario) {
        long totalTareas = tareaRepository.countByUsuario_IdUsuario(usuario.getIdUsuario());
        long tareasCompletadas = tareaRepository.countByUsuario_IdUsuarioAndEstadoTareaIgnoreCase(usuario.getIdUsuario(), "COMPLETADA");
        long totalHabitos = habitoRepository.countByUsuario_IdUsuario(usuario.getIdUsuario());
        int porcentaje = totalTareas == 0 ? 0 : Math.round((tareasCompletadas * 100f) / totalTareas);
        return new UsuarioProgreso(usuario, totalTareas, tareasCompletadas, totalHabitos, porcentaje);
    }
}
