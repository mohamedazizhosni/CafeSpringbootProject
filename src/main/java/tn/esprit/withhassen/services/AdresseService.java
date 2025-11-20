package tn.esprit.withhassen.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.withhassen.entities.Adresse;
import tn.esprit.withhassen.repositories.AdresseRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class AdresseService implements IAdresse{

    final AdresseRepository adresseRepository;

    @Override
    public Adresse addOrUpdateAdresse(Adresse adresse) {
        return adresseRepository.save(adresse);
    }

    @Override
    public void deleteAdresse(Long id) {
        adresseRepository.deleteById(id);
    }

    @Override
    public List<Adresse> getAllAdresse() {
        return adresseRepository.findAll() ;
    }

    @Override
    public Adresse getAdresse(Long id) {
        return adresseRepository.findById(id).get() ;
    }
}
