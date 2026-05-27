package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.entity.Objetivo;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import com.playvision.playvision_backend.repository.ObjetivoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ObjetivoService {

    private final ObjetivoRepository objetivoRepository;
    private final EntrenadorRepository entrenadorRepository;

    public ObjetivoService(ObjetivoRepository objetivoRepository,
                           EntrenadorRepository entrenadorRepository) {
        this.objetivoRepository = objetivoRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<Objetivo> getByEntrenador(Long entrenadorId) {
        return objetivoRepository.findByEntrenadorId(entrenadorId);
    }

    public Objetivo save(Objetivo objetivo, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        objetivo.setEntrenador(entrenador);
        return objetivoRepository.save(objetivo);
    }

    public Objetivo update(Long id, Objetivo datos) {
        Objetivo objetivo = objetivoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Objetivo no encontrado"));
        objetivo.setTitulo(datos.getTitulo());
        objetivo.setDescripcion(datos.getDescripcion());
        objetivo.setTipo(datos.getTipo());
        objetivo.setMetrica(datos.getMetrica());
        objetivo.setValorObjetivo(datos.getValorObjetivo());
        objetivo.setValorActual(datos.getValorActual());
        objetivo.setUnidad(datos.getUnidad());
        objetivo.setFechaInicio(datos.getFechaInicio());
        objetivo.setFechaFin(datos.getFechaFin());
        objetivo.setCompletado(datos.getCompletado());
        objetivo.setNotas(datos.getNotas());
        return objetivoRepository.save(objetivo);
    }

    public void delete(Long id) {
        objetivoRepository.deleteById(id);
    }
}
