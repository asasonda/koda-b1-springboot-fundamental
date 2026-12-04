package com.kodaticketing.koda_ticket.dto;

import java.math.BigDecimal;

// import jakarta.validation.constraints.Positive;
// import lombok.Data;

public record TicketRequest(
    long id,
    String evenName,
    BigDecimal price,
    int availableStock
){}
