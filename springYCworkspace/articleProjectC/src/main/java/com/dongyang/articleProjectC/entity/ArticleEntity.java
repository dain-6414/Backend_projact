package com.dongyang.articleProjectC.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class ArticleEntity {
    @Id
    @GeneratedValue
    private Long id;
    @Column
    private String  title;
    @Column
    private String content;
}
