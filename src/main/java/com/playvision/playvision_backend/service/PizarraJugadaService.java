package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.entity.PizarraJugada;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import com.playvision.playvision_backend.repository.PizarraJugadaRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PizarraJugadaService {

    private final PizarraJugadaRepository pizarraJugadaRepository;
    private final EntrenadorRepository entrenadorRepository;

    public PizarraJugadaService(PizarraJugadaRepository pizarraJugadaRepository,
                                EntrenadorRepository entrenadorRepository) {
        this.pizarraJugadaRepository = pizarraJugadaRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<PizarraJugada> getAll(Long entrenadorId) {
        return pizarraJugadaRepository.findByEntrenadorIdOrderByFechaCreacionDesc(entrenadorId);
    }

    public PizarraJugada getById(Long id) {
        return pizarraJugadaRepository.findById(id).orElseThrow(() -> new RuntimeException("Jugada no encontrada"));
    }

    public PizarraJugada save(PizarraJugada jugada, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        jugada.setEntrenador(entrenador);
        jugada.setFechaCreacion(LocalDateTime.now());
        return pizarraJugadaRepository.save(jugada);
    }

    public PizarraJugada update(Long id, PizarraJugada datos) {
        PizarraJugada jugada = getById(id);
        jugada.setNombre(datos.getNombre());
        jugada.setDatosJson(datos.getDatosJson());
        return pizarraJugadaRepository.save(jugada);
    }

    public void delete(Long id) {
        pizarraJugadaRepository.deleteById(id);
    }
}
