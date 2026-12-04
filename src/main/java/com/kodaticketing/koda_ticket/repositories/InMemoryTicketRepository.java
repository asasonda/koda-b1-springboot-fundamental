package com.kodaticketing.koda_ticket.repositories;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.kodaticketing.koda_ticket.models.Ticket;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Repository 
public class InMemoryTicketRepository implements TicketRepository {
    private final Logger log = LoggerFactory.getLogger(InMemoryTicketRepository.class);

    private final ConcurrentMap<Long, Ticket> tickets = new ConcurrentHashMap<>(
        Map.of(
            1L, new Ticket(1, "Konser Nyanyi", new BigDecimal("82000"), 40)
        )
    );

    @PostConstruct 
    void initSeedData(){
        log.info("Ticketing repository di initialization", tickets.size());
    }

    @PreDestroy
    public void shutDown(){
        log.info("Ticket dihentikan");
    }

    @Override
    public List<Ticket> getAllTicket() {
       return tickets.values().stream().toList();
    }

    @Override
    public Optional<Ticket> findById(long id) {
        return Optional.ofNullable(tickets.get(id));
    }

    @Override
    public boolean addTicket(Ticket ticket) { 
        return tickets.putIfAbsent(ticket.id(), ticket) == null;
    }
    
}
