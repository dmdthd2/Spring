package me.dmdthd2.springdeveloper.controller;

import lombok.RequiredArgsConstructor;
import me.dmdthd2.springdeveloper.dao.Article;
import me.dmdthd2.springdeveloper.dto.ArticleResponse;
import me.dmdthd2.springdeveloper.dto.ArticleViewResponse;
import me.dmdthd2.springdeveloper.service.BlogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@RequiredArgsConstructor
@Controller
public class BlogViewController {
//    @Autowired
    private final BlogService blogService;

    @GetMapping("/articles")
    public String getArticles(Model model){
        List<ArticleResponse> articles=blogService.findAll().stream().map(ArticleResponse::new).toList();

        model.addAttribute("articles",articles);
        return "articleList";

    }
    @GetMapping("/articles/{id}")
    public String getAtricle(@PathVariable Long id,Model model){
        Article article = blogService.findById(id);
        model.addAttribute("article",new ArticleViewResponse(article));
        return "article";
    }
}
