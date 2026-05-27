package com.playvision.playvision_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "convocatoria")
public class Convocatoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrenador_id")
    private Entrenador entrenador;

    private Long partidoId;
    private Long jugadoraId;
    private Boolean esTitular;
    private Integer posicionIndice;

    public Convocatoria() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Entrenador getEntrenador() { return entrenador; }
    public void setEntrenador(Entrenador entrenador) { this.entrenador = entrenador; }

    public Long getPartidoId() { return partidoId; }
    public void setPartidoId(Long partidoId) { this.partidoId = partidoId; }

    public Long getJugadoraId() { return jugadoraId; }
    public void setJugadoraId(Long jugadoraId) { this.jugadoraId = jugadoraId; }

    public Boolean getEsTitular() { return esTitular; }
    public void setEsTitular(Boolean esTitular) { this.esTitular = esTitular; }

    public Integer getPosicionIndice() { return posicionIndice; }
    public void setPosicionIndice(Integer posicionIndice) { this.posicionIndice = posicionIndice; }
}
