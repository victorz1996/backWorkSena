package com.sofka.parkback.service;

import com.sofka.parkback.entity.Attraction;
import com.sofka.parkback.entity.Client;
import com.sofka.parkback.entity.TicketHolder;
import com.sofka.parkback.repository.AttractionRepository;
import com.sofka.parkback.repository.ClientRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@AllArgsConstructor
public class AttractionService {
    private final AttractionRepository attractionRepository;
    private final ClientRepository clientRepository;

    public List<Attraction> getAllAttractions() {
        return attractionRepository.findAll();
    }

    public Boolean visitAttraction(String numberId, Long attractionId) {
        try {
            Optional<Attraction> dbAttraction = attractionRepository.findById(attractionId);
            dbAttraction.get().setNumberOfVisits(dbAttraction.get().getNumberOfVisits() + 1);
            attractionRepository.save(dbAttraction.get());
            Client dbClient = clientRepository.findClientByNumberId(numberId);
            dbClient.setNumberOfTickets(dbClient.getNumberOfTickets() - 1);
            clientRepository.save(dbClient);
            return true;
        } catch (Error error) {
            return false;
        }

    }

    public Attraction editAttraction (Attraction attraction){
        return attractionRepository.save(attraction);
    }

    public Boolean updateStatusAttraction (Long attractionId) {
        try {
            Optional<Attraction> dbAttraction = attractionRepository.findById(attractionId);
            if (dbAttraction.get().getIsActive().equals(false)) {
                dbAttraction.get().setIsActive(true);
            } else {
                dbAttraction.get().setIsActive(false);
            }
            attractionRepository.save(dbAttraction.get());
            return true;
        } catch (Error error) {
            return false;
        }
    }
}
