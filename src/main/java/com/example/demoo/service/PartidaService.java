package com.example.demoo.service;

import com.example.demoo.dto.PartidaResponse;
import com.example.demoo.dto.TiroResponse;
import com.example.demoo.entity.EstadoPartida;
import com.example.demoo.entity.Jugador;
import com.example.demoo.entity.Partida;
import com.example.demoo.entity.Tiro;
import com.example.demoo.repository.JugadorRepository;
import com.example.demoo.repository.PartidaRepository;
import com.example.demoo.repository.TiroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class PartidaService {

    private final PartidaRepository partidaRepository;
    private final TiroRepository tiroRepository;
    private final JugadorRepository jugadorRepository;
    private final JugadorService jugadorService;
    private final Random random = new Random();

    @Transactional
    public PartidaResponse iniciarPartida(Long jugadorId, double apuesta) {
        Jugador jugador = jugadorService.obtenerEntidad(jugadorId);

        if (!jugador.isActivo()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El jugador no esta activo");
        }
        if (jugador.getSaldo() < apuesta) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El jugador no tiene saldo suficiente");
        }

        jugador.setSaldo(jugador.getSaldo() - apuesta);
        jugadorRepository.save(jugador);

        Partida partida = new Partida();
        partida.setFecha(LocalDateTime.now());
        partida.setEstado(EstadoPartida.EN_JUEGO);
        partida.setApuesta(apuesta);
        partida.setJugador(jugador);

        return toResponse(partidaRepository.save(partida));
    }

    @Transactional
    public TiroResponse realizarTiro(Long partidaId) {
        Partida partida = obtenerPartidaEnCurso(partidaId);

        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;
        int suma = dado1 + dado2;

        boolean gana = suma == 7 || suma == 11;
        boolean pierde = suma == 2 || suma == 3 || suma == 12;

        Tiro tiro = new Tiro();
        tiro.setPartida(partida);
        tiro.setValorDado1(dado1);
        tiro.setValorDado2(dado2);
        tiro.setSuma(suma);
        tiro.setEsGanador(gana);

        if (gana) {
            partida.setEstado(EstadoPartida.FINALIZADA);
            Jugador jugador = partida.getJugador();
            jugador.setSaldo(jugador.getSaldo() + (partida.getApuesta() * 2));
            jugadorRepository.save(jugador);
        } else if (pierde) {
            partida.setEstado(EstadoPartida.FINALIZADA);
        }

        partidaRepository.save(partida);
        return toTiroResponse(tiroRepository.save(tiro));
    }

    @Transactional
    public PartidaResponse finalizarPartidaManual(Long partidaId) {
        Partida partida = obtenerPartida(partidaId);
        partida.setEstado(EstadoPartida.FINALIZADA);
        return toResponse(partidaRepository.save(partida));
    }

    @Transactional(readOnly = true)
    public List<PartidaResponse> obtenerHistorialPartidas(Long jugadorId) {
        jugadorService.obtenerEntidad(jugadorId);
        return partidaRepository.findByJugadorId(jugadorId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public Partida obtenerPartida(Long partidaId) {
        return partidaRepository.findById(partidaId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Partida no encontrada con id: " + partidaId
                ));
    }

    private Partida obtenerPartidaEnCurso(Long partidaId) {
        Partida partida = obtenerPartida(partidaId);
        if (partida.getEstado() == EstadoPartida.FINALIZADA) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La partida ya esta finalizada");
        }
        return partida;
    }

    private PartidaResponse toResponse(Partida partida) {
        List<TiroResponse> tiros = partida.getTiros()
                .stream()
                .map(this::toTiroResponse)
                .toList();

        return new PartidaResponse(
                partida.getId(),
                partida.getFecha(),
                partida.getEstado(),
                partida.getApuesta(),
                partida.getJugador().getId(),
                tiros
        );
    }

    private TiroResponse toTiroResponse(Tiro tiro) {
        return new TiroResponse(
                tiro.getId(),
                tiro.getValorDado1(),
                tiro.getValorDado2(),
                tiro.getSuma(),
                tiro.isEsGanador()
        );
    }
}
