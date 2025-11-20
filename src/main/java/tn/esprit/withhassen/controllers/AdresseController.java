package tn.esprit.withhassen.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.withhassen.entities.Adresse;
import tn.esprit.withhassen.services.AdresseService;

import java.util.List;

@RestController
@RequestMapping("/Adresse")
@AllArgsConstructor


public class AdresseController {
    final AdresseService adresseService;

    @PostMapping("/add")
    public Adresse addOrUpdateAdresse(@RequestBody Adresse adresse){
        return adresseService.addOrUpdateAdresse(adresse);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteAdresse(@PathVariable Long id){
        adresseService.deleteAdresse(id);
    }
    @GetMapping("/getAll")
    public List<Adresse> getAllAdresse(){
        return adresseService.getAllAdresse();

    }
    @GetMapping("/GetByID/{id}")
    public Adresse getAdresse(@PathVariable Long id){
        return adresseService.getAdresse(id);

    }


}
