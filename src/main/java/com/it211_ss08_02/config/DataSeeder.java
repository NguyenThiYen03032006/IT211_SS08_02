package com.it211_ss08_02.config;

import com.it211_ss08_02.model.entity.Flight;
import com.it211_ss08_02.repository.FlightRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
@RequiredArgsConstructor
public class DataSeeder {

    private final FlightRepository flightRepository;

    @Bean
    CommandLineRunner seedFlights() {
        return args -> {
            if (flightRepository.count() == 0) {
                flightRepository.save(Flight.builder()
                        .flightNumber("VN123")
                        .departureTime(LocalDateTime.now().plusDays(2))
                        .availableSeats(10)
                        .build());

                flightRepository.save(Flight.builder()
                        .flightNumber("VN456")
                        .departureTime(LocalDateTime.now().plusHours(12))
                        .availableSeats(5)
                        .build());
            }
        };
    }
}
