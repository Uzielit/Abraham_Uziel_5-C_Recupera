package com.examen.webRecup.controller;


import com.examen.webRecup.dto.HistorialDto;
import com.examen.webRecup.dto.JugadorDto;
import com.examen.webRecup.dto.PartidaDto;
import com.examen.webRecup.dto.RecargarSaldoDto;
import com.examen.webRecup.services.Juegoservices;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dados")
@CrossOrigin("*")
public class JuegoController {


    private final Juegoservices juegoservices;

    public  JuegoController(
            Juegoservices juegoservices
    ){
        this.juegoservices=juegoservices;
    }

    //Para 1
    @PostMapping("/principaliniciarPartida")
    public ResponseEntity<?> iniciarPartida(
            @RequestBody JugadorDto jugadorDto) {
        try {
            return ResponseEntity.ok(juegoservices.principaliniciarPartida(jugadorDto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

     //Para el 2


    //Para el 3
    @PostMapping()
    public ResponseEntity<?> secundariofinalizarPartidaManual (
            @RequestBody PartidaDto partidaDto
    ) {
        return ResponseEntity.ok(juegoservices.secundariofinalizarPartidaManual(
                partidaDto
        ));
    }

    //Para el 4
    @PostMapping("/secundariorecargarSaldo")
    public ResponseEntity<?> secundariorecargarSaldo(
            @RequestBody RecargarSaldoDto recargarSaldoDto) {
        return ResponseEntity.ok(juegoservices.secundariorecargarSaldo(
                recargarSaldoDto)
        );
    }

    //Para el 5
    @GetMapping("/simpleobtenerHistorialPartidas/{jugadorId}/historial")
    public ResponseEntity<?> simpleobtenerHistorialPartidas(
            @PathVariable HistorialDto historialDto) {
        return ResponseEntity.ok(
                juegoservices.simpleobtenerHistorialPartidas(
                        historialDto
                )
        );
    }
}
