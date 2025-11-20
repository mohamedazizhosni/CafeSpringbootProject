package tn.esprit.withhassen.services;

import tn.esprit.withhassen.entities.Commande;
import tn.esprit.withhassen.entities.Detail_Commande;

import java.util.List;

public interface IDetail_Commande {
    Detail_Commande addOrUpdateDetailCommande(Detail_Commande detail_commande);
    Detail_Commande getDetailleCommandeById(Long id);
    void deleteDetailCommandeById(Long id);
    List<Detail_Commande> getAllDetailleCommande();
}
