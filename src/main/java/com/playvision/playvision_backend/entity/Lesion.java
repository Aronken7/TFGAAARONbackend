package com.playvision.playvision_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "lesion")
public class Lesion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrenador_id")
    private Entrenador entrenador;

    @Column(name = "jugadora_id")
    private Long jugadoraId;

    private String tipo;

    @Column(name = "zona_corpo")
    private String zonaCorpo;

    private Integer gravedad;

    @Column(name = "fecha_inicio")
    private Long fechaInicio;

    @Column(name = "fecha_estimada_vuelta")
    private Long fechaEstimadaVuelta;

    @Column(name = "fecha_vuelta_real")
    private Long fechaVueltaReal;

    @Column(columnDefinition = "TEXT")
    private String protocolo;

    @Column(columnDefinition = "TEXT")
    private String notas;

    private String estado;

    public Lesion() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Entrenador getEntrenador() { return entrenador; }
    public void setEntrenador(Entrenador entrenador) { this.entrenador = entrenador; }

    public Long getJugadoraId() { return jugadoraId; }
    public void setJugadoraId(Long jugadoraId) { this.jugadoraId = jugadoraId; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getZonaCorpo() { return zonaCorpo; }
    public void setZonaCorpo(String zonaCorpo) { this.zonaCorpo = zonaCorpo; }

    public Integer getGravedad() { return gravedad; }
    public void setGravedad(Integer gravedad) { this.gravedad = gravedad; }

    public Long getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Long fechaInicio) { this.fechaInicio = fechaInicio; }

    public Long getFechaEstimadaVuelta() { return fechaEstimadaVuelta; }
    public void setFechaEstimadaVuelta(Long fechaEstimadaVuelta) { this.fechaEstimadaVuelta = fechaEstimadaVuelta; }

    public Long getFechaVueltaReal() { return fechaVueltaReal; }
    public void setFechaVueltaReal(Long fechaVueltaReal) { this.fechaVueltaReal = fechaVueltaReal; }

    public String getProtocolo() { return protocolo; }
    public void setProtocolo(String protocolo) { this.protocolo = protocolo; }

    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
