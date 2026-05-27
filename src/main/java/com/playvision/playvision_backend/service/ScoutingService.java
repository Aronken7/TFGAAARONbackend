package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.entity.Scouting;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import com.playvision.playvision_backend.repository.ScoutingRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ScoutingService {

    private final ScoutingRepository scoutingRepository;
    private final EntrenadorRepository entrenadorRepository;

    public ScoutingService(ScoutingRepository scoutingRepository, EntrenadorRepository entrenadorRepository) {
        this.scoutingRepository = scoutingRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<Scouting> getAll(Long entrenadorId) {
        return scoutingRepository.findByEntrenadorId(entrenadorId);
    }

    public Scouting getById(Long id) {
        return scoutingRepository.findById(id).orElseThrow(() -> new RuntimeException("Scouting no encontrado"));
    }

    public Scouting save(Scouting scouting, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        scouting.setEntrenador(entrenador);
        return scoutingRepository.save(scouting);
    }

    public Scouting update(Long id, Scouting datos) {
        Scouting scouting = getById(id);
        scouting.setRival(datos.getRival());
        scouting.setTipo(datos.getTipo());
        scouting.setObservacion(datos.getObservacion());
        scouting.setValoracion(datos.getValoracion());
        return scoutingRepository.save(scouting);
    }

    public void delete(Long id) {
        scoutingRepository.deleteById(id);
    }
}
