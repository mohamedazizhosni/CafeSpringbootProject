package tn.esprit.withhassen.controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.withhassen.entities.Client;
import tn.esprit.withhassen.services.ClientService;

import java.util.List;

@RestController
@RequestMapping("/Client")
@AllArgsConstructor


public class ClientController {
    final ClientService clientService;
    @PostMapping("/add")
    public Client addOrUpdateClient(@RequestBody Client client){
        return clientService.addOrUpdateClient(client);
    }
    @DeleteMapping("/delete/{id}")
    public void deleteClient(@PathVariable Long id){
        clientService.deleteClient(id);
    }
    @GetMapping("/getAll")
    public List<Client> getAllClients(){
        return clientService.getAllClients();
    }
    @GetMapping("/getById/{id}")
    public Client getClientById(@PathVariable Long id){
        return clientService.getClient(id);
    }
}
