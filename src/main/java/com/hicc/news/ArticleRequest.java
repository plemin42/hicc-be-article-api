package com.hicc.news;

import jakarta.validation.constraints.*;

public class ArticleRequest {
    @NotBlank(message = "title은 필수입니다.")
    @Size(max = 100, message = "title은 100자 이하여야 합니다.")
    private String title;

    @NotBlank(message = "content는 필수입니다.")
    @Size(max = 5000, message = "content는 5000자 이하여야 합니다.")
    private String content;

    @NotBlank(message = "author는 필수입니다.")
    @Size(max = 30, message = "author는 30자 이하여야 합니다.")
    private String author;

    @NotNull(message = "category는 필수입니다.")
    @Pattern(regexp = "TECH|SOCIETY|CULTURE", message = "category는 TECH, SOCIETY, CULTURE 중 하나여야 합니다.")
    private String category;

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}