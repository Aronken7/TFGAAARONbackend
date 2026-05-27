package com.playvision.playvision_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "rival_perfil")
public class RivalPerfil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrenador_id")
    private Entrenador entrenador;

    private String nombre;
    private String temporada;

    @Column(columnDefinition = "TEXT")
    private String sistemaOfensivo;

    @Column(columnDefinition = "TEXT")
    private String sistemaDefensivo;

    @Column(columnDefinition = "TEXT")
    private String jugadoresClave;

    @Column(columnDefinition = "TEXT")
    private String fortalezas;

    @Column(columnDefinition = "TEXT")
    private String debilidades;

    private Integer puntosAFavor;
    private Integer puntosEnContra;
    private Integer victorias;
    private Integer derrotas;

    @Column(columnDefinition = "TEXT")
    private String notas;

    public RivalPerfil() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Entrenador getEntrenador() { return entrenador; }
    public void setEntrenador(Entrenador entrenador) { this.entrenador = entrenador; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTemporada() { return temporada; }
    public void setTemporada(String temporada) { this.temporada = temporada; }

    public String getSistemaOfensivo() { return sistemaOfensivo; }
    public void setSistemaOfensivo(String sistemaOfensivo) { this.sistemaOfensivo = sistemaOfensivo; }

    public String getSistemaDefensivo() { return sistemaDefensivo; }
    public void setSistemaDefensivo(String sistemaDefensivo) { this.sistemaDefensivo = sistemaDefensivo; }

    public String getJugadoresClave() { return jugadoresClave; }
    public void setJugadoresClave(String jugadoresClave) { this.jugadoresClave = jugadoresClave; }

    public String getFortalezas() { return fortalezas; }
    public void setFortalezas(String fortalezas) { this.fortalezas = fortalezas; }

    public String getDebilidades() { return debilidades; }
    public void setDebilidades(String debilidades) { this.debilidades = debilidades; }

    public Integer getPuntosAFavor() { return puntosAFavor; }
    public void setPuntosAFavor(Integer puntosAFavor) { this.puntosAFavor = puntosAFavor; }

    public Integer getPuntosEnContra() { return puntosEnContra; }
    public void setPuntosEnContra(Integer puntosEnContra) { this.puntosEnContra = puntosEnContra; }

    public Integer getVictorias() { return victorias; }
    public void setVictorias(Integer victorias) { this.victorias = victorias; }

    public Integer getDerrotas() { return derrotas; }
    public void setDerrotas(Integer derrotas) { this.derrotas = derrotas; }

    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }
}
