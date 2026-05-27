package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Asistencia;
import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.repository.AsistenciaRepository;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AsistenciaRemoteService {

    private final AsistenciaRepository asistenciaRepository;
    private final EntrenadorRepository entrenadorRepository;

    public AsistenciaRemoteService(AsistenciaRepository asistenciaRepository, EntrenadorRepository entrenadorRepository) {
        this.asistenciaRepository = asistenciaRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<Asistencia> getByEntrenador(Long entrenadorId) {
        return asistenciaRepository.findByEntrenadorId(entrenadorId);
    }

    public List<Asistencia> getByReferencia(Long entrenadorId, String tipo, Long referenciaId) {
        return asistenciaRepository.findByEntrenadorIdAndTipoAndReferenciaId(entrenadorId, tipo, referenciaId);
    }

    public Asistencia save(Asistencia asistencia, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        asistencia.setEntrenador(entrenador);
        return asistenciaRepository.save(asistencia);
    }

    public Asistencia update(Long id, Asistencia datos) {
        Asistencia asistencia = asistenciaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asistencia no encontrada"));
        asistencia.setEstado(datos.getEstado());
        asistencia.setNotas(datos.getNotas());
        return asistenciaRepository.save(asistencia);
    }

    public void delete(Long id) {
        asistenciaRepository.deleteById(id);
    }
}
