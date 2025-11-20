package tn.esprit.withhassen.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.withhassen.entities.Commande;
import tn.esprit.withhassen.entities.Detail_Commande;
import tn.esprit.withhassen.repositories.Detail_CommandeRepository;

import java.util.List;
@Service
@AllArgsConstructor
public class DetailCommandeService implements IDetail_Commande{
    final Detail_CommandeRepository detail_commandeRepository;
    @Override
    public Detail_Commande addOrUpdateDetailCommande(Detail_Commande detail_commande) {
        return detail_commandeRepository.save(detail_commande);
    }

    @Override
    public Detail_Commande getDetailleCommandeById(Long id) {
        return detail_commandeRepository.findById(id).get();
    }

    @Override
    public void deleteDetailCommandeById(Long id) {
        detail_commandeRepository.deleteById(id);

    }

    @Override
    public List<Detail_Commande> getAllDetailleCommande() {
        return detail_commandeRepository.findAll();
    }
}
