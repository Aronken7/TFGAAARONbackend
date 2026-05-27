package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.entity.Lesion;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import com.playvision.playvision_backend.repository.LesionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LesionService {

    private final LesionRepository lesionRepository;
    private final EntrenadorRepository entrenadorRepository;

    public LesionService(LesionRepository lesionRepository,
                         EntrenadorRepository entrenadorRepository) {
        this.lesionRepository = lesionRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<Lesion> getByEntrenador(Long entrenadorId) {
        return lesionRepository.findByEntrenadorId(entrenadorId);
    }

    public List<Lesion> getByJugadora(Long entrenadorId, Long jugadoraId) {
        return lesionRepository.findByEntrenadorIdAndJugadoraId(entrenadorId, jugadoraId);
    }

    public Lesion save(Lesion lesion, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        lesion.setEntrenador(entrenador);
        return lesionRepository.save(lesion);
    }

    public Lesion update(Long id, Lesion datos) {
        Lesion lesion = lesionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lesion no encontrada"));
        lesion.setTipo(datos.getTipo());
        lesion.setZonaCorpo(datos.getZonaCorpo());
        lesion.setGravedad(datos.getGravedad());
        lesion.setFechaInicio(datos.getFechaInicio());
        lesion.setFechaEstimadaVuelta(datos.getFechaEstimadaVuelta());
        lesion.setFechaVueltaReal(datos.getFechaVueltaReal());
        lesion.setProtocolo(datos.getProtocolo());
        lesion.setNotas(datos.getNotas());
        lesion.setEstado(datos.getEstado());
        return lesionRepository.save(lesion);
    }

    public void delete(Long id) {
        lesionRepository.deleteById(id);
    }
}
