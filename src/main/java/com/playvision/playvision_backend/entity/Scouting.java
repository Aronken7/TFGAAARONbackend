package com.playvision.playvision_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "scouting")
public class Scouting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrenador_id", nullable = false)
    private Entrenador entrenador;

    @Column(nullable = false)
    private String rival;

    private String tipo;

    @Column(columnDefinition = "TEXT")
    private String observacion;

    private Integer valoracion;

    public Scouting() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Entrenador getEntrenador() { return entrenador; }
    public void setEntrenador(Entrenador entrenador) { this.entrenador = entrenador; }

    public String getRival() { return rival; }
    public void setRival(String rival) { this.rival = rival; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }

    public Integer getValoracion() { return valoracion; }
    public void setValoracion(Integer valoracion) { this.valoracion = valoracion; }
}
