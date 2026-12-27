package com.hicc.news;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ArticleService {
    private final ArticleRepository repository;

    public ArticleService(ArticleRepository repository) {
        this.repository = repository;
    }

    public List<Article> findAll() {
        return repository.findAllByOrderByIdDesc();
    }

    public Article findById(Long id) {
        Article article = repository.findById(id).orElse(null);
        if (article == null) {
            throw new ArticleNotFoundException();
        }
        return article;
    }

    public Article create(ArticleRequest request) {
        Instant now = Instant.now().truncatedTo(ChronoUnit.SECONDS);
        Article article = new Article(request.getTitle(), request.getContent(),
                request.getAuthor(), request.getCategory(), now);
        return repository.save(article);
    }

    public Article update(Long id, ArticleRequest request) {
        Article article = findById(id);
        Instant now = Instant.now().truncatedTo(ChronoUnit.SECONDS);
        article.update(request.getTitle(), request.getContent(),
                request.getAuthor(), request.getCategory(), now);
        return repository.save(article);
    }

    public void delete(Long id) {
        Article article = findById(id);
        repository.delete(article);
    }
}