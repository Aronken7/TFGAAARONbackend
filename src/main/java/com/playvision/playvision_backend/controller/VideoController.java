package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.Video;
import com.playvision.playvision_backend.service.VideoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/entrenadores/{entrenadorId}/videos")
public class VideoController {

    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @GetMapping
    public ResponseEntity<List<Video>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(videoService.getByEntrenador(entrenadorId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Video> getById(@PathVariable Long id) {
        return ResponseEntity.ok(videoService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Video> create(@PathVariable Long entrenadorId,
                                        @RequestBody Video video) {
        return ResponseEntity.ok(videoService.save(video, entrenadorId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Video> update(@PathVariable Long id,
                                        @RequestBody Video video) {
        return ResponseEntity.ok(videoService.update(id, video));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        videoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
