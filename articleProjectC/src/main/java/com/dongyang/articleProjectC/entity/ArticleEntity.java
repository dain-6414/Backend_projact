package com.dongyang.articleProjectC.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name="board")
public class ArticleEntity {
    @Id
    @GeneratedValue
    private Long id;
    @Column
    private String title;
    @Column
    private String content;

    public ArticleEntity(String title, String content) {
        this.title = title;
        this.content = content;
    }


}
