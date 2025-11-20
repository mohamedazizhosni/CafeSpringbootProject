package tn.esprit.withhassen.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.withhassen.entities.Commande;
import tn.esprit.withhassen.services.CommandeService;

import java.util.List;

@RestController
@RequestMapping
@AllArgsConstructor
public class CommandeController {
    final CommandeService commandeService;
    @PostMapping("/addCommande")
    public Commande addOrUpdateCommande(@RequestBody Commande commande) {
        return commandeService.addOrUpdateCommande(commande);
    }
    @DeleteMapping("/delete/{id}")
    public void deleteCommande(@PathVariable Long id) {
        commandeService.deleteCommandeById(id);
    }
    @GetMapping("/getallCommande")
    public List<Commande> getAllCommande() {
        return commandeService.getAllCommande();
    }
    @GetMapping("/getOneCommande/{id}")
    public Commande getOneCommande(@PathVariable Long id) {
        return commandeService.getCommandeById(id);
    }
}
