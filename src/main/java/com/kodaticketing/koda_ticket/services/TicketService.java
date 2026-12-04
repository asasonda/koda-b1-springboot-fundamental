package com.kodaticketing.koda_ticket.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.kodaticketing.koda_ticket.dto.TicketRequest;
import com.kodaticketing.koda_ticket.models.Ticket;
import com.kodaticketing.koda_ticket.repositories.TicketRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class TicketService {
    private final TicketRepository repo;

    public Optional<Ticket> findById(long id){
        if(id <= 0){
            throw new IllegalArgumentException("Id tidak valid");
        }
        return repo.findById(id);
    }

    public List<Ticket> getAllTicket(){
        return repo.getAllTicket();
    }

    public Ticket addTicket(TicketRequest request){
        Ticket newTicket = new Ticket(request.id(), request.evenName(), request.price(), request.availableStock());
        boolean create = repo.addTicket(newTicket);
        if(!create){
            throw new IllegalArgumentException("Gagal membuat data");
        }

        return newTicket;
    }
}
