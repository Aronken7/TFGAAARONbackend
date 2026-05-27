package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.entity.Jugadora;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import com.playvision.playvision_backend.repository.JugadoraRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JugadoraService {

    private final JugadoraRepository jugadoraRepository;
    private final EntrenadorRepository entrenadorRepository;

    public JugadoraService(JugadoraRepository jugadoraRepository, EntrenadorRepository entrenadorRepository) {
        this.jugadoraRepository = jugadoraRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<Jugadora> getAll(Long entrenadorId) {
        return jugadoraRepository.findByEntrenadorId(entrenadorId);
    }

    public Jugadora getById(Long id) {
        return jugadoraRepository.findById(id).orElseThrow(() -> new RuntimeException("Jugadora no encontrada"));
    }

    public Jugadora save(Jugadora jugadora, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        jugadora.setEntrenador(entrenador);
        return jugadoraRepository.save(jugadora);
    }

    public Jugadora update(Long id, Jugadora datos) {
        Jugadora jugadora = getById(id);
        jugadora.setNombre(datos.getNombre());
        jugadora.setPosicion(datos.getPosicion());
        jugadora.setRol(datos.getRol());
        jugadora.setCondicionFisica(datos.getCondicionFisica());
        jugadora.setNumero(datos.getNumero());
        return jugadoraRepository.save(jugadora);
    }

    public void delete(Long id) {
        jugadoraRepository.deleteById(id);
    }
}
