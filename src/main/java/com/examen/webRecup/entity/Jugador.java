package com.examen.webRecup.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.rmi.server.UID;

@Entity
@Table(name = "Jugador")
@Getter
@Setter
public class Jugador {
    @Id
    @Column(name = "id")
   // @GeneratedValue()
    private Long Id;
    @Column(name = "nombre")
    private String Nombre;
    @Column(name = "saldo")
    private Double Saldo;
    @Column (name = "activo")
    private Boolean activo;

@Column(name = "apuesta")
private Double apuesta;
    /*
    id
nombre
saldo
activo (boolean)
     */
}
