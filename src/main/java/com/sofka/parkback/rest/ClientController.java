package com.sofka.parkback.rest;

import com.sofka.parkback.entity.Client;
import com.sofka.parkback.service.ClientService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/client")
@RestController
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class ClientController {

    private final ClientService clientService;

    @GetMapping
    public List<Client> findAllClients(){
        return clientService.getAllClients();
    }

    @PostMapping
    public Client createClient(@RequestBody Client client) throws Exception {
        return clientService.saveClient(client);
    }

    @GetMapping("/{numberId}")
    public Client findClientByNumberId(@PathVariable String numberId){
        return clientService.getClientByNumberId(numberId);
    }

    @PutMapping("/addVisitClient/{numberId}")
    public Client addVisitToClient(@PathVariable String numberId){
        return clientService.addVisitClient(numberId);
    }

    @PutMapping("/changeStatus/{clientId}")
    public Boolean editStatusAttraction(@PathVariable Long clientId) {
        return clientService.updateStatusClient(clientId);
    }
}
