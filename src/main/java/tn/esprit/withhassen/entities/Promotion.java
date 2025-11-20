package tn.esprit.withhassen.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Promotion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idPromotion;
    String pourcentagePromo;
    LocalDate dateDebitPromo;
    LocalDate dateFinPromo;
    @ManyToMany(mappedBy = "promotion")
    Set<Article> articles;
}
