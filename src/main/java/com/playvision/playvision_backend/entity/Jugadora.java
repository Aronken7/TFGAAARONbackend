package com.playvision.playvision_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "jugadoras")
public class Jugadora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrenador_id", nullable = false)
    private Entrenador entrenador;

    @Column(nullable = false)
    private String nombre;

    private String posicion;
    private String rol;

    @Column(name = "condicion_fisica")
    private String condicionFisica;

    private Integer numero;

    public Jugadora() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Entrenador getEntrenador() { return entrenador; }
    public void setEntrenador(Entrenador entrenador) { this.entrenador = entrenador; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getPosicion() { return posicion; }
    public void setPosicion(String posicion) { this.posicion = posicion; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public String getCondicionFisica() { return condicionFisica; }
    public void setCondicionFisica(String condicionFisica) { this.condicionFisica = condicionFisica; }

    public Integer getNumero() { return numero; }
    public void setNumero(Integer numero) { this.numero = numero; }
}
