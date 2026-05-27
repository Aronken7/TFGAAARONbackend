package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.entity.ShotChartData;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import com.playvision.playvision_backend.repository.ShotChartDataRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ShotChartDataService {

    private final ShotChartDataRepository shotChartDataRepository;
    private final EntrenadorRepository entrenadorRepository;

    public ShotChartDataService(ShotChartDataRepository shotChartDataRepository, EntrenadorRepository entrenadorRepository) {
        this.shotChartDataRepository = shotChartDataRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<ShotChartData> getByEntrenador(Long entrenadorId) {
        return shotChartDataRepository.findByEntrenadorId(entrenadorId);
    }

    public List<ShotChartData> getByPartido(Long entrenadorId, Long partidoId) {
        return shotChartDataRepository.findByEntrenadorIdAndPartidoId(entrenadorId, partidoId);
    }

    public List<ShotChartData> getByJugadora(Long entrenadorId, Long jugadoraId) {
        return shotChartDataRepository.findByEntrenadorIdAndJugadoraId(entrenadorId, jugadoraId);
    }

    public ShotChartData save(ShotChartData shotChartData, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        shotChartData.setEntrenador(entrenador);
        return shotChartDataRepository.save(shotChartData);
    }

    public void delete(Long id) {
        shotChartDataRepository.deleteById(id);
    }

    public void deleteByPartido(Long entrenadorId, Long partidoId) {
        shotChartDataRepository.deleteByEntrenadorIdAndPartidoId(entrenadorId, partidoId);
    }
}
