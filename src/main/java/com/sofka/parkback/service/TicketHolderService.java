package com.sofka.parkback.service;

import com.sofka.parkback.entity.Client;
import com.sofka.parkback.entity.TicketHolder;
import com.sofka.parkback.repository.ClientRepository;
import com.sofka.parkback.repository.TicketHolderRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class TicketHolderService {
    private final TicketHolderRepository ticketHolderRepository;
    private final ClientRepository clientRepository;

    public List<TicketHolder> getAllTicketHolders(){
        return ticketHolderRepository.findAll();
    }

    public boolean tryBuyTicket(String numberId, Integer numberOfTickets){
        try {
            Client dbClient = clientRepository.findClientByNumberId(numberId);
            dbClient.setNumberOfTickets(dbClient.getNumberOfTickets() + numberOfTickets);
            clientRepository.save(dbClient);
            return true;
        } catch (Error error) {
            return false;
        }
    }

    public boolean updateStatusTicketHolder (Long ticketHolderId) {
        try {
            Optional<TicketHolder> dbTicketHolder = ticketHolderRepository.findById(ticketHolderId);
            if (dbTicketHolder.get().getIsActive().equals(0)) {
                dbTicketHolder.get().setIsActive(1);
            } else {
                dbTicketHolder.get().setIsActive(0);
            }
            ticketHolderRepository.save(dbTicketHolder.get());
            return true;
        } catch (Error error) {
            return false;
        }
    }
}
