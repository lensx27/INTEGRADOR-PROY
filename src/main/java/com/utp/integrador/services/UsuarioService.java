package com.utp.integrador.services;

import com.utp.integrador.models.Usuario;
import com.utp.integrador.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
    }

    public Optional<Usuario> autenticar(String correo, String contrasena) {
        return usuarioRepository.findByCorreo(correo)
                .filter(usuario -> usuario.getContrasena().equals(contrasena))
                .filter(usuario -> !"INACTIVO".equalsIgnoreCase(usuario.getEstadoUsuario()));
    }

    public Usuario guardar(Usuario usuario) {
        if (usuario.getFechaRegistro() == null) {
            usuario.setFechaRegistro(LocalDateTime.now());
        }
        if (usuario.getEstadoUsuario() == null || usuario.getEstadoUsuario().isBlank()) {
            usuario.setEstadoUsuario("ACTIVO");
        }
        if (usuario.getRol() == null || usuario.getRol().isBlank()) {
            usuario.setRol("USUARIO");
        }
        return usuarioRepository.save(usuario);
    }

    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }
}
