package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.TestFisico;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TestFisicoRepository extends JpaRepository<TestFisico, Long> {
    List<TestFisico> findByEntrenadorId(Long entrenadorId);
    List<TestFisico> findByEntrenadorIdAndJugadoraId(Long entrenadorId, Long jugadoraId);
}
