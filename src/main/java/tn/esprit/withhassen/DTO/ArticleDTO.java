package tn.esprit.withhassen.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.withhassen.entities.TypeArticle;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ArticleDTO {
    String name;
    float price;
    TypeArticle type;
}
