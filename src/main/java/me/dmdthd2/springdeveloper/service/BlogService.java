package me.dmdthd2.springdeveloper.service;

import lombok.RequiredArgsConstructor;
import me.dmdthd2.springdeveloper.dao.Article;
import me.dmdthd2.springdeveloper.dto.AddArticleRequest;
import me.dmdthd2.springdeveloper.repository.BlogRepositroy;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BlogService {
    private final BlogRepositroy blogRepositroy;

    public Article save(AddArticleRequest articleRequest){
        return blogRepositroy.save(articleRequest.toEntity());
    }
}
