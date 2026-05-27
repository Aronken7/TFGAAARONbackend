package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.WellnessDiario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WellnessDiarioRepository extends JpaRepository<WellnessDiario, Long> {
    List<WellnessDiario> findByEntrenadorId(Long entrenadorId);
    List<WellnessDiario> findByEntrenadorIdAndJugadoraId(Long entrenadorId, Long jugadoraId);
}
