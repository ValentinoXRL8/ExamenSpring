package com.example.demoo.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record IniciarPartidaRequest(
        @NotNull(message = "El jugadorId es obligatorio")
        Long jugadorId,
        @DecimalMin(value = "0.01", message = "La apuesta debe ser mayor a 0")
        double apuesta
) {
}
