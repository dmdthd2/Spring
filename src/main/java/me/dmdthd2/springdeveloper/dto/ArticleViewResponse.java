package me.dmdthd2.springdeveloper.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import me.dmdthd2.springdeveloper.dao.Article;

import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
public class ArticleViewResponse {
    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ArticleViewResponse(Article article){
        this.id = article.getId(); //article.id는 안댐 프라이빗이라
        this.title= article.getTitle();
        this.content= article.getTitle();
        this.createdAt=getCreatedAt();
        this.updatedAt= article.getUpdatedAt();
    }

}
