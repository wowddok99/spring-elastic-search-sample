package com.example.spring_redis_cache_sample.repository;

import com.example.spring_redis_cache_sample.document.BoardDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.List;

public interface BoardSearchRepository extends ElasticsearchRepository<BoardDocument, Long>, BoardSearchRepositoryCustom {

    List<BoardDocument> findByTitle(String keyword);
}