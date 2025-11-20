package tn.esprit.withhassen.services;

import tn.esprit.withhassen.entities.Detail_Commande;
import tn.esprit.withhassen.entities.Promotion;

import java.util.List;

public interface IPromotion {
    Promotion addOrUpdatePromotion(Promotion promotion);
    Promotion getPromotionById(Long id);
    void deletePromotionById(Long id);
    List<Promotion> getAllPromotion();
}
