package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.Lesion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LesionRepository extends JpaRepository<Lesion, Long> {
    List<Lesion> findByEntrenadorId(Long entrenadorId);
    List<Lesion> findByEntrenadorIdAndJugadoraId(Long entrenadorId, Long jugadoraId);
}
