package com.it211_ss08_02.controller;

import com.it211_ss08_02.model.dto.BookTicketRequest;
import com.it211_ss08_02.model.dto.TicketResponse;
import com.it211_ss08_02.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PostMapping("/book")
    public ResponseEntity<TicketResponse> bookTicket(@Valid @RequestBody BookTicketRequest request) {
        if (request.getPassengerName() == null || request.getPassengerName().isBlank()) {
            throw new IllegalArgumentException("Tên hành khách không được để trống");
        }
        return ResponseEntity.ok(ticketService.bookTicket(request));
    }

    @PostMapping("/cancel/{ticketId}")
    public ResponseEntity<TicketResponse> cancelTicket(@PathVariable Long ticketId) {
        return ResponseEntity.ok(ticketService.cancelTicket(ticketId));
    }
}
