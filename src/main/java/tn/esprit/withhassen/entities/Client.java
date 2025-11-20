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
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idClient;
    String nom;
    String prenom;
    LocalDate dateNaissance;

    @OneToOne()
    CarteFidelite carteFidelite;
    @OneToOne()
    Adresse adresse;
    @OneToMany(mappedBy ="client" )
    Set<Commande> commandes;



}
