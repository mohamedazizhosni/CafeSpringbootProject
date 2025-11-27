package tn.esprit.withhassen.services;

import tn.esprit.withhassen.DTO.CommandeDTO;
import tn.esprit.withhassen.entities.Commande;

import java.util.List;

public interface ICommande {
    Commande addOrUpdateCommande(Commande commande);
    Commande getCommandeById(Long id);
    void deleteCommandeById(Long id);
    List<Commande> getAllCommande();
    CommandeDTO GetCommandesById (Long id);
}
