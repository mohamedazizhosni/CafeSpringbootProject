package tn.esprit.withhassen.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.withhassen.entities.Adresse;

@Repository
public interface AdresseRepository extends JpaRepository<Adresse, Long> {
}
