package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.EstadisticaPartido;
import com.playvision.playvision_backend.entity.Jugadora;
import com.playvision.playvision_backend.entity.Partido;
import com.playvision.playvision_backend.repository.EstadisticaPartidoRepository;
import com.playvision.playvision_backend.repository.JugadoraRepository;
import com.playvision.playvision_backend.repository.PartidoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EstadisticaPartidoService {

    private final EstadisticaPartidoRepository estadisticaPartidoRepository;
    private final JugadoraRepository jugadoraRepository;
    private final PartidoRepository partidoRepository;

    public EstadisticaPartidoService(EstadisticaPartidoRepository estadisticaPartidoRepository,
                                     JugadoraRepository jugadoraRepository,
                                     PartidoRepository partidoRepository) {
        this.estadisticaPartidoRepository = estadisticaPartidoRepository;
        this.jugadoraRepository = jugadoraRepository;
        this.partidoRepository = partidoRepository;
    }

    public List<EstadisticaPartido> getByEntrenador(Long entrenadorId) {
        return estadisticaPartidoRepository.findByJugadoraEntrenadorId(entrenadorId);
    }

    public List<EstadisticaPartido> getByPartido(Long partidoId) {
        return estadisticaPartidoRepository.findByPartidoId(partidoId);
    }

    public EstadisticaPartido save(EstadisticaPartido stats, Long jugadoraId, Long partidoId) {
        Jugadora jugadora = jugadoraRepository.findById(jugadoraId)
                .orElseThrow(() -> new RuntimeException("Jugadora no encontrada"));
        Partido partido = partidoRepository.findById(partidoId)
                .orElseThrow(() -> new RuntimeException("Partido no encontrado"));
        stats.setJugadora(jugadora);
        stats.setPartido(partido);
        return estadisticaPartidoRepository.save(stats);
    }

    public EstadisticaPartido update(Long id, EstadisticaPartido datos) {
        EstadisticaPartido stats = estadisticaPartidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("EstadisticaPartido no encontrada"));
        stats.setPuntos(datos.getPuntos());
        stats.setRebotes(datos.getRebotes());
        stats.setAsistencias(datos.getAsistencias());
        stats.setFaltas(datos.getFaltas());
        return estadisticaPartidoRepository.save(stats);
    }

    public void delete(Long id) {
        estadisticaPartidoRepository.deleteById(id);
    }
}
