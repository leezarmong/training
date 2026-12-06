package com.training.leejw.board.service;

import java.util.ArrayList;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.training.leejw.board.dto.BoardDto;
import com.training.leejw.board.entity.Board;
import com.training.leejw.board.repository.BoardRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class BoardService {

	@Autowired
	private BoardRepository boardRepository;

	/**
	 * 리스트 불러오기
	 * 
	 * @return
	 */
	public List<BoardDto> getList() {

		// DB 엔티티 select
		List<Board> boards = boardRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));

		// 엔티티 를 DTO 로 변환
		List<BoardDto> result = new ArrayList<>();
		for (Board board : boards) {
			result.add(new BoardDto(board.getId(), board.getTitle(), board.getWriter(), board.getCreatedAt()));
		}

		return result;
	}

	// 글 등록
	// [Spring] @Transactional : 이 메서드 전체를 하나의 트랜잭션으로 묶는다
	// - 끝까지 성공하면 COMMIT, 중간에 예외가 나면 ROLLBACK
	// - import 는 org.springframework.transaction.annotation.Transactional (jakarta
	// 것 말고 스프링 것)
	/**
	 * 
	 * @param dto
	 * @return
	 */
	@Transactional
	public Long save(BoardDto dto) {

		// 1) DTO → 엔티티 : 화면에서 받은 값을 Board 에 옮겨 담는다
		// id, createdAt 은 안 넣는다 → DB 가 만든다
		Board board = new Board();
		board.setTitle(dto.getTitle());
		board.setWriter(dto.getWriter());
		board.setContent(dto.getContent());

		// 2) 저장 : JpaRepository 가 물려준 save() → INSERT INTO board (title, writer,
		// content) VALUES (?, ?, ?)
		// 저장이 끝나면 DB 가 만든 id 가 board 객체에 채워진다
		Board saved = boardRepository.save(board);

		// 3) 새 글 번호 반환 (화면에서 "저장 완료" 확인용)
		return saved.getId();
	}
}
