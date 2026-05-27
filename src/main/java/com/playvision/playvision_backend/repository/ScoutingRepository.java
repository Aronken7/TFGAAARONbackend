package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.Scouting;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ScoutingRepository extends JpaRepository<Scouting, Long> {
    List<Scouting> findByEntrenadorId(Long entrenadorId);
}
