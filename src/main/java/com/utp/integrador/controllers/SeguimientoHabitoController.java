package com.utp.integrador.controllers;

import com.utp.integrador.models.Habito;
import com.utp.integrador.models.SeguimientoHabito;
import com.utp.integrador.services.HabitoService;
import com.utp.integrador.services.SeguimientoHabitoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/seguimientos")
public class SeguimientoHabitoController {

    private final SeguimientoHabitoService seguimientoHabitoService;
    private final HabitoService habitoService;

    public SeguimientoHabitoController(SeguimientoHabitoService seguimientoHabitoService, HabitoService habitoService) {
        this.seguimientoHabitoService = seguimientoHabitoService;
        this.habitoService = habitoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("seguimientos", seguimientoHabitoService.listar());
        return "seguimientos/list";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        SeguimientoHabito seguimiento = new SeguimientoHabito();
        seguimiento.setHabito(new Habito());
        model.addAttribute("seguimiento", seguimiento);
        model.addAttribute("habitos", habitoService.listar());
        return "seguimientos/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("seguimiento", seguimientoHabitoService.buscarPorId(id));
        model.addAttribute("habitos", habitoService.listar());
        return "seguimientos/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute SeguimientoHabito seguimiento) {
        seguimientoHabitoService.guardar(seguimiento);
        return "redirect:/seguimientos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        seguimientoHabitoService.eliminar(id);
        return "redirect:/seguimientos";
    }
}
