package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.entity.GamePlan;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import com.playvision.playvision_backend.repository.GamePlanRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GamePlanService {

    private final GamePlanRepository gamePlanRepository;
    private final EntrenadorRepository entrenadorRepository;

    public GamePlanService(GamePlanRepository gamePlanRepository, EntrenadorRepository entrenadorRepository) {
        this.gamePlanRepository = gamePlanRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<GamePlan> getByEntrenador(Long entrenadorId) {
        return gamePlanRepository.findByEntrenadorId(entrenadorId);
    }

    public GamePlan getById(Long id) {
        return gamePlanRepository.findById(id).orElseThrow(() -> new RuntimeException("GamePlan no encontrado"));
    }

    public GamePlan save(GamePlan gamePlan, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        gamePlan.setEntrenador(entrenador);
        return gamePlanRepository.save(gamePlan);
    }

    public GamePlan update(Long id, GamePlan datos) {
        GamePlan gamePlan = getById(id);
        gamePlan.setRival(datos.getRival());
        gamePlan.setFecha(datos.getFecha());
        gamePlan.setDescripcion(datos.getDescripcion());
        gamePlan.setFocoOfensivo(datos.getFocoOfensivo());
        gamePlan.setFocoDefensivo(datos.getFocoDefensivo());
        gamePlan.setJugadasClave(datos.getJugadasClave());
        gamePlan.setSistemaDefensivo(datos.getSistemaDefensivo());
        gamePlan.setAjustesIndividuales(datos.getAjustesIndividuales());
        gamePlan.setNotasFinales(datos.getNotasFinales());
        return gamePlanRepository.save(gamePlan);
    }

    public void delete(Long id) {
        gamePlanRepository.deleteById(id);
    }
}
