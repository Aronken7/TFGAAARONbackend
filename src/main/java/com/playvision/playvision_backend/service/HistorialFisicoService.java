package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.entity.HistorialFisico;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import com.playvision.playvision_backend.repository.HistorialFisicoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HistorialFisicoService {

    private final HistorialFisicoRepository historialFisicoRepository;
    private final EntrenadorRepository entrenadorRepository;

    public HistorialFisicoService(HistorialFisicoRepository historialFisicoRepository,
                                  EntrenadorRepository entrenadorRepository) {
        this.historialFisicoRepository = historialFisicoRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<HistorialFisico> getByEntrenador(Long entrenadorId) {
        return historialFisicoRepository.findByEntrenadorId(entrenadorId);
    }

    public List<HistorialFisico> getByJugadora(Long entrenadorId, Long jugadoraId) {
        return historialFisicoRepository.findByEntrenadorIdAndJugadoraId(entrenadorId, jugadoraId);
    }

    public HistorialFisico save(HistorialFisico historial, Long entrenadorId, Long jugadoraId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        historial.setEntrenador(entrenador);
        historial.setJugadoraId(jugadoraId);
        return historialFisicoRepository.save(historial);
    }

    public HistorialFisico update(Long id, HistorialFisico datos) {
        HistorialFisico historial = historialFisicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("HistorialFisico no encontrado"));
        historial.setFecha(datos.getFecha());
        historial.setCondicionFisica(datos.getCondicionFisica());
        historial.setPeso(datos.getPeso());
        historial.setAltura(datos.getAltura());
        historial.setMasaGrasa(datos.getMasaGrasa());
        historial.setMasaMuscular(datos.getMasaMuscular());
        historial.setEnvergadura(datos.getEnvergadura());
        historial.setAlturaSentado(datos.getAlturaSentado());
        historial.setPerimetroBrazo(datos.getPerimetroBrazo());
        historial.setPerimetroCintura(datos.getPerimetroCintura());
        historial.setPerimetroMuslo(datos.getPerimetroMuslo());
        historial.setPerimetroCadera(datos.getPerimetroCadera());
        historial.setPerimetroPecho(datos.getPerimetroPecho());
        historial.setSaltoVertical(datos.getSaltoVertical());
        historial.setSaltoHorizontal(datos.getSaltoHorizontal());
        historial.setSprint10m(datos.getSprint10m());
        historial.setObservaciones(datos.getObservaciones());
        return historialFisicoRepository.save(historial);
    }

    public void delete(Long id) {
        historialFisicoRepository.deleteById(id);
    }
}
