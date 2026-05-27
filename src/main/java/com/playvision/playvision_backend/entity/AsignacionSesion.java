package com.playvision.playvision_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "asignaciones_sesion")
public class AsignacionSesion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sesion_id", nullable = false)
    private SesionEntrenamiento sesion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "jugadora_id", nullable = false)
    private Jugadora jugadora;

    public AsignacionSesion() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public SesionEntrenamiento getSesion() { return sesion; }
    public void setSesion(SesionEntrenamiento sesion) { this.sesion = sesion; }

    public Jugadora getJugadora() { return jugadora; }
    public void setJugadora(Jugadora jugadora) { this.jugadora = jugadora; }
}
