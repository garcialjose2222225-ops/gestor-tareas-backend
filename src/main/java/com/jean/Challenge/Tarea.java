package com.jean.challenge;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Tarea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private boolean completada;

    // Constructor vacío (Requerido por Spring Boot y la Base de Datos)
    public Tarea() {
    }

    // Constructor para inicializar el objeto al crearlo
    public Tarea(Long id, String titulo) {
        this.id = id;
        this.titulo = titulo;
        this.completada = false;
    }

    // Getters
    public Long getId() {
        return id;
    }
    public String getTitulo() {
        return titulo;
    }
    public boolean isCompletada() {
        return completada;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public void setCompletada(boolean completada) {
        this.completada = completada;
    }
}