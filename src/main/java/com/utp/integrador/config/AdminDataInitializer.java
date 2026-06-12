package com.utp.integrador.config;

import com.utp.integrador.models.Usuario;
import com.utp.integrador.repositories.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AdminDataInitializer implements CommandLineRunner {

    private static final String ADMIN_CORREO = "admin@taskflow.com";

    private final UsuarioRepository usuarioRepository;

    public AdminDataInitializer(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public void run(String... args) {
        usuarioRepository.findByCorreo(ADMIN_CORREO).ifPresentOrElse(
                this::actualizarAdminExistente,
                this::crearAdminInicial
        );
    }

    private void actualizarAdminExistente(Usuario usuario) {
        usuario.setRol("ADMIN");
        usuario.setEstadoUsuario("ACTIVO");
        if (usuario.getFechaRegistro() == null) {
            usuario.setFechaRegistro(LocalDateTime.now());
        }
        usuarioRepository.save(usuario);
    }

    private void crearAdminInicial() {
        Usuario admin = Usuario.builder()
                .nombres("Administrador")
                .apellidos("TaskFlow")
                .correo(ADMIN_CORREO)
                .contrasena("admin123")
                .fechaRegistro(LocalDateTime.now())
                .estadoUsuario("ACTIVO")
                .rol("ADMIN")
                .build();
        usuarioRepository.save(admin);
    }
}
