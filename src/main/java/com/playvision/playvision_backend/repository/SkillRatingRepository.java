package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.SkillRating;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SkillRatingRepository extends JpaRepository<SkillRating, Long> {
    List<SkillRating> findByEntrenadorId(Long entrenadorId);
    List<SkillRating> findByEntrenadorIdAndJugadoraId(Long entrenadorId, Long jugadoraId);
}
