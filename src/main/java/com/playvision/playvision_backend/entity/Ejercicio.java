package com.playvision.playvision_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "ejercicio")
public class Ejercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrenador_id")
    private Entrenador entrenador;

    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    private String categoria;
    private Integer duracionMinutos;
    private String intensidad;
    private String materialesNecesarios;
    private Integer jugadoresMinimos;

    @Column(columnDefinition = "TEXT")
    private String notas;

    private Boolean esFavorito;
    private Long timestampCreacion;

    public Ejercicio() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Entrenador getEntrenador() { return entrenador; }
    public void setEntrenador(Entrenador entrenador) { this.entrenador = entrenador; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public Integer getDuracionMinutos() { return duracionMinutos; }
    public void setDuracionMinutos(Integer duracionMinutos) { this.duracionMinutos = duracionMinutos; }

    public String getIntensidad() { return intensidad; }
    public void setIntensidad(String intensidad) { this.intensidad = intensidad; }

    public String getMaterialesNecesarios() { return materialesNecesarios; }
    public void setMaterialesNecesarios(String materialesNecesarios) { this.materialesNecesarios = materialesNecesarios; }

    public Integer getJugadoresMinimos() { return jugadoresMinimos; }
    public void setJugadoresMinimos(Integer jugadoresMinimos) { this.jugadoresMinimos = jugadoresMinimos; }

    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }

    public Boolean getEsFavorito() { return esFavorito; }
    public void setEsFavorito(Boolean esFavorito) { this.esFavorito = esFavorito; }

    public Long getTimestampCreacion() { return timestampCreacion; }
    public void setTimestampCreacion(Long timestampCreacion) { this.timestampCreacion = timestampCreacion; }
}
