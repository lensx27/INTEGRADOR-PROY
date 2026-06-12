package com.utp.integrador.controllers;

import com.utp.integrador.models.Categoria;
import com.utp.integrador.models.Tarea;
import com.utp.integrador.models.Usuario;
import com.utp.integrador.services.CategoriaService;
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
@RequestMapping("/tareas")
public class TareaController {

    private final TareaService tareaService;
    private final UsuarioService usuarioService;
    private final CategoriaService categoriaService;

    public TareaController(TareaService tareaService, UsuarioService usuarioService, CategoriaService categoriaService) {
        this.tareaService = tareaService;
        this.usuarioService = usuarioService;
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("tareas", tareaService.listar());
        return "tareas/list";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        Tarea tarea = new Tarea();
        tarea.setUsuario(new Usuario());
        tarea.setCategoria(new Categoria());
        model.addAttribute("tarea", tarea);
        cargarCombos(model);
        return "tareas/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("tarea", tareaService.buscarPorId(id));
        cargarCombos(model);
        return "tareas/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Tarea tarea) {
        tareaService.guardar(tarea);
        return "redirect:/tareas";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        tareaService.eliminar(id);
        return "redirect:/tareas";
    }

    private void cargarCombos(Model model) {
        model.addAttribute("usuarios", usuarioService.listar());
        model.addAttribute("categorias", categoriaService.listar());
    }
}
