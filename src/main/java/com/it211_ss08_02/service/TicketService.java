package com.it211_ss08_02.service;

import com.it211_ss08_02.model.dto.BookTicketRequest;
import com.it211_ss08_02.model.dto.TicketResponse;

public interface TicketService {

    TicketResponse bookTicket(BookTicketRequest request);

    TicketResponse cancelTicket(Long ticketId);
}
