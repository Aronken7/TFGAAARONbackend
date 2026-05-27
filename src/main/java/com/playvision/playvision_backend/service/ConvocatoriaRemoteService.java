package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Convocatoria;
import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.repository.ConvocatoriaRepository;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ConvocatoriaRemoteService {

    private final ConvocatoriaRepository convocatoriaRepository;
    private final EntrenadorRepository entrenadorRepository;

    public ConvocatoriaRemoteService(ConvocatoriaRepository convocatoriaRepository, EntrenadorRepository entrenadorRepository) {
        this.convocatoriaRepository = convocatoriaRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<Convocatoria> getByPartido(Long entrenadorId, Long partidoId) {
        return convocatoriaRepository.findByEntrenadorIdAndPartidoId(entrenadorId, partidoId);
    }

    public List<Convocatoria> saveAll(List<Convocatoria> lista, Long entrenadorId, Long partidoId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        convocatoriaRepository.deleteByEntrenadorIdAndPartidoId(entrenadorId, partidoId);
        for (Convocatoria convocatoria : lista) {
            convocatoria.setEntrenador(entrenador);
            convocatoria.setPartidoId(partidoId);
        }
        return convocatoriaRepository.saveAll(lista);
    }

    public void delete(Long id) {
        convocatoriaRepository.deleteById(id);
    }
}
