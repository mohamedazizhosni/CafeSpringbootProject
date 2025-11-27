package tn.esprit.withhassen.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.withhassen.entities.Promotion;
import tn.esprit.withhassen.services.PromotionService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Promotion")
public class PromotionController {
    private PromotionService promotionService;
    @PostMapping("/post")
    public Promotion addOrUpdatePromotion(@RequestBody Promotion promotion) {
        return promotionService.addOrUpdatePromotion(promotion);
    }
    @DeleteMapping("/delete/{id}")
    public void deletePromotion(@PathVariable Long id ) {
        promotionService.deletePromotionById(id);
    }
    @GetMapping("/getall")
    public List<Promotion> getAllPromotion() {
        return promotionService.getAllPromotion();
    }
    @GetMapping("/getonepromotion/{id}")
    public Promotion getPromotionById(@PathVariable Long id) {
        return promotionService.getPromotionById(id);
    }
}
