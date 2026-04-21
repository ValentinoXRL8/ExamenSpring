package com.example.demoo.dto;

public record TiroResponse(
        Long id,
        int valorDado1,
        int valorDado2,
        int suma,
        boolean esGanador
) {
}
