package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.entity.Video;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import com.playvision.playvision_backend.repository.VideoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VideoService {

    private final VideoRepository videoRepository;
    private final EntrenadorRepository entrenadorRepository;

    public VideoService(VideoRepository videoRepository, EntrenadorRepository entrenadorRepository) {
        this.videoRepository = videoRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<Video> getByEntrenador(Long entrenadorId) {
        return videoRepository.findByEntrenadorId(entrenadorId);
    }

    public Video getById(Long id) {
        return videoRepository.findById(id).orElseThrow(() -> new RuntimeException("Video no encontrado"));
    }

    public Video save(Video video, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
        video.setEntrenador(entrenador);
        return videoRepository.save(video);
    }

    public Video update(Long id, Video datos) {
        Video video = getById(id);
        video.setTitulo(datos.getTitulo());
        video.setUrl(datos.getUrl());
        video.setDescripcion(datos.getDescripcion());
        video.setCategoria(datos.getCategoria());
        video.setFecha(datos.getFecha());
        return videoRepository.save(video);
    }

    public void delete(Long id) {
        videoRepository.deleteById(id);
    }
}
