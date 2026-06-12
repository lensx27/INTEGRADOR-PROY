package com.utp.integrador.controllers;

import com.utp.integrador.models.Notificacion;
import com.utp.integrador.models.Tarea;
import com.utp.integrador.models.Usuario;
import com.utp.integrador.services.NotificacionService;
import com.utp.integrador.services.TareaService;
import com.utp.integrador.services.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/notificaciones")
public class NotificacionController {

    private final NotificacionService notificacionService;
    private final UsuarioService usuarioService;
    private final TareaService tareaService;

    public NotificacionController(NotificacionService notificacionService, UsuarioService usuarioService, TareaService tareaService) {
        this.notificacionService = notificacionService;
        this.usuarioService = usuarioService;
        this.tareaService = tareaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("notificaciones", notificacionService.listar());
        return "notificaciones/list";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        Notificacion notificacion = new Notificacion();
        notificacion.setUsuario(new Usuario());
        notificacion.setTarea(new Tarea());
        model.addAttribute("notificacion", notificacion);
        cargarCombos(model);
        return "notificaciones/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("notificacion", notificacionService.buscarPorId(id));
        cargarCombos(model);
        return "notificaciones/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Notificacion notificacion) {
        notificacionService.guardar(notificacion);
        return "redirect:/notificaciones";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        notificacionService.eliminar(id);
        return "redirect:/notificaciones";
    }

    private void cargarCombos(Model model) {
        model.addAttribute("usuarios", usuarioService.listar());
        model.addAttribute("tareas", tareaService.listar());
    }
}
