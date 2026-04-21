package com.example.demoo.controller;

import com.example.demoo.dto.IniciarPartidaRequest;
import com.example.demoo.dto.PartidaResponse;
import com.example.demoo.dto.TiroResponse;
import com.example.demoo.service.PartidaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/partidas")
@RequiredArgsConstructor
public class PartidaController {

    private final PartidaService partidaService;

    @PostMapping("/iniciar")
    @ResponseStatus(HttpStatus.CREATED)
    public PartidaResponse iniciarPartida(@Valid @RequestBody IniciarPartidaRequest request) {
        return partidaService.iniciarPartida(request.jugadorId(), request.apuesta());
    }

    @PostMapping("/{partidaId}/tiro")
    public TiroResponse realizarTiro(@PathVariable Long partidaId) {
        return partidaService.realizarTiro(partidaId);
    }

    @PatchMapping("/{partidaId}/finalizar")
    public PartidaResponse finalizarPartidaManual(@PathVariable Long partidaId) {
        return partidaService.finalizarPartidaManual(partidaId);
    }
}
