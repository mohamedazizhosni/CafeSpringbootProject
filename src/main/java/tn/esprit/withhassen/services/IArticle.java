package tn.esprit.withhassen.services;

import tn.esprit.withhassen.entities.Adresse;
import tn.esprit.withhassen.entities.Article;

import java.util.List;

public interface IArticle {
    Article addOrUpdateArticle(Article article);
    void deleteArticle(Long id);
    List<Article> getAllArticles();
    Article getArticle(Long id);

}
