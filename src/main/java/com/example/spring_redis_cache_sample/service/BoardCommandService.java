package com.example.spring_redis_cache_sample.service;

import com.example.spring_redis_cache_sample.dto.BoardDto.BoardResponseDto;
import com.example.spring_redis_cache_sample.dto.BoardDto.CreateBoardRequestDto;
import com.example.spring_redis_cache_sample.dto.BoardDto.UpdateBoardRequestDto;
import com.example.spring_redis_cache_sample.entity.Board;
import com.example.spring_redis_cache_sample.mapper.BoardMapper;
import com.example.spring_redis_cache_sample.repository.BoardRepository;
import com.example.spring_redis_cache_sample.repository.BoardSearchRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class BoardCommandService {

    private final BoardRepository boardRepository;
    private final BoardSearchRepository boardSearchRepository;
    private final BoardMapper boardMapper;

    public BoardResponseDto createBoard(CreateBoardRequestDto request) {
        Board newBoard = boardMapper.toEntity(request);
        Board savedBoard = boardRepository.save(newBoard);
        boardSearchRepository.save(boardMapper.toDocument(savedBoard));

        log.info("[Elasticsearch] 게시글 저장 성공 - id={}, title='{}'", savedBoard.getId(), savedBoard.getTitle());
        return boardMapper.toResponseDto(savedBoard);
    }

    public BoardResponseDto updateBoard(Long boardId, UpdateBoardRequestDto request) {
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new NoSuchElementException("Board not found. id=" + boardId));

        board.update(request.title(), request.content());
        boardSearchRepository.save(boardMapper.toDocument(board));

        log.info("[Elasticsearch] 게시글 갱신 성공 - id={}, title='{}'", boardId, board.getTitle());
        return boardMapper.toResponseDto(board);
    }

    public void deleteBoard(Long boardId) {
        boardRepository.deleteById(boardId);
        boardSearchRepository.deleteById(boardId);

        log.info("[Elasticsearch] 게시글 삭제 성공 - id={}", boardId);
    }
}