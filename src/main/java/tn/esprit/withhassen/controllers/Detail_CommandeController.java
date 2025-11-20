package tn.esprit.withhassen.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.withhassen.entities.Detail_Commande;
import tn.esprit.withhassen.services.DetailCommandeService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/DetailCommande")
public class Detail_CommandeController {
    final DetailCommandeService detailCommandeService;
    @PostMapping("/add")
    public Detail_Commande addOrUpdate(@RequestBody Detail_Commande detail_commande) {
        return detailCommandeService.addOrUpdateDetailCommande(detail_commande);
    }
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        detailCommandeService.deleteDetailCommandeById(id);
    }
    @GetMapping("get")
    public List<Detail_Commande> getDetailCommandes() {
        return detailCommandeService.getAllDetailleCommande();
    }
    @GetMapping("getonedetail/{id}")
    public Detail_Commande getDetailCommandeById(@PathVariable Long id) {
        return detailCommandeService.getDetailleCommandeById(id);
    }

}
