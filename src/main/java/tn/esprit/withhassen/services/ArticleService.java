package tn.esprit.withhassen.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.withhassen.DTO.ArticleDTO;
import tn.esprit.withhassen.entities.Adresse;
import tn.esprit.withhassen.entities.Article;
import tn.esprit.withhassen.mapper.ArticleMapper;
import tn.esprit.withhassen.repositories.ArticleRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ArticleService implements IArticle {
    final ArticleRepository articlerepository;
    private final ArticleMapper articleMapper;

    @Override
   public Article addOrUpdateArticle(Article article){
        return articlerepository.save(article);
    }
    @Override
    public void deleteArticle(Long id){
        articlerepository.deleteById(id);
    }
    @Override
    public List<Article> getAllArticles(){
        return articlerepository.findAll();
    }
    @Override
    public Article getArticle(Long id){
        return articlerepository.findById(id).get();
    }

    public ArticleDTO getArticleDTO(Long id){
        Article article = articlerepository.findById(id).orElseThrow(() -> new RuntimeException("Article not found"));
        return articleMapper.articletoDTO(article);
    }


}
