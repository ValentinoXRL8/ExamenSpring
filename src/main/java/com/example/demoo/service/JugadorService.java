package com.example.demoo.service;

import com.example.demoo.dto.CrearJugadorRequest;
import com.example.demoo.dto.JugadorResponse;
import com.example.demoo.entity.Jugador;
import com.example.demoo.repository.JugadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class JugadorService {

    private final JugadorRepository jugadorRepository;

    @Transactional
    public JugadorResponse crearJugador(CrearJugadorRequest request) {
        Jugador jugador = new Jugador();
        jugador.setNombre(request.nombre());
        jugador.setSaldo(request.saldo());
        jugador.setActivo(request.activo());

        return toResponse(jugadorRepository.save(jugador));
    }

    @Transactional
    public JugadorResponse recargarSaldo(Long jugadorId, double monto) {
        Jugador jugador = obtenerEntidad(jugadorId);
        jugador.setSaldo(jugador.getSaldo() + monto);
        return toResponse(jugadorRepository.save(jugador));
    }

    @Transactional(readOnly = true)
    public Jugador obtenerEntidad(Long jugadorId) {
        return jugadorRepository.findById(jugadorId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Jugador no encontrado con id: " + jugadorId
                ));
    }

    public JugadorResponse toResponse(Jugador jugador) {
        return new JugadorResponse(
                jugador.getId(),
                jugador.getNombre(),
                jugador.getSaldo(),
                jugador.isActivo()
        );
    }
}
