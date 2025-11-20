package tn.esprit.withhassen.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.withhassen.entities.Detail_Commande;

@Repository
public interface Detail_CommandeRepository extends JpaRepository<Detail_Commande, Long> {
}
