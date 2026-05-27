package com.playvision.playvision_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "estadisticas_partido")
public class EstadisticaPartido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "jugadora_id", nullable = false)
    private Jugadora jugadora;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "partido_id", nullable = false)
    private Partido partido;

    private Integer puntos;
    private Integer rebotes;
    private Integer asistencias;
    private Integer faltas;

    public EstadisticaPartido() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Jugadora getJugadora() { return jugadora; }
    public void setJugadora(Jugadora jugadora) { this.jugadora = jugadora; }

    public Partido getPartido() { return partido; }
    public void setPartido(Partido partido) { this.partido = partido; }

    public Integer getPuntos() { return puntos; }
    public void setPuntos(Integer puntos) { this.puntos = puntos; }

    public Integer getRebotes() { return rebotes; }
    public void setRebotes(Integer rebotes) { this.rebotes = rebotes; }

    public Integer getAsistencias() { return asistencias; }
    public void setAsistencias(Integer asistencias) { this.asistencias = asistencias; }

    public Integer getFaltas() { return faltas; }
    public void setFaltas(Integer faltas) { this.faltas = faltas; }
}
