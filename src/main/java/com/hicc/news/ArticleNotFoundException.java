package com.hicc.news;

public class ArticleNotFoundException extends RuntimeException {
    public ArticleNotFoundException() {
        super("해당 기사를 찾을 수 없습니다.");
    }
}