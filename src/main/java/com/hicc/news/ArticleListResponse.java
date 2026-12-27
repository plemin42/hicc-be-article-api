package com.hicc.news;

import java.util.List;

public class ArticleListResponse {
    private List<Article> articles;
    private int total;

    public ArticleListResponse(List<Article> articles) {
        this.articles = articles;
        this.total = articles.size();
    }

    public List<Article> getArticles() { return articles; }
    public int getTotal() { return total; }
}