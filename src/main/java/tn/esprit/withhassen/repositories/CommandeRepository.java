package tn.esprit.withhassen.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.withhassen.entities.Commande;

@Repository
public interface CommandeRepository extends JpaRepository<Commande, Long> {
}
