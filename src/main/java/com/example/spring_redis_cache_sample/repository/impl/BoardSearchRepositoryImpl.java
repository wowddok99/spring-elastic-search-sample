package com.example.spring_redis_cache_sample.repository.impl;

import com.example.spring_redis_cache_sample.document.BoardDocument;
import com.example.spring_redis_cache_sample.repository.BoardSearchRepositoryCustom;
import lombok.RequiredArgsConstructor;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.query.Query;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class BoardSearchRepositoryImpl implements BoardSearchRepositoryCustom {

    private final ElasticsearchOperations elasticsearchOperations;

    @Override
    public List<BoardDocument> findByTitleOrContent(String keyword) {
        Query query = NativeQuery.builder()
                .withQuery(q -> q
                        .multiMatch(mm -> mm
                                .fields("title", "content") // 검색할 필드 지정
                                .query(keyword)
                        )
                )
                .build();

        var searchHits = elasticsearchOperations.search(query, BoardDocument.class);

        return searchHits.stream()
                .map(SearchHit::getContent)
                .collect(Collectors.toList());
    }
}