package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.Reporte;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReporteRepository extends JpaRepository<Reporte, Long> {
    List<Reporte> findByEntrenadorIdOrderByFechaGeneracionDesc(Long entrenadorId);
}
