package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.entity.WellnessDiario;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import com.playvision.playvision_backend.repository.WellnessDiarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WellnessDiarioService {

    private final WellnessDiarioRepository wellnessDiarioRepository;
    private final EntrenadorRepository entrenadorRepository;

    public WellnessDiarioService(WellnessDiarioRepository wellnessDiarioRepository,
                                 EntrenadorRepository entrenadorRepository) {
        this.wellnessDiarioRepository = wellnessDiarioRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<WellnessDiario> getByEntrenador(Long entrenadorId) {
        return wellnessDiarioRepository.findByEntrenadorId(entrenadorId);
    }

    public List<WellnessDiario> getByJugadora(Long entrenadorId, Long jugadoraId) {
        return wellnessDiarioRepository.findByEntrenadorIdAndJugadoraId(entrenadorId, jugadoraId);
    }

    public WellnessDiario save(WellnessDiario wellness, Long entrenadorId, Long jugadoraId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        wellness.setEntrenador(entrenador);
        wellness.setJugadoraId(jugadoraId);
        return wellnessDiarioRepository.save(wellness);
    }

    public WellnessDiario update(Long id, WellnessDiario datos) {
        WellnessDiario wellness = wellnessDiarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("WellnessDiario no encontrado"));
        wellness.setFecha(datos.getFecha());
        wellness.setFatiga(datos.getFatiga());
        wellness.setSueno(datos.getSueno());
        wellness.setMotivacion(datos.getMotivacion());
        wellness.setDolor(datos.getDolor());
        wellness.setRpe(datos.getRpe());
        wellness.setNotas(datos.getNotas());
        return wellnessDiarioRepository.save(wellness);
    }

    public void delete(Long id) {
        wellnessDiarioRepository.deleteById(id);
    }
}
