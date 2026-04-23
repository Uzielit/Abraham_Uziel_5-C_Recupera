package com.examen.webRecup.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tiro")
@Getter
@Setter
public class Tiro {
    @Id
    private Long Id;

    @Column(name = "valorDado1")
    private Double valorDado1;

    @Column(name = "valorDado2")
    private Double valorDado2;

    @Column(name = "suma")
    private Double suma;

    @Column(name = "esGanador")
    private Boolean esGanador;

    @ManyToOne
    @JoinColumn(name = "Partida")
    private Tiro partida;

    /*
    id
partida (ManyToOne)
valorDado1
valorDado2
suma
esGanador (boolean)
     */
}
