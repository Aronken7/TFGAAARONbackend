package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.ShotChartData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

public interface ShotChartDataRepository extends JpaRepository<ShotChartData, Long> {
    List<ShotChartData> findByEntrenadorId(Long entrenadorId);
    List<ShotChartData> findByEntrenadorIdAndPartidoId(Long entrenadorId, Long partidoId);
    List<ShotChartData> findByEntrenadorIdAndJugadoraId(Long entrenadorId, Long jugadoraId);

    @Transactional
    void deleteByEntrenadorIdAndPartidoId(Long entrenadorId, Long partidoId);
}
