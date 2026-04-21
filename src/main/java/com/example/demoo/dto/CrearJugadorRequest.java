package com.example.demoo.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;

public record CrearJugadorRequest(
        @NotBlank(message = "El nombre es obligatorio")
        String nombre,
        @DecimalMin(value = "0.0", inclusive = true, message = "El saldo inicial no puede ser negativo")
        double saldo,
        boolean activo
) {
}
