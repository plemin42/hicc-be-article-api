package com.hicc.news;

import java.time.Instant;
import jakarta.persistence.*;

@Entity
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(nullable = false, length = 5000)
    private String content;

    @Column(nullable = false, length = 30)
    private String author;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    protected Article() { }

    public Article(String title, String content,
                   String author, String category, Instant now) {
        this.title = title;
        this.content = content;
        this.author = author;
        this.category = category;
        this.createdAt = now;
        this.updatedAt = now;
    }

    public void update(String title, String content,
                       String author, String category, Instant now) {
        this.title = title;
        this.content = content;
        this.author = author;
        this.category = category;
        this.updatedAt = now;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}