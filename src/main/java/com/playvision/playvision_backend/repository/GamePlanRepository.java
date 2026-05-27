package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.GamePlan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GamePlanRepository extends JpaRepository<GamePlan, Long> {
    List<GamePlan> findByEntrenadorId(Long entrenadorId);
}
