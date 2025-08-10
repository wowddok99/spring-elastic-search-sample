package com.example.spring_redis_cache_sample.mapper;

import com.example.spring_redis_cache_sample.document.BoardDocument;
import com.example.spring_redis_cache_sample.dto.BoardDto.CreateBoardRequestDto;
import com.example.spring_redis_cache_sample.dto.BoardDto.BoardResponseDto;
import com.example.spring_redis_cache_sample.entity.Board;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BoardMapper {
    Board toEntity(CreateBoardRequestDto request);

    BoardDocument toDocument(Board board);

    BoardResponseDto toResponseDto(Board board);

    BoardResponseDto toResponseDto(BoardDocument document);
}
