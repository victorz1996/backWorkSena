package com.sofka.parkback.service;

import com.sofka.parkback.entity.Attraction;
import com.sofka.parkback.entity.Client;
import com.sofka.parkback.repository.ClientRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    public Client saveClient(Client client) throws Exception {
        Client dbClient = clientRepository.findClientByNumberId(client.getNumberId());
        if(dbClient == null) {
            client.setNumberOfTickets(0);
            client.setNumberOfVisits(1);
            return clientRepository.save(client);
        }
        throw new Exception("El cliente ya existe");
    }

    public Client getClientByNumberId(String numberId){
        Client dbClient = clientRepository.findClientByNumberId(numberId);
        if(dbClient != null){
            return clientRepository.save(dbClient);
        }
        return clientRepository.findClientByNumberId(numberId);
    }

    public Client addVisitClient(String numberId) {
        Client dbClient = clientRepository.findClientByNumberId(numberId);
        dbClient.setNumberOfVisits(dbClient.getNumberOfVisits() + 1);
        return clientRepository.save(dbClient);
    }

    public Boolean updateStatusClient (Long clientId) {
        try {
            Optional<Client> dbClient = clientRepository.findById(clientId);
            if (dbClient.get().getIsActive().equals(false)) {
                dbClient.get().setIsActive(true);
            } else {
                dbClient.get().setIsActive(false);
            }
            clientRepository.save(dbClient.get());
            return true;
        } catch (Error error) {
            return false;
        }
    }
}
