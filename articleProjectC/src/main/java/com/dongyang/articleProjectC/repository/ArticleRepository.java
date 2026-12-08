package com.dongyang.articleProjectC.repository;

import com.dongyang.articleProjectC.entity.ArticleEntity;
import org.springframework.data.repository.CrudRepository;

public interface ArticleRepository extends CrudRepository<ArticleEntity, Long> {
    
}
