package com.kodaticketing.koda_ticket.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kodaticketing.koda_ticket.dto.TicketRequest;
import com.kodaticketing.koda_ticket.dto.TicketResponse;
import com.kodaticketing.koda_ticket.models.Ticket;
import com.kodaticketing.koda_ticket.services.TicketService;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/v1/ticket")

public class TicketController {
    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<TicketResponse>> getAll() {
        List<TicketResponse> responses = service.getAllTicket().stream().map(TicketResponse::from).toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("{id}")
    public ResponseEntity<TicketResponse> findById(@PathVariable("id") long id) {
        if(id <= 0){
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.of(service.findById(id).map(TicketResponse::from));
    }

    @PostMapping
    public ResponseEntity<TicketResponse> addTicket(@RequestBody TicketRequest request) {
        Ticket create = service.addTicket(request);
        TicketResponse response = TicketResponse.from(create);
        URI location = URI.create("/api/v1/ticket" + create.id());
        return ResponseEntity.created(location).body(response);
    }
    
    
    
}
