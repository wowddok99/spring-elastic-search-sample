package com.example.spring_redis_cache_sample.controller;

import com.example.spring_redis_cache_sample.dto.BoardDto.BoardResponseDto;
import com.example.spring_redis_cache_sample.dto.BoardDto.CreateBoardRequestDto;
import com.example.spring_redis_cache_sample.dto.BoardDto.UpdateBoardRequestDto;
import com.example.spring_redis_cache_sample.service.BoardCommandService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/boards")
@RequiredArgsConstructor
public class BoardCommandApi {

    private final BoardCommandService boardCommandService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BoardResponseDto create(@RequestBody CreateBoardRequestDto request) {
        return boardCommandService.createBoard(request);
    }

    @PutMapping("/{boardId}")
    public BoardResponseDto update(@PathVariable Long boardId, @RequestBody UpdateBoardRequestDto request) {
        return boardCommandService.updateBoard(boardId, request);
    }

    @DeleteMapping("/{boardId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long boardId) {
        boardCommandService.deleteBoard(boardId);
    }
}