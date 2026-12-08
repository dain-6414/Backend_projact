package com.dongyang.articleProjectC.controller;

import com.dongyang.articleProjectC.dto.ArticleDTO;
import com.dongyang.articleProjectC.entity.ArticleEntity;
import com.dongyang.articleProjectC.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ArticleController {
    @Autowired
    private ArticleRepository articleRepository;

    @GetMapping("/article/new")
    public String newArticleForm(){
        return "articles/new";
    }

    @PostMapping("/article/new")
    public String newArticleForm(ArticleDTO dto){

        // 1. dto -> ArticleEntity
        ArticleEntity an = dto.toEntity();
        // 2. 레파지토리.save( );
        articleRepository.save(an);
        return "";
    }
}



