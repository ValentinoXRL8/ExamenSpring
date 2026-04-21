package com.example.demoo.dto;

import com.example.demoo.entity.EstadoPartida;

import java.time.LocalDateTime;
import java.util.List;

public record PartidaResponse(
        Long id,
        LocalDateTime fecha,
        EstadoPartida estado,
        double apuesta,
        Long jugadorId,
        List<TiroResponse> tiros
) {
}
