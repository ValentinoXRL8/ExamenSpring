package com.example.demoo;

import com.example.demoo.entity.Jugador;
import com.example.demoo.repository.JugadorRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemooApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemooApplication.class, args);
	}

	@Bean
	public org.springframework.boot.CommandLineRunner cargarDatosPrueba(JugadorRepository jugadorRepository) {
		return args -> {
			if (jugadorRepository.count() == 0) {
				Jugador jugador1 = new Jugador();
				jugador1.setNombre("Valen");
				jugador1.setSaldo(1000);
				jugador1.setActivo(true);
				jugadorRepository.save(jugador1);

				Jugador jugador2 = new Jugador();
				jugador2.setNombre("Ana");
				jugador2.setSaldo(500);
				jugador2.setActivo(true);
				jugadorRepository.save(jugador2);

				Jugador jugador3 = new Jugador();
				jugador3.setNombre("Luis");
				jugador3.setSaldo(100);
				jugador3.setActivo(false);
				jugadorRepository.save(jugador3);
			}
		};
	}

}
