package com.example.spring_redis_cache_sample.repository;

import com.example.spring_redis_cache_sample.document.BoardDocument;

import java.util.List;

public interface BoardSearchRepositoryCustom {

    List<BoardDocument> findByTitleOrContent(String keyword);
}