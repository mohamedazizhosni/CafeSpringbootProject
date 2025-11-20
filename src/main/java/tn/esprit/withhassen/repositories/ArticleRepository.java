package tn.esprit.withhassen.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.withhassen.entities.Article;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {
}
