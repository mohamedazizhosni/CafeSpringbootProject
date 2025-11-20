package tn.esprit.withhassen.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.withhassen.entities.CarteFidelite;

@Repository
public interface CarteFideliteRepository extends JpaRepository<CarteFidelite, Long> {
}
