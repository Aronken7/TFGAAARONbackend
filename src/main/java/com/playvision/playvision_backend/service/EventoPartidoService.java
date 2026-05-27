package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.entity.EventoPartido;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import com.playvision.playvision_backend.repository.EventoPartidoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EventoPartidoService {

    private final EventoPartidoRepository eventoPartidoRepository;
    private final EntrenadorRepository entrenadorRepository;

    public EventoPartidoService(EventoPartidoRepository eventoPartidoRepository, EntrenadorRepository entrenadorRepository) {
        this.eventoPartidoRepository = eventoPartidoRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<EventoPartido> getByEntrenador(Long entrenadorId) {
        return eventoPartidoRepository.findByEntrenadorId(entrenadorId);
    }

    public List<EventoPartido> getByPartido(Long entrenadorId, Long partidoId) {
        return eventoPartidoRepository.findByEntrenadorIdAndPartidoId(entrenadorId, partidoId);
    }

    public EventoPartido save(EventoPartido eventoPartido, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        eventoPartido.setEntrenador(entrenador);
        return eventoPartidoRepository.save(eventoPartido);
    }

    public void delete(Long id) {
        eventoPartidoRepository.deleteById(id);
    }
}
