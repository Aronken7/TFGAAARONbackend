package com.playvision.playvision_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "game_plan")
public class GamePlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrenador_id")
    private Entrenador entrenador;

    private String rival;
    private Long fecha;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(columnDefinition = "TEXT")
    private String focoOfensivo;

    @Column(columnDefinition = "TEXT")
    private String focoDefensivo;

    @Column(columnDefinition = "TEXT")
    private String jugadasClave;

    private String sistemaDefensivo;

    @Column(columnDefinition = "TEXT")
    private String ajustesIndividuales;

    @Column(columnDefinition = "TEXT")
    private String notasFinales;

    public GamePlan() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Entrenador getEntrenador() { return entrenador; }
    public void setEntrenador(Entrenador entrenador) { this.entrenador = entrenador; }

    public String getRival() { return rival; }
    public void setRival(String rival) { this.rival = rival; }

    public Long getFecha() { return fecha; }
    public void setFecha(Long fecha) { this.fecha = fecha; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getFocoOfensivo() { return focoOfensivo; }
    public void setFocoOfensivo(String focoOfensivo) { this.focoOfensivo = focoOfensivo; }

    public String getFocoDefensivo() { return focoDefensivo; }
    public void setFocoDefensivo(String focoDefensivo) { this.focoDefensivo = focoDefensivo; }

    public String getJugadasClave() { return jugadasClave; }
    public void setJugadasClave(String jugadasClave) { this.jugadasClave = jugadasClave; }

    public String getSistemaDefensivo() { return sistemaDefensivo; }
    public void setSistemaDefensivo(String sistemaDefensivo) { this.sistemaDefensivo = sistemaDefensivo; }

    public String getAjustesIndividuales() { return ajustesIndividuales; }
    public void setAjustesIndividuales(String ajustesIndividuales) { this.ajustesIndividuales = ajustesIndividuales; }

    public String getNotasFinales() { return notasFinales; }
    public void setNotasFinales(String notasFinales) { this.notasFinales = notasFinales; }
}
