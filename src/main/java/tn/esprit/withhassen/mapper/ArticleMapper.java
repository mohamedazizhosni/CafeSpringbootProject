package tn.esprit.withhassen.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.withhassen.DTO.ArticleDTO;
import tn.esprit.withhassen.entities.Article;

@Mapper(componentModel = "spring")
public interface ArticleMapper {
    @Mapping(target = "name", source = "nomArticle")
    @Mapping(target = "price", source ="prixArticle")
    @Mapping(target ="type",source ="typeArticle" )
    ArticleDTO articletoDTO(Article article);


}
