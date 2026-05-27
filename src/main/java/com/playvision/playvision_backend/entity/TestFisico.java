package com.playvision.playvision_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "test_fisico")
public class TestFisico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrenador_id")
    private Entrenador entrenador;

    @Column(name = "jugadora_id")
    private Long jugadoraId;

    private String tipo;

    @Column(name = "nombre_custom")
    private String nombreCustom;

    private Double valor;
    private String unidad;
    private Long fecha;

    @Column(columnDefinition = "TEXT")
    private String notas;

    public TestFisico() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Entrenador getEntrenador() { return entrenador; }
    public void setEntrenador(Entrenador entrenador) { this.entrenador = entrenador; }

    public Long getJugadoraId() { return jugadoraId; }
    public void setJugadoraId(Long jugadoraId) { this.jugadoraId = jugadoraId; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getNombreCustom() { return nombreCustom; }
    public void setNombreCustom(String nombreCustom) { this.nombreCustom = nombreCustom; }

    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }

    public String getUnidad() { return unidad; }
    public void setUnidad(String unidad) { this.unidad = unidad; }

    public Long getFecha() { return fecha; }
    public void setFecha(Long fecha) { this.fecha = fecha; }

    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }
}
