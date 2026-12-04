package com.kodaticketing.koda_ticket.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.kodaticketing.koda_ticket.models.Ticket;

@Repository 
public interface TicketRepository{
    List<Ticket> getAllTicket();
    Optional<Ticket> findById(long id);
    boolean addTicket(Ticket ticket);
}
