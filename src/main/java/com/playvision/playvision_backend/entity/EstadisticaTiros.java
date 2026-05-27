package com.playvision.playvision_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "estadisticas_tiros")
public class EstadisticaTiros {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "jugadora_id", nullable = false)
    private Jugadora jugadora;

    @Column(name = "tiros_libres")
    private Double tirosLibres;

    @Column(name = "tiros_campo")
    private Double tirosCampo;

    @Column(name = "tiros_triple")
    private Double tirosTriple;

    public EstadisticaTiros() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Jugadora getJugadora() { return jugadora; }
    public void setJugadora(Jugadora jugadora) { this.jugadora = jugadora; }

    public Double getTirosLibres() { return tirosLibres; }
    public void setTirosLibres(Double tirosLibres) { this.tirosLibres = tirosLibres; }

    public Double getTirosCampo() { return tirosCampo; }
    public void setTirosCampo(Double tirosCampo) { this.tirosCampo = tirosCampo; }

    public Double getTirosTriple() { return tirosTriple; }
    public void setTirosTriple(Double tirosTriple) { this.tirosTriple = tirosTriple; }
}
