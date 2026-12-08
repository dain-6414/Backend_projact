package com.dongyang.articleProjectC.dto;

import com.dongyang.articleProjectC.entity.ArticleEntity;

public class ArticleDTO {
    private String title;
    private String content;

    public ArticleEntity toEntity(){
       return new ArticleEntity(title, content);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
