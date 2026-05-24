package com.it211_ss08_02.repository;

import com.it211_ss08_02.model.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface FlightRepository extends JpaRepository<Flight, Long> {

    Optional<Flight> findByFlightNumber(String flightNumber);

    @Query("select f from Flight f where f.flightNumber = :flightNumber and f.availableSeats > 0")
    Optional<Flight> findBookableFlight(@Param("flightNumber") String flightNumber);

    @Query(value = "select * from flights f where f.id = :flightId and timestampdiff(HOUR, current_timestamp(), f.departure_time) < 24", nativeQuery = true)
    Optional<Flight> findFlightDepartingWithin24Hours(@Param("flightId") Long flightId);
}

