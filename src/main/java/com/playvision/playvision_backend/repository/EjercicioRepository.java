package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.Ejercicio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EjercicioRepository extends JpaRepository<Ejercicio, Long> {
    List<Ejercicio> findByEntrenadorId(Long entrenadorId);
}
