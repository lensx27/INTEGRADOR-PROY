package com.utp.integrador.controllers;

import com.utp.integrador.services.AdminService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/admin")
    public String panel(Model model, HttpSession session) {
        Object usuarioLogueado = session.getAttribute("usuarioLogueado");
        if (!(usuarioLogueado instanceof com.utp.integrador.models.Usuario usuario)
                || !"ADMIN".equalsIgnoreCase(usuario.getRol())) {
            return "auth/acceso-denegado";
        }

        model.addAttribute("progresos", adminService.obtenerProgresoUsuarios());
        return "admin/index";
    }
}
