package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.SesionEntrenamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SesionEntrenamientoRepository extends JpaRepository<SesionEntrenamiento, Long> {
    List<SesionEntrenamiento> findByEntrenadorIdOrderByFechaDesc(Long entrenadorId);
}
