package com.jean.challenge;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TareaRepository extends JpaRepository<Tarea, Long> {
    // Al extender JpaRepository, Spring Boot nos regala automáticamente
    // métodos como save(), findAll(), deleteById(), etc.
}