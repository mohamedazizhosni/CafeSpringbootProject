package tn.esprit.withhassen.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.withhassen.entities.StatusCommande;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CommandeDTO {
    private StatusCommande statCommande;
    private float Total;
    private LocalDate date;
}
