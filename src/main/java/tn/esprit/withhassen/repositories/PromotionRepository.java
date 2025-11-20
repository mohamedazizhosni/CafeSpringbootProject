package tn.esprit.withhassen.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.withhassen.entities.Promotion;

@Repository
public interface PromotionRepository extends JpaRepository<Promotion, Long> {
}
