package com.playvision.playvision_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "objetivo")
public class Objetivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrenador_id")
    private Entrenador entrenador;

    @Column(name = "jugadora_id")
    private Long jugadoraId;

    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    private String tipo;
    private String metrica;

    @Column(name = "valor_objetivo")
    private Double valorObjetivo;

    @Column(name = "valor_actual")
    private Double valorActual;

    private String unidad;

    @Column(name = "fecha_inicio")
    private Long fechaInicio;

    @Column(name = "fecha_fin")
    private Long fechaFin;

    private Boolean completado;

    @Column(columnDefinition = "TEXT")
    private String notas;

    public Objetivo() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Entrenador getEntrenador() { return entrenador; }
    public void setEntrenador(Entrenador entrenador) { this.entrenador = entrenador; }

    public Long getJugadoraId() { return jugadoraId; }
    public void setJugadoraId(Long jugadoraId) { this.jugadoraId = jugadoraId; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getMetrica() { return metrica; }
    public void setMetrica(String metrica) { this.metrica = metrica; }

    public Double getValorObjetivo() { return valorObjetivo; }
    public void setValorObjetivo(Double valorObjetivo) { this.valorObjetivo = valorObjetivo; }

    public Double getValorActual() { return valorActual; }
    public void setValorActual(Double valorActual) { this.valorActual = valorActual; }

    public String getUnidad() { return unidad; }
    public void setUnidad(String unidad) { this.unidad = unidad; }

    public Long getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Long fechaInicio) { this.fechaInicio = fechaInicio; }

    public Long getFechaFin() { return fechaFin; }
    public void setFechaFin(Long fechaFin) { this.fechaFin = fechaFin; }

    public Boolean getCompletado() { return completado; }
    public void setCompletado(Boolean completado) { this.completado = completado; }

    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }
}
