package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.EstadisticaTiros;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EstadisticaTirosRepository extends JpaRepository<EstadisticaTiros, Long> {
    List<EstadisticaTiros> findByJugadoraEntrenadorId(Long entrenadorId);
    Optional<EstadisticaTiros> findByJugadoraId(Long jugadoraId);
}
