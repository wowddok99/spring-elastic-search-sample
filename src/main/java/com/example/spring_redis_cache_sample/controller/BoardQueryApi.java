package com.example.spring_redis_cache_sample.controller;

import com.example.spring_redis_cache_sample.dto.BoardDto.BoardResponseDto;
import com.example.spring_redis_cache_sample.service.BoardQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/boards")
@RequiredArgsConstructor
public class BoardQueryApi {

    private final BoardQueryService boardQueryService;

    @GetMapping("/{boardId}")
    public BoardResponseDto read(@PathVariable Long boardId) {
        return boardQueryService.findBoardById(boardId);
    }

    @GetMapping("/search")
    public List<BoardResponseDto> searchByTitle(@RequestParam("keyword") String keyword) {
        return boardQueryService.searchByTitle(keyword);
    }

    @GetMapping("/search/multi")
    public List<BoardResponseDto> searchByTitleOrContent(@RequestParam("keyword") String keyword) {
        return boardQueryService.searchByTitleOrContent(keyword);
    }
}