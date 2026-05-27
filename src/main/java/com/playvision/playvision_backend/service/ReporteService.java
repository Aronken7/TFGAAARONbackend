package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.entity.Reporte;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import com.playvision.playvision_backend.repository.ReporteRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReporteService {

    private final ReporteRepository reporteRepository;
    private final EntrenadorRepository entrenadorRepository;

    public ReporteService(ReporteRepository reporteRepository, EntrenadorRepository entrenadorRepository) {
        this.reporteRepository = reporteRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<Reporte> getAll(Long entrenadorId) {
        return reporteRepository.findByEntrenadorIdOrderByFechaGeneracionDesc(entrenadorId);
    }

    public Reporte save(Reporte reporte, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        reporte.setEntrenador(entrenador);
        reporte.setFechaGeneracion(LocalDateTime.now());
        return reporteRepository.save(reporte);
    }

    public void delete(Long id) {
        reporteRepository.deleteById(id);
    }
}
