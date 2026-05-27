package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.entity.SkillRating;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import com.playvision.playvision_backend.repository.SkillRatingRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SkillRatingService {

    private final SkillRatingRepository skillRatingRepository;
    private final EntrenadorRepository entrenadorRepository;

    public SkillRatingService(SkillRatingRepository skillRatingRepository, EntrenadorRepository entrenadorRepository) {
        this.skillRatingRepository = skillRatingRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<SkillRating> getByEntrenador(Long entrenadorId) {
        return skillRatingRepository.findByEntrenadorId(entrenadorId);
    }

    public List<SkillRating> getByJugadora(Long entrenadorId, Long jugadoraId) {
        return skillRatingRepository.findByEntrenadorIdAndJugadoraId(entrenadorId, jugadoraId);
    }

    public SkillRating save(SkillRating skillRating, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        skillRating.setEntrenador(entrenador);
        return skillRatingRepository.save(skillRating);
    }

    public SkillRating update(Long id, SkillRating datos) {
        SkillRating skillRating = skillRatingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SkillRating no encontrado"));
        skillRating.setFecha(datos.getFecha());
        skillRating.setTiro(datos.getTiro());
        skillRating.setDefensa(datos.getDefensa());
        skillRating.setBalonMano(datos.getBalonMano());
        skillRating.setVision(datos.getVision());
        skillRating.setAtletismo(datos.getAtletismo());
        skillRating.setMentalidad(datos.getMentalidad());
        skillRating.setLiderazgo(datos.getLiderazgo());
        skillRating.setNotas(datos.getNotas());
        return skillRatingRepository.save(skillRating);
    }

    public void delete(Long id) {
        skillRatingRepository.deleteById(id);
    }
}
