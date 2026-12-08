package com.dongyang.articleProjectC.controller;

import com.dongyang.articleProjectC.dto.ArticleDTO;
import com.dongyang.articleProjectC.entity.ArticleEntity;
import com.dongyang.articleProjectC.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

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
        ArticleEntity an=dto.toEntity();
        ArticleEntity afterAn = articleRepository.save(an);
        // 2. 레파지토리.save( );
        // articleRepository.save(an);
        return "redirect:/article/"+afterAn.getId();
    }

    @GetMapping("/article/{id}")
    public String show(@PathVariable("id") Long id, Model mo){
        ArticleEntity an = articleRepository.findById(id).orElse(null);
        mo.addAttribute("resultAn", an);
        mo.addAttribute("myName", "이다인");
        return "articles/show";
    }
}



