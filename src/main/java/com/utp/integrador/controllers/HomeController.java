package com.utp.integrador.controllers;

import com.utp.integrador.models.Notificacion;
import com.utp.integrador.models.Recordatorio;
import com.utp.integrador.models.Tarea;
import com.utp.integrador.services.CategoriaService;
import com.utp.integrador.services.HabitoService;
import com.utp.integrador.services.NotificacionService;
import com.utp.integrador.services.RecordatorioService;
import com.utp.integrador.services.TareaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Controller
public class HomeController {

    private final CategoriaService categoriaService;
    private final TareaService tareaService;
    private final HabitoService habitoService;
    private final RecordatorioService recordatorioService;
    private final NotificacionService notificacionService;

    public HomeController(CategoriaService categoriaService, TareaService tareaService,
                          HabitoService habitoService, RecordatorioService recordatorioService,
                          NotificacionService notificacionService) {
        this.categoriaService = categoriaService;
        this.tareaService = tareaService;
        this.habitoService = habitoService;
        this.recordatorioService = recordatorioService;
        this.notificacionService = notificacionService;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        List<Tarea> tareas = tareaService.listar();
        LocalDate hoy = LocalDate.now();
        long pendientes = tareas.stream()
                .filter(tarea -> !"COMPLETADA".equalsIgnoreCase(tarea.getEstadoTarea()))
                .count();
        long completadas = tareas.stream()
                .filter(tarea -> "COMPLETADA".equalsIgnoreCase(tarea.getEstadoTarea()))
                .count();
        long paraHoy = tareas.stream()
                .filter(tarea -> hoy.equals(tarea.getFechaVencimiento()))
                .count();
        long importantes = tareas.stream()
                .filter(tarea -> "ALTA".equalsIgnoreCase(tarea.getPrioridad()))
                .count();
        List<Tarea> tareasHoy = tareas.stream()
                .filter(tarea -> hoy.equals(tarea.getFechaVencimiento())
                        || !"COMPLETADA".equalsIgnoreCase(tarea.getEstadoTarea()))
                .sorted(Comparator.comparing(Tarea::getFechaVencimiento))
                .limit(4)
                .toList();
        List<Recordatorio> proximosRecordatorios = recordatorioService.listar().stream()
                .sorted(Comparator.comparing(Recordatorio::getFechaHora))
                .limit(3)
                .toList();
        List<Notificacion> notasRapidas = notificacionService.listar().stream()
                .limit(3)
                .toList();

        model.addAttribute("totalCategorias", categoriaService.listar().size());
        model.addAttribute("totalTareas", tareaService.listar().size());
        model.addAttribute("totalHabitos", habitoService.listar().size());
        model.addAttribute("totalRecordatorios", recordatorioService.listar().size());
        model.addAttribute("totalNotificaciones", notificacionService.listar().size());
        model.addAttribute("pendientes", pendientes);
        model.addAttribute("completadas", completadas);
        model.addAttribute("paraHoy", paraHoy);
        model.addAttribute("importantes", importantes);
        model.addAttribute("tareasHoy", tareasHoy);
        model.addAttribute("proximosRecordatorios", proximosRecordatorios);
        model.addAttribute("categorias", categoriaService.listar());
        model.addAttribute("habitos", habitoService.listar().stream().limit(3).toList());
        model.addAttribute("notasRapidas", notasRapidas);
        return "index";
    }
}
