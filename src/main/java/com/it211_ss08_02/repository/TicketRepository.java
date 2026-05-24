package com.it211_ss08_02.repository;

import com.it211_ss08_02.model.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    Optional<Ticket> findByIdAndStatus(Long id, String status);

    // Lấy cả Flight đi kèm để aspect kiểm tra giờ bay ngay trên dữ liệu đã nạp.
    @Query("select t from Ticket t join fetch t.flight where t.id = :ticketId and t.status = :status")
    Optional<Ticket> findByIdAndStatusWithFlight(@Param("ticketId") Long ticketId, @Param("status") String status);
}

