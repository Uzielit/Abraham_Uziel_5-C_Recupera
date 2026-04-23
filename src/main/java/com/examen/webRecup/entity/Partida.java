package com.examen.webRecup.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "Partida")
@Getter
@Setter
public class Partida {
    @Id
    @Column(name = "id")
    private Long id;
    @Column(name = "fecha")
    private String fecha;

    @Column(name="estado")
    private String estado;

    @ManyToOne
    @JoinColumn(name = "Jugador")
    private Partida jugador;

    @Column(name = "apuesta")
    private Double apuesta;
    /*
    id
fecha
estado (CREADA, EN_JUEGO, FINALIZADA)
jugador (ManyToOne)
     */

}
