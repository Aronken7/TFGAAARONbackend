package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.EstadisticaTiros;
import com.playvision.playvision_backend.entity.Jugadora;
import com.playvision.playvision_backend.repository.EstadisticaTirosRepository;
import com.playvision.playvision_backend.repository.JugadoraRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EstadisticaTirosService {

    private final EstadisticaTirosRepository estadisticaTirosRepository;
    private final JugadoraRepository jugadoraRepository;

    public EstadisticaTirosService(EstadisticaTirosRepository estadisticaTirosRepository,
                                   JugadoraRepository jugadoraRepository) {
        this.estadisticaTirosRepository = estadisticaTirosRepository;
        this.jugadoraRepository = jugadoraRepository;
    }

    public List<EstadisticaTiros> getByEntrenador(Long entrenadorId) {
        return estadisticaTirosRepository.findByJugadoraEntrenadorId(entrenadorId);
    }

    public EstadisticaTiros saveOrUpdate(Long jugadoraId, EstadisticaTiros datos) {
        Jugadora jugadora = jugadoraRepository.findById(jugadoraId)
                .orElseThrow(() -> new RuntimeException("Jugadora no encontrada"));

        EstadisticaTiros et = estadisticaTirosRepository.findByJugadoraId(jugadoraId)
                .orElse(new EstadisticaTiros());
        et.setJugadora(jugadora);
        et.setTirosLibres(datos.getTirosLibres());
        et.setTirosCampo(datos.getTirosCampo());
        et.setTirosTriple(datos.getTirosTriple());
        return estadisticaTirosRepository.save(et);
    }
}
