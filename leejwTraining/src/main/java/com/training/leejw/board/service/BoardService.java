package com.training.leejw.board.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.training.leejw.board.dto.BoardListDto;
import com.training.leejw.board.entity.Board;
import com.training.leejw.board.repository.BoardRepository;

@Service
public class BoardService {

	@Autowired
	private BoardRepository boardRepository;

	// 리스트 목록 조회
	public List<BoardListDto> getList() {

		// DB 엔티티 select 
		List<Board> boards = boardRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));

		// 엔티티 를 DTO 로 변환
		List<BoardListDto> result = new ArrayList<>();
		for (Board board : boards) {
			result.add(new BoardListDto(
					board.getId(), 
					board.getTitle(), 
					board.getWriter(), 
					board.getCreatedAt()));
		}

		return result;
	}
}
