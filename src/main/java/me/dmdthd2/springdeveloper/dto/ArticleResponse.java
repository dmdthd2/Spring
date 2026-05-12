package me.dmdthd2.springdeveloper.dto;

import lombok.Getter;
import me.dmdthd2.springdeveloper.dao.Article;


@Getter
public class ArticleResponse {
    private final String title;
    private final String content;
    private final Long id;

    public ArticleResponse(Article article){
        this.id=article.getId();
        this.title= article.getTitle();
        this.content= article.getContent();
    }


}

