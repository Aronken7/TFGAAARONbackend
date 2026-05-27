package com.playvision.playvision_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "shot_chart_data")
public class ShotChartData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrenador_id")
    private Entrenador entrenador;

    private Long partidoId;
    private Long jugadoraId;
    private Double zonaX;
    private Double zonaY;
    private String zona;
    private Boolean hecha;
    private String tipo;
    private Integer cuarto;

    public ShotChartData() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Entrenador getEntrenador() { return entrenador; }
    public void setEntrenador(Entrenador entrenador) { this.entrenador = entrenador; }

    public Long getPartidoId() { return partidoId; }
    public void setPartidoId(Long partidoId) { this.partidoId = partidoId; }

    public Long getJugadoraId() { return jugadoraId; }
    public void setJugadoraId(Long jugadoraId) { this.jugadoraId = jugadoraId; }

    public Double getZonaX() { return zonaX; }
    public void setZonaX(Double zonaX) { this.zonaX = zonaX; }

    public Double getZonaY() { return zonaY; }
    public void setZonaY(Double zonaY) { this.zonaY = zonaY; }

    public String getZona() { return zona; }
    public void setZona(String zona) { this.zona = zona; }

    public Boolean getHecha() { return hecha; }
    public void setHecha(Boolean hecha) { this.hecha = hecha; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public Integer getCuarto() { return cuarto; }
    public void setCuarto(Integer cuarto) { this.cuarto = cuarto; }
}
