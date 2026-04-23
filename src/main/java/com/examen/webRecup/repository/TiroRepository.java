package com.examen.webRecup.repository;


import com.examen.webRecup.entity.Jugador;
import com.examen.webRecup.entity.Tiro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TiroRepository extends JpaRepository<Tiro,Long> {

}
