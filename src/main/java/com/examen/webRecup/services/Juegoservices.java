package com.examen.webRecup.services;


import com.examen.webRecup.dto.HistorialDto;
import com.examen.webRecup.dto.JugadorDto;
import com.examen.webRecup.dto.PartidaDto;
import com.examen.webRecup.dto.RecargarSaldoDto;
import com.examen.webRecup.entity.Jugador;
import com.examen.webRecup.entity.Partida;
import com.examen.webRecup.entity.Tiro;
import com.examen.webRecup.repository.JugadorRepository;
import com.examen.webRecup.repository.PartidaRepository;
import com.examen.webRecup.repository.TiroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class Juegoservices {


    private final JugadorRepository jugadorRepository;

    private final PartidaRepository partidaRepository;
    private final TiroRepository tiroRepository;

    public Juegoservices (

            JugadorRepository jugadorRepository,
            PartidaRepository partidaRepository,
            TiroRepository tiroRepository

    ){

        this.jugadorRepository=jugadorRepository;
        this.partidaRepository=partidaRepository;
        this.tiroRepository=tiroRepository;
    }

      /*
    Primer servicio
    1. Servicio principaliniciarPartida(Long jugadorId, double apuesta) → ⭐ 35 pts
Debe hacer:
Validar que el jugador esté activo
Validar que tenga saldo suficiente
Descontar apuesta del saldo
Crear partida en estado EN_JUEGO
     */
    @Transactional
    public Partida principaliniciarPartida(JugadorDto request) {
        //Lo buscamos por Id ya encotrador inicio validaciones
        Jugador jugador = jugadorRepository.findById(request.jugadorId())
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));
        //Validar que el jugador esté activo
        if (!jugador.getActivo()) {
            throw new RuntimeException("Jugador no esta activo");
        }
        //Validar que tenga saldo suficiente
        if (jugador.getSaldo() < request.apuesta()) {
            throw new RuntimeException("Ups te quedaste sin saldo");
        }

        //Descontar apuesta del saldo
        var saldoDescontado = jugador.getSaldo()-request.apuesta();
            jugador.setSaldo(saldoDescontado);
        jugadorRepository.save(jugador);
        Partida partida = new Partida();
        partida.setFecha(partida.getFecha());
        partida.setEstado("EN-JUEGO");
        partida.setApuesta(request.apuesta());

        return partidaRepository.save(partida);
    }
/*

2. Servicio principal (flujo de juego)realizarTiro(Long partidaId) → ⭐ 35 pts
Debe:
Generar 2 valores aleatorios (1–6) random.nextInt(6) + 1;
Calcular suma
👉 Regla del juego (simple tipo casino):
Si suma == 7 o 11 → gana
Si suma == 2, 3 o 12 → pierde
Otro caso → continúa (no finaliza partida)
👉 Si gana:
estado partida → FINALIZADA
jugador gana el doble de la apuesta
👉 Si pierde:
estado partida → FINALIZADA
👉 Guardar el tiro

 */
public Tiro realizarTiro(Long partidaId) {
    Partida partida = partidaRepository.findById(partidaId)
            .orElseThrow(() -> new RuntimeException("Partida no encontrada"));

    if (!"Jugando".equals(partida.getEstado())) {
        throw new RuntimeException("No hay partida en juego");
    }
}

    /*
    3. Servicio secundariofinalizarPartidaManual(Long partidaId) → ⭐ 15 pts
Permite cerrar una partida que quedó en curso
Cambia estado a FINALIZADA
     */

    @Transactional
    public Partida secundariofinalizarPartidaManual(
        PartidaDto partidaDto
    ){
        Partida partida = partidaRepository.findById(partidaDto.partidaId())
                .orElseThrow(() -> new RuntimeException("Partida no encontrada"));

        partida.setEstado("Terminada");
        return partidaRepository.save(partida);

    }


    /*
    4. Servicio secundariorecargarSaldo(Long jugadorId, double monto) → ⭐ 10 pts
Suma saldo al jugador
     */
    @Transactional
    public Jugador secundariorecargarSaldo(
            RecargarSaldoDto recargarSaldoDto
    ) {
        Jugador jugador = jugadorRepository.findById(recargarSaldoDto.jugadorId())
                .orElseThrow(() -> new RuntimeException("No se encontro el jugador"));

        jugador.setSaldo(jugador.getSaldo() + recargarSaldoDto.monto());

        return jugadorRepository.save(jugador);
    }


    /*
    5. Servicio simpleobtenerHistorialPartidas(Long jugadorId) → ⭐ 10 pts
Lista partidas del jugador
     */
    @Transactional(readOnly = true)
    public List<Partida> simpleobtenerHistorialPartidas(HistorialDto historialDto) {
        return partidaRepository.findByJugadorId(historialDto.jugadorId());

    }


}
