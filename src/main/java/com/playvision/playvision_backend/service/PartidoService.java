package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.entity.Partido;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import com.playvision.playvision_backend.repository.PartidoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PartidoService {

    private final PartidoRepository partidoRepository;
    private final EntrenadorRepository entrenadorRepository;

    public PartidoService(PartidoRepository partidoRepository, EntrenadorRepository entrenadorRepository) {
        this.partidoRepository = partidoRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<Partido> getAll(Long entrenadorId) {
        return partidoRepository.findByEntrenadorIdOrderByFechaDesc(entrenadorId);
    }

    public Partido getById(Long id) {
        return partidoRepository.findById(id).orElseThrow(() -> new RuntimeException("Partido no encontrado"));
    }

    public Partido save(Partido partido, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        partido.setEntrenador(entrenador);
        return partidoRepository.save(partido);
    }

    public Partido update(Long id, Partido datos) {
        Partido partido = getById(id);
        partido.setRival(datos.getRival());
        partido.setPuntosAnotados(datos.getPuntosAnotados());
        partido.setPuntosEncajados(datos.getPuntosEncajados());
        partido.setEsLocal(datos.getEsLocal());
        partido.setFecha(datos.getFecha());
        partido.setJornada(datos.getJornada());
        return partidoRepository.save(partido);
    }

    public void delete(Long id) {
        partidoRepository.deleteById(id);
    }
}
