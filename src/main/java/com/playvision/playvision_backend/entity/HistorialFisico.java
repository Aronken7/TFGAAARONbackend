package com.playvision.playvision_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "historial_fisico")
public class HistorialFisico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrenador_id")
    private Entrenador entrenador;

    @Column(name = "jugadora_id")
    private Long jugadoraId;

    private Long fecha;

    @Column(name = "condicion_fisica")
    private String condicionFisica;

    private Double peso;
    private Double altura;

    @Column(name = "masa_grasa")
    private Double masaGrasa;

    @Column(name = "masa_muscular")
    private Double masaMuscular;

    private Double envergadura;

    @Column(name = "altura_sentado")
    private Double alturaSentado;

    @Column(name = "perimetro_brazo")
    private Double perimetroBrazo;

    @Column(name = "perimetro_cintura")
    private Double perimetroCintura;

    @Column(name = "perimetro_muslo")
    private Double perimetroMuslo;

    @Column(name = "perimetro_cadera")
    private Double perimetroCadera;

    @Column(name = "perimetro_pecho")
    private Double perimetroPecho;

    @Column(name = "salto_vertical")
    private Double saltoVertical;

    @Column(name = "salto_horizontal")
    private Double saltoHorizontal;

    @Column(name = "sprint_10m")
    private Double sprint10m;

    @Column(columnDefinition = "TEXT")
    private String observaciones;

    public HistorialFisico() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Entrenador getEntrenador() { return entrenador; }
    public void setEntrenador(Entrenador entrenador) { this.entrenador = entrenador; }

    public Long getJugadoraId() { return jugadoraId; }
    public void setJugadoraId(Long jugadoraId) { this.jugadoraId = jugadoraId; }

    public Long getFecha() { return fecha; }
    public void setFecha(Long fecha) { this.fecha = fecha; }

    public String getCondicionFisica() { return condicionFisica; }
    public void setCondicionFisica(String condicionFisica) { this.condicionFisica = condicionFisica; }

    public Double getPeso() { return peso; }
    public void setPeso(Double peso) { this.peso = peso; }

    public Double getAltura() { return altura; }
    public void setAltura(Double altura) { this.altura = altura; }

    public Double getMasaGrasa() { return masaGrasa; }
    public void setMasaGrasa(Double masaGrasa) { this.masaGrasa = masaGrasa; }

    public Double getMasaMuscular() { return masaMuscular; }
    public void setMasaMuscular(Double masaMuscular) { this.masaMuscular = masaMuscular; }

    public Double getEnvergadura() { return envergadura; }
    public void setEnvergadura(Double envergadura) { this.envergadura = envergadura; }

    public Double getAlturaSentado() { return alturaSentado; }
    public void setAlturaSentado(Double alturaSentado) { this.alturaSentado = alturaSentado; }

    public Double getPerimetroBrazo() { return perimetroBrazo; }
    public void setPerimetroBrazo(Double perimetroBrazo) { this.perimetroBrazo = perimetroBrazo; }

    public Double getPerimetroCintura() { return perimetroCintura; }
    public void setPerimetroCintura(Double perimetroCintura) { this.perimetroCintura = perimetroCintura; }

    public Double getPerimetroMuslo() { return perimetroMuslo; }
    public void setPerimetroMuslo(Double perimetroMuslo) { this.perimetroMuslo = perimetroMuslo; }

    public Double getPerimetroCadera() { return perimetroCadera; }
    public void setPerimetroCadera(Double perimetroCadera) { this.perimetroCadera = perimetroCadera; }

    public Double getPerimetroPecho() { return perimetroPecho; }
    public void setPerimetroPecho(Double perimetroPecho) { this.perimetroPecho = perimetroPecho; }

    public Double getSaltoVertical() { return saltoVertical; }
    public void setSaltoVertical(Double saltoVertical) { this.saltoVertical = saltoVertical; }

    public Double getSaltoHorizontal() { return saltoHorizontal; }
    public void setSaltoHorizontal(Double saltoHorizontal) { this.saltoHorizontal = saltoHorizontal; }

    public Double getSprint10m() { return sprint10m; }
    public void setSprint10m(Double sprint10m) { this.sprint10m = sprint10m; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}
