package com.it211_ss08_02.aspect;

import com.it211_ss08_02.model.dto.BookTicketRequest;
import com.it211_ss08_02.model.entity.ErrorLog;
import com.it211_ss08_02.model.entity.Flight;
import com.it211_ss08_02.model.entity.Ticket;
import com.it211_ss08_02.repository.ErrorLogRepository;
import com.it211_ss08_02.repository.FlightRepository;
import com.it211_ss08_02.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Around;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Locale;
import java.util.NoSuchElementException;

@Aspect
@Component
@RequiredArgsConstructor
public class BookingAspect {

    private static final String BOOKED = "BOOKED";

    private final ErrorLogRepository errorLogRepository;
    private final TicketRepository ticketRepository;
    private final FlightRepository flightRepository;

    @Around("execution(* com.example.bai2.service.TicketService.bookTicket(..))")
    public Object sanitizePassengerName(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        BookTicketRequest request = (BookTicketRequest) args[0];

        String flightNumber = request.getFlightNumber() == null ? null : request.getFlightNumber().trim();
        String passengerName = request.getPassengerName() == null ? null : request.getPassengerName().trim();

        if (passengerName != null) {
            passengerName = passengerName.replaceAll("\\s+", " ").toUpperCase(Locale.ROOT);
        }

        args[0] = new BookTicketRequest(flightNumber, passengerName);
        return joinPoint.proceed(args);
    }

    @Before("execution(* com.example.bai2.service.TicketService.cancelTicket(..)) && args(ticketId)")
    public void blockLateCancel(Long ticketId) {

        Ticket ticket = ticketRepository.findByIdAndStatusWithFlight(ticketId, BOOKED)
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy vé đang ở trạng thái BOOKED"));

        Flight flight = ticket.getFlight();
        boolean isWithin24Hours = flightRepository.findFlightDepartingWithin24Hours(flight.getId()).isPresent();
        if (isWithin24Hours) {
            throw new RuntimeException("Không được hủy vé khi còn dưới 24 giờ trước giờ bay");
        }
    }

    @AfterThrowing(pointcut = "within(com.example.bai2.controller..*) || within(com.example.bai2.service..*)", throwing = "ex")
    public void saveErrorLog(JoinPoint joinPoint, Throwable ex) {
        ErrorLog errorLog = ErrorLog.builder()
                .timestamp(LocalDateTime.now())
                .methodName(joinPoint.getSignature().toShortString())
                .exceptionMessage(ex.getMessage())
                .build();
        errorLogRepository.save(errorLog);
    }
}

