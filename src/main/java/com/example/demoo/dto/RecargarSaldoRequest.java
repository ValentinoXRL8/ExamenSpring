package com.example.demoo.dto;

import jakarta.validation.constraints.DecimalMin;

public record RecargarSaldoRequest(
        @DecimalMin(value = "0.01", message = "El monto debe ser mayor a 0")
        double monto
) {
}
