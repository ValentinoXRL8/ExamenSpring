package com.example.demoo.dto;

public record JugadorResponse(
        Long id,
        String nombre,
        double saldo,
        boolean activo
) {
}
