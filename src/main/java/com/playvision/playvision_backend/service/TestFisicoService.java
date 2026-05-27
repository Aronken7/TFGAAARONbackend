package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.entity.TestFisico;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import com.playvision.playvision_backend.repository.TestFisicoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TestFisicoService {

    private final TestFisicoRepository testFisicoRepository;
    private final EntrenadorRepository entrenadorRepository;

    public TestFisicoService(TestFisicoRepository testFisicoRepository,
                             EntrenadorRepository entrenadorRepository) {
        this.testFisicoRepository = testFisicoRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<TestFisico> getByEntrenador(Long entrenadorId) {
        return testFisicoRepository.findByEntrenadorId(entrenadorId);
    }

    public List<TestFisico> getByJugadora(Long entrenadorId, Long jugadoraId) {
        return testFisicoRepository.findByEntrenadorIdAndJugadoraId(entrenadorId, jugadoraId);
    }

    public TestFisico save(TestFisico test, Long entrenadorId, Long jugadoraId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        test.setEntrenador(entrenador);
        test.setJugadoraId(jugadoraId);
        return testFisicoRepository.save(test);
    }

    public TestFisico update(Long id, TestFisico datos) {
        TestFisico test = testFisicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TestFisico no encontrado"));
        test.setTipo(datos.getTipo());
        test.setNombreCustom(datos.getNombreCustom());
        test.setValor(datos.getValor());
        test.setUnidad(datos.getUnidad());
        test.setFecha(datos.getFecha());
        test.setNotas(datos.getNotas());
        return testFisicoRepository.save(test);
    }

    public void delete(Long id) {
        testFisicoRepository.deleteById(id);
    }
}
