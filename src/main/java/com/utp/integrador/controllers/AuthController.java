package com.utp.integrador.controllers;

import com.utp.integrador.dto.LoginForm;
import com.utp.integrador.dto.RegistroForm;
import com.utp.integrador.models.Usuario;
import com.utp.integrador.services.UsuarioService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("loginForm", new LoginForm());
        return "auth/login";
    }

    @PostMapping("/login")
    public String iniciarSesion(@Valid @ModelAttribute LoginForm loginForm, BindingResult bindingResult,
                                HttpSession session, Model model) {
        if (bindingResult.hasErrors()) {
            return "auth/login";
        }

        return usuarioService.autenticar(loginForm.getCorreo(), loginForm.getContrasena())
                .map(usuario -> {
                    session.setAttribute("usuarioLogueado", usuario);
                    return "redirect:/";
                })
                .orElseGet(() -> {
                    model.addAttribute("error", "Correo o contrasena incorrectos");
                    return "auth/login";
                });
    }

    @GetMapping("/registro")
    public String registro(Model model) {
        model.addAttribute("registroForm", new RegistroForm());
        return "auth/registro";
    }

    @PostMapping("/registro")
    public String registrar(@Valid @ModelAttribute RegistroForm registroForm, BindingResult bindingResult, HttpSession session) {
        if (bindingResult.hasErrors()) {
            return "auth/registro";
        }

        Usuario usuario = Usuario.builder()
                .nombres(registroForm.getNombres())
                .apellidos(registroForm.getApellidos())
                .correo(registroForm.getCorreo())
                .contrasena(registroForm.getContrasena())
                .estadoUsuario("ACTIVO")
                .rol("USUARIO")
                .build();
        Usuario usuarioGuardado = usuarioService.guardar(usuario);
        session.setAttribute("usuarioLogueado", usuarioGuardado);
        return "redirect:/";
    }

    @PostMapping("/logout")
    public String cerrarSesion(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
