package com.examen.webRecup.repository;

import com.examen.webRecup.entity.Partida;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PartidaRepository extends JpaRepository<Partida,Long> {
    List<Partida> findByJugadorId(Long historialDto);

}
