package com.jean.challenge;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    // Referencia a nuestra capa de servicio
    private final TareaService tareaService;

    // Inyección de dependencias: Spring Boot conecta automáticamente el Service con el Controller
    public TareaController(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    @GetMapping
    public List<Tarea> obtenerTareas() {
        // El controlador ya no busca en una lista, le pide el trabajo al Service
        return tareaService.obtenerTareas();
    }

    @PostMapping
    public Tarea crearTarea(@RequestBody Tarea nuevaTarea) {
        // El controlador le pasa los datos recibidos al Service para que los guarde
        return tareaService.crearTarea(nuevaTarea);
    }
}