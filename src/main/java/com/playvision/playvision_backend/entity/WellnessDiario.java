package com.playvision.playvision_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "wellness_diario")
public class WellnessDiario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrenador_id")
    private Entrenador entrenador;

    @Column(name = "jugadora_id")
    private Long jugadoraId;

    private Long fecha;
    private Integer fatiga;
    private Integer sueno;
    private Integer motivacion;
    private Integer dolor;
    private Integer rpe;

    @Column(columnDefinition = "TEXT")
    private String notas;

    public WellnessDiario() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Entrenador getEntrenador() { return entrenador; }
    public void setEntrenador(Entrenador entrenador) { this.entrenador = entrenador; }

    public Long getJugadoraId() { return jugadoraId; }
    public void setJugadoraId(Long jugadoraId) { this.jugadoraId = jugadoraId; }

    public Long getFecha() { return fecha; }
    public void setFecha(Long fecha) { this.fecha = fecha; }

    public Integer getFatiga() { return fatiga; }
    public void setFatiga(Integer fatiga) { this.fatiga = fatiga; }

    public Integer getSueno() { return sueno; }
    public void setSueno(Integer sueno) { this.sueno = sueno; }

    public Integer getMotivacion() { return motivacion; }
    public void setMotivacion(Integer motivacion) { this.motivacion = motivacion; }

    public Integer getDolor() { return dolor; }
    public void setDolor(Integer dolor) { this.dolor = dolor; }

    public Integer getRpe() { return rpe; }
    public void setRpe(Integer rpe) { this.rpe = rpe; }

    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }
}
