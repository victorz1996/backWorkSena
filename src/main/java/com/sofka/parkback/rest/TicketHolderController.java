package com.sofka.parkback.rest;

import com.sofka.parkback.entity.TicketHolder;
import com.sofka.parkback.service.TicketHolderService;
import lombok.AllArgsConstructor;
import org.springframework.data.relational.core.sql.In;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/ticket-holder")
@RestController
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class TicketHolderController {

    private final TicketHolderService ticketHolderService;

    @GetMapping
    public List<TicketHolder> findAllTicketHolders(){
        return ticketHolderService.getAllTicketHolders();
    }

    @PutMapping("/{numberId}/{numberOfTickets}")
    public boolean buyTicket(@PathVariable String numberId,@PathVariable Integer numberOfTickets) {
        return ticketHolderService.tryBuyTicket(numberId, numberOfTickets);
    }

    @PutMapping("/changeStatus/{ticketHolderId}")
    public boolean editStatusTicketHolder(@PathVariable Long ticketHolderId) {
        return ticketHolderService.updateStatusTicketHolder(ticketHolderId);
    }
}
