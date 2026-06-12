package com.utp.integrador.controllers;

import com.utp.integrador.models.Habito;
import com.utp.integrador.models.Usuario;
import com.utp.integrador.services.HabitoService;
import com.utp.integrador.services.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/habitos")
public class HabitoController {

    private final HabitoService habitoService;
    private final UsuarioService usuarioService;

    public HabitoController(HabitoService habitoService, UsuarioService usuarioService) {
        this.habitoService = habitoService;
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("habitos", habitoService.listar());
        return "habitos/list";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        Habito habito = new Habito();
        habito.setUsuario(new Usuario());
        model.addAttribute("habito", habito);
        model.addAttribute("usuarios", usuarioService.listar());
        return "habitos/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("habito", habitoService.buscarPorId(id));
        model.addAttribute("usuarios", usuarioService.listar());
        return "habitos/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Habito habito) {
        habitoService.guardar(habito);
        return "redirect:/habitos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        habitoService.eliminar(id);
        return "redirect:/habitos";
    }
}
