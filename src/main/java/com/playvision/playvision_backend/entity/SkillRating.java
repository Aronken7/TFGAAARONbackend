package com.playvision.playvision_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "skill_rating")
public class SkillRating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrenador_id")
    private Entrenador entrenador;

    private Long jugadoraId;
    private Long fecha;
    private Integer tiro;
    private Integer defensa;
    private Integer balonMano;
    private Integer vision;
    private Integer atletismo;
    private Integer mentalidad;
    private Integer liderazgo;

    @Column(columnDefinition = "TEXT")
    private String notas;

    public SkillRating() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Entrenador getEntrenador() { return entrenador; }
    public void setEntrenador(Entrenador entrenador) { this.entrenador = entrenador; }

    public Long getJugadoraId() { return jugadoraId; }
    public void setJugadoraId(Long jugadoraId) { this.jugadoraId = jugadoraId; }

    public Long getFecha() { return fecha; }
    public void setFecha(Long fecha) { this.fecha = fecha; }

    public Integer getTiro() { return tiro; }
    public void setTiro(Integer tiro) { this.tiro = tiro; }

    public Integer getDefensa() { return defensa; }
    public void setDefensa(Integer defensa) { this.defensa = defensa; }

    public Integer getBalonMano() { return balonMano; }
    public void setBalonMano(Integer balonMano) { this.balonMano = balonMano; }

    public Integer getVision() { return vision; }
    public void setVision(Integer vision) { this.vision = vision; }

    public Integer getAtletismo() { return atletismo; }
    public void setAtletismo(Integer atletismo) { this.atletismo = atletismo; }

    public Integer getMentalidad() { return mentalidad; }
    public void setMentalidad(Integer mentalidad) { this.mentalidad = mentalidad; }

    public Integer getLiderazgo() { return liderazgo; }
    public void setLiderazgo(Integer liderazgo) { this.liderazgo = liderazgo; }

    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }
}
