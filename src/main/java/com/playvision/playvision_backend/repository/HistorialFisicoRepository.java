package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.HistorialFisico;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HistorialFisicoRepository extends JpaRepository<HistorialFisico, Long> {
    List<HistorialFisico> findByEntrenadorId(Long entrenadorId);
    List<HistorialFisico> findByEntrenadorIdAndJugadoraId(Long entrenadorId, Long jugadoraId);
}
