package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Ejercicio;
import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.repository.EjercicioRepository;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EjercicioService {

    private final EjercicioRepository ejercicioRepository;
    private final EntrenadorRepository entrenadorRepository;

    public EjercicioService(EjercicioRepository ejercicioRepository, EntrenadorRepository entrenadorRepository) {
        this.ejercicioRepository = ejercicioRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<Ejercicio> getByEntrenador(Long entrenadorId) {
        return ejercicioRepository.findByEntrenadorId(entrenadorId);
    }

    public Ejercicio getById(Long id) {
        return ejercicioRepository.findById(id).orElseThrow(() -> new RuntimeException("Ejercicio no encontrado"));
    }

    public Ejercicio save(Ejercicio ejercicio, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        ejercicio.setEntrenador(entrenador);
        return ejercicioRepository.save(ejercicio);
    }

    public Ejercicio update(Long id, Ejercicio datos) {
        Ejercicio ejercicio = getById(id);
        ejercicio.setNombre(datos.getNombre());
        ejercicio.setDescripcion(datos.getDescripcion());
        ejercicio.setCategoria(datos.getCategoria());
        ejercicio.setDuracionMinutos(datos.getDuracionMinutos());
        ejercicio.setIntensidad(datos.getIntensidad());
        ejercicio.setMaterialesNecesarios(datos.getMaterialesNecesarios());
        ejercicio.setJugadoresMinimos(datos.getJugadoresMinimos());
        ejercicio.setNotas(datos.getNotas());
        ejercicio.setEsFavorito(datos.getEsFavorito());
        ejercicio.setTimestampCreacion(datos.getTimestampCreacion());
        return ejercicioRepository.save(ejercicio);
    }

    public void delete(Long id) {
        ejercicioRepository.deleteById(id);
    }
}
