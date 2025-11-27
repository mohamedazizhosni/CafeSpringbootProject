package tn.esprit.withhassen.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.withhassen.DTO.ArticleDTO;
import tn.esprit.withhassen.entities.Article;
import tn.esprit.withhassen.services.ArticleService;

import java.util.List;
@RestController
@RequestMapping("/Article")
@AllArgsConstructor
public class ArticleController  {
    final ArticleService articleService;
    @PostMapping("/add")
    public Article AddOrUpdateArticle( @RequestBody Article article) {
        return articleService.addOrUpdateArticle(article);
    }
    @DeleteMapping("/delete/{id}")
    public void DeleteArticle( @PathVariable Long id) {
        articleService.deleteArticle(id);
    }
    @GetMapping("/getall")
    public List<Article> getAllArticle() {
        return articleService.getAllArticles();
    }
    @GetMapping("/getById/{id}")
    public Article getArticleById(@PathVariable Long id) {
        return articleService.getArticle(id);
    }
    @GetMapping("/get/{id}")
    public ArticleDTO getArticleDTO(@PathVariable Long id) {
        return articleService.getArticleDTO(id);
    }
}
