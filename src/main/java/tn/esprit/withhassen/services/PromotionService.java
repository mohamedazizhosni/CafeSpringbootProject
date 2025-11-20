package tn.esprit.withhassen.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.withhassen.entities.Promotion;
import tn.esprit.withhassen.repositories.PromotionRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class PromotionService implements IPromotion {
    final PromotionRepository promotionRepository;

    @Override
    public Promotion addOrUpdatePromotion(Promotion promotion) {
        return promotionRepository.save(promotion);
    }

    @Override
    public Promotion getPromotionById(Long id) {
        return promotionRepository.findById(id).get();
    }

    @Override
    public void deletePromotionById(Long id) {
        promotionRepository.deleteById(id);

    }

    @Override
    public List<Promotion> getAllPromotion() {
        return promotionRepository.findAll();
    }
}
