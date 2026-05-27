package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.entity.SesionEntrenamiento;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import com.playvision.playvision_backend.repository.SesionEntrenamientoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SesionEntrenamientoService {

    private final SesionEntrenamientoRepository sesionRepository;
    private final EntrenadorRepository entrenadorRepository;

    public SesionEntrenamientoService(SesionEntrenamientoRepository sesionRepository,
                                      EntrenadorRepository entrenadorRepository) {
        this.sesionRepository = sesionRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<SesionEntrenamiento> getAll(Long entrenadorId) {
        return sesionRepository.findByEntrenadorIdOrderByFechaDesc(entrenadorId);
    }

    public SesionEntrenamiento getById(Long id) {
        return sesionRepository.findById(id).orElseThrow(() -> new RuntimeException("Sesión no encontrada"));
    }

    public SesionEntrenamiento save(SesionEntrenamiento sesion, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        sesion.setEntrenador(entrenador);
        return sesionRepository.save(sesion);
    }

    public SesionEntrenamiento update(Long id, SesionEntrenamiento datos) {
        SesionEntrenamiento sesion = getById(id);
        sesion.setTitulo(datos.getTitulo());
        sesion.setFecha(datos.getFecha());
        sesion.setDuracion(datos.getDuracion());
        sesion.setDescripcion(datos.getDescripcion());
        return sesionRepository.save(sesion);
    }

    public void delete(Long id) {
        sesionRepository.deleteById(id);
    }
}
