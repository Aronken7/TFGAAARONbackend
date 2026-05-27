package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.entity.RivalPerfil;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import com.playvision.playvision_backend.repository.RivalPerfilRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RivalPerfilService {

    private final RivalPerfilRepository rivalPerfilRepository;
    private final EntrenadorRepository entrenadorRepository;

    public RivalPerfilService(RivalPerfilRepository rivalPerfilRepository, EntrenadorRepository entrenadorRepository) {
        this.rivalPerfilRepository = rivalPerfilRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<RivalPerfil> getByEntrenador(Long entrenadorId) {
        return rivalPerfilRepository.findByEntrenadorId(entrenadorId);
    }

    public RivalPerfil getById(Long id) {
        return rivalPerfilRepository.findById(id).orElseThrow(() -> new RuntimeException("RivalPerfil no encontrado"));
    }

    public RivalPerfil save(RivalPerfil rivalPerfil, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        rivalPerfil.setEntrenador(entrenador);
        return rivalPerfilRepository.save(rivalPerfil);
    }

    public RivalPerfil update(Long id, RivalPerfil datos) {
        RivalPerfil rivalPerfil = getById(id);
        rivalPerfil.setNombre(datos.getNombre());
        rivalPerfil.setTemporada(datos.getTemporada());
        rivalPerfil.setSistemaOfensivo(datos.getSistemaOfensivo());
        rivalPerfil.setSistemaDefensivo(datos.getSistemaDefensivo());
        rivalPerfil.setJugadoresClave(datos.getJugadoresClave());
        rivalPerfil.setFortalezas(datos.getFortalezas());
        rivalPerfil.setDebilidades(datos.getDebilidades());
        rivalPerfil.setPuntosAFavor(datos.getPuntosAFavor());
        rivalPerfil.setPuntosEnContra(datos.getPuntosEnContra());
        rivalPerfil.setVictorias(datos.getVictorias());
        rivalPerfil.setDerrotas(datos.getDerrotas());
        rivalPerfil.setNotas(datos.getNotas());
        return rivalPerfilRepository.save(rivalPerfil);
    }

    public void delete(Long id) {
        rivalPerfilRepository.deleteById(id);
    }
}
