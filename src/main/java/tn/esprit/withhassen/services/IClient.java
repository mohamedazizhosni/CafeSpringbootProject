package tn.esprit.withhassen.services;

import tn.esprit.withhassen.entities.Client;

import java.util.List;

public interface IClient {
    Client addOrUpdateClient(Client client);
    void deleteClient(Long id);
    Client getClient(Long id);
    List<Client> getAllClients();
}
