package com.example.spring_redis_cache_sample.service;

import com.example.spring_redis_cache_sample.document.BoardDocument;
import com.example.spring_redis_cache_sample.dto.BoardDto.BoardResponseDto;
import com.example.spring_redis_cache_sample.entity.Board;
import com.example.spring_redis_cache_sample.mapper.BoardMapper;
import com.example.spring_redis_cache_sample.repository.BoardRepository;
import com.example.spring_redis_cache_sample.repository.BoardSearchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true) // 읽기 전용이므로 readOnly=true 최적화
public class BoardQueryService {

    private final BoardRepository boardRepository;
    private final BoardSearchRepository boardSearchRepository;
    private final BoardMapper boardMapper;

    public BoardResponseDto findBoardById(Long boardId) {
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new NoSuchElementException("Board not found. id=" + boardId));
        return boardMapper.toResponseDto(board);
    }

    public List<BoardResponseDto> searchByTitle(String keyword) {
        List<BoardDocument> documents = boardSearchRepository.findByTitle(keyword);
        return convertToResponseDtoList(documents);
    }

    public List<BoardResponseDto> searchByTitleOrContent(String keyword) {
        List<BoardDocument> documents = boardSearchRepository.findByTitleOrContent(keyword);
        return convertToResponseDtoList(documents);
    }

    /**
     * BoardDocument 리스트를 BoardResponseDto 리스트로 변환하는 메서드
     */
    private List<BoardResponseDto> convertToResponseDtoList(List<BoardDocument> documents) {
        return documents.stream()
                .map(boardMapper::toResponseDto)
                .collect(Collectors.toList());
    }
}