package com.playvision.playvision_backend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "partidos")
public class Partido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrenador_id", nullable = false)
    private Entrenador entrenador;

    @Column(nullable = false)
    private String rival;

    @Column(name = "puntos_anotados")
    private Integer puntosAnotados;

    @Column(name = "puntos_encajados")
    private Integer puntosEncajados;

    @Column(name = "es_local")
    private Boolean esLocal;

    private LocalDate fecha;
    private Integer jornada;

    public Partido() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Entrenador getEntrenador() { return entrenador; }
    public void setEntrenador(Entrenador entrenador) { this.entrenador = entrenador; }

    public String getRival() { return rival; }
    public void setRival(String rival) { this.rival = rival; }

    public Integer getPuntosAnotados() { return puntosAnotados; }
    public void setPuntosAnotados(Integer puntosAnotados) { this.puntosAnotados = puntosAnotados; }

    public Integer getPuntosEncajados() { return puntosEncajados; }
    public void setPuntosEncajados(Integer puntosEncajados) { this.puntosEncajados = puntosEncajados; }

    public Boolean getEsLocal() { return esLocal; }
    public void setEsLocal(Boolean esLocal) { this.esLocal = esLocal; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public Integer getJornada() { return jornada; }
    public void setJornada(Integer jornada) { this.jornada = jornada; }
}
