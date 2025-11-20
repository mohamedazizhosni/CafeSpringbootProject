package tn.esprit.withhassen.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CarteFidelite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idCartefidelite;
    int pointsAccumules;
    LocalDate dateCreation;

    @OneToOne(mappedBy = "carteFidelite")
    Client client;

}
