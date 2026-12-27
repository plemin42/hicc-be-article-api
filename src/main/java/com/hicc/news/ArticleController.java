package com.hicc.news;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
public class ArticleController {
    private final ArticleService service;

    public ArticleController(ArticleService service) {
        this.service = service;
    }

    @GetMapping("/api/articles")
    public ArticleListResponse getAll() {
        return new ArticleListResponse(service.findAll());
    }

    @GetMapping("/api/articles/{id}")
    public Article getOne(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping("/api/articles")
    @ResponseStatus(HttpStatus.CREATED)
    public Article create(@Valid @RequestBody ArticleRequest request) {
        return service.create(request);
    }

    @PutMapping("/api/articles/{id}")
    public Article update(@PathVariable Long id, @Valid @RequestBody ArticleRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/api/articles/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}