package com.utp.integrador.controllers;

import com.utp.integrador.models.Recordatorio;
import com.utp.integrador.models.Tarea;
import com.utp.integrador.models.Usuario;
import com.utp.integrador.services.RecordatorioService;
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
@RequestMapping("/recordatorios")
public class RecordatorioController {

    private final RecordatorioService recordatorioService;
    private final UsuarioService usuarioService;
    private final TareaService tareaService;

    public RecordatorioController(RecordatorioService recordatorioService, UsuarioService usuarioService, TareaService tareaService) {
        this.recordatorioService = recordatorioService;
        this.usuarioService = usuarioService;
        this.tareaService = tareaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("recordatorios", recordatorioService.listar());
        return "recordatorios/list";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        Recordatorio recordatorio = new Recordatorio();
        recordatorio.setUsuario(new Usuario());
        recordatorio.setTarea(new Tarea());
        model.addAttribute("recordatorio", recordatorio);
        cargarCombos(model);
        return "recordatorios/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("recordatorio", recordatorioService.buscarPorId(id));
        cargarCombos(model);
        return "recordatorios/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Recordatorio recordatorio) {
        recordatorioService.guardar(recordatorio);
        return "redirect:/recordatorios";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        recordatorioService.eliminar(id);
        return "redirect:/recordatorios";
    }

    private void cargarCombos(Model model) {
        model.addAttribute("usuarios", usuarioService.listar());
        model.addAttribute("tareas", tareaService.listar());
    }
}
