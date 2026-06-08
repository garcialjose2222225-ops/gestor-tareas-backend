package com.jean.challenge;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TareaService {

    // Conectamos nuestra interfaz de base de datos
    private final TareaRepository tareaRepository;

    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public List<Tarea> obtenerTareas() {
        // Busca todas las tareas directamente en la tabla de la base de datos
        return tareaRepository.findAll();
    }

    public Tarea crearTarea(Tarea nuevaTarea) {
        // Guarda la nueva tarea en la tabla (el ID se genera solo)
        return tareaRepository.save(nuevaTarea);
    }
}