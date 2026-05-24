package com.it211_ss08_02.service;

import com.it211_ss08_02.model.dto.BookTicketRequest;
import com.it211_ss08_02.model.dto.TicketResponse;
import com.it211_ss08_02.model.entity.Flight;
import com.it211_ss08_02.model.entity.Ticket;
import com.it211_ss08_02.repository.FlightRepository;
import com.it211_ss08_02.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {

    private static final String BOOKED = "BOOKED";
    private static final String CANCELED = "CANCELED";

    private final FlightRepository flightRepository;
    private final TicketRepository ticketRepository;

    @Override
    @Transactional
    public TicketResponse bookTicket(BookTicketRequest request) {
        Flight flight = flightRepository.findBookableFlight(request.getFlightNumber())
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy chuyến bay hoặc chuyến bay đã hết vé"));

        Ticket ticket = Ticket.builder()
                .passengerName(request.getPassengerName())
                .flight(flight)
                .status(BOOKED)
                .build();

        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        flightRepository.save(flight);

        Ticket savedTicket = ticketRepository.save(ticket);
        return toResponse(savedTicket);
    }

    @Override
    @Transactional
    public TicketResponse cancelTicket(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy vé cần hủy"));

        if (CANCELED.equals(ticket.getStatus())) {
            throw new IllegalStateException("Vé này đã bị hủy trước đó");
        }

        ticket.setStatus(CANCELED);
        Flight flight = ticket.getFlight();
        flight.setAvailableSeats(flight.getAvailableSeats() + 1);
        flightRepository.save(flight);

        Ticket savedTicket = ticketRepository.save(ticket);
        return toResponse(savedTicket);
    }

    private TicketResponse toResponse(Ticket ticket) {
        return TicketResponse.builder()
                .ticketId(ticket.getId())
                .passengerName(ticket.getPassengerName())
                .flightNumber(ticket.getFlight().getFlightNumber())
                .status(ticket.getStatus())
                .availableSeats(ticket.getFlight().getAvailableSeats())
                .build();
    }
}
