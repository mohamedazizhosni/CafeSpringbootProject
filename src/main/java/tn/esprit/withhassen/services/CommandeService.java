package tn.esprit.withhassen.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.withhassen.DTO.CommandeDTO;
import tn.esprit.withhassen.entities.Commande;
import tn.esprit.withhassen.repositories.CommandeRepository;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@AllArgsConstructor
public class CommandeService implements ICommande {
    final CommandeRepository commandeRepository;
    @Override
    public Commande addOrUpdateCommande(Commande commande) {
        return commandeRepository.save(commande);
    }
    @Override
    public Commande getCommandeById(Long id) {
        return commandeRepository.findById(id).get();
    }

    @Override
    public void deleteCommandeById(Long id) {
        commandeRepository.deleteById(id);
    }

    @Override
    public List<Commande> getAllCommande() {
        return commandeRepository.findAll();
    }
    public CommandeDTO convertToDTO(Commande commande) {
        CommandeDTO dto = new CommandeDTO();
        dto.setDate(commande.getDateCommande());
        dto.setStatCommande(commande.getStatusCommande());
        dto.setTotal(commande.getTotalCommande());
        return dto;
    }
    @Override
    public CommandeDTO GetCommandesById (Long id) {
        Commande commande = commandeRepository.findById(id).orElse(null);
        if (commande != null) {
            return convertToDTO(commande);
        }
        return null;
    }
}
