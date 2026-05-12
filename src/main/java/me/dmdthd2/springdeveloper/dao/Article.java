package me.dmdthd2.springdeveloper.dao;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)//엔티티가 저장/수정될 때 생성일, 수정일 같은 값을 자동으로 넣어주는 감시자 연결
public class Article {
    /*
        id(bigint, not null, pk)
        title(varchar(255), not null)
        content(varchar(255), not null)`
    */
    @Id
    @Column(name = "id", updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    private Long id;

    @Column(name="title", nullable = false)
    private String title;

    @Column(name="content",nullable = false)
    private String content;

    @CreatedDate
    @Column(name="createdAt")
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name="updatedAt")
    private LocalDateTime updatedAt;

    @Builder
    public Article(String title,String content){
        this.title= title;
        this.content=content;
    }
    public void update(String title,String content){
        this.title=title;
        this.content= content;
    }

}
