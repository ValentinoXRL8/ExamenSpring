package com.example.demoo.controller;

import com.example.demoo.dto.CrearJugadorRequest;
import com.example.demoo.dto.JugadorResponse;
import com.example.demoo.dto.PartidaResponse;
import com.example.demoo.dto.RecargarSaldoRequest;
import com.example.demoo.service.JugadorService;
import com.example.demoo.service.PartidaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/jugadores")
@RequiredArgsConstructor
public class JugadorController {

    private final JugadorService jugadorService;
    private final PartidaService partidaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JugadorResponse crearJugador(@Valid @RequestBody CrearJugadorRequest request) {
        return jugadorService.crearJugador(request);
    }

    @PostMapping("/{jugadorId}/recargar")
    public JugadorResponse recargarSaldo(@PathVariable Long jugadorId,
                                         @Valid @RequestBody RecargarSaldoRequest request) {
        return jugadorService.recargarSaldo(jugadorId, request.monto());
    }

    @GetMapping("/{jugadorId}/partidas")
    public List<PartidaResponse> obtenerHistorial(@PathVariable Long jugadorId) {
        return partidaService.obtenerHistorialPartidas(jugadorId);
    }
}
