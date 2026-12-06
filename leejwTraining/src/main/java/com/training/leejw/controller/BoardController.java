package com.training.leejw.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.training.leejw.board.dto.BoardDto;
import com.training.leejw.board.service.BoardService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequestMapping("/api/board")
@Controller
public class BoardController {

	@Autowired
	private BoardService boardService;

	/**
	 * 보드 리스트
	 * 
	 * @return
	 */
	@GetMapping
	public @ResponseBody List<BoardDto> boardList() {
		log.info("게시글 목록 조회 요청.");

		return boardService.getList();
	}

	/**
	 * 글 등록 POST /api/board body: {"title":"...", "writer":"...", "content":"..."}
	 *
	 * [Spring] @PostMapping : POST 방식 요청을 받는다 - 클래스의 @RequestMapping("/api/board")
	 * + 여기 경로 없음 → POST /api/board - 같은 주소 /api/board 라도 GET 은 boardList(), POST 는
	 * boardSave() 로 나뉜다
	 *
	 * [Spring] @RequestBody : 요청 body 의 JSON 을 자바 객체로 바꿔서 받는다 - Jackson 이 new
	 * BoardDto() → setTitle(), setWriter(), setContent() 순서로 채운다 - 이게 없으면 JSON 을 못
	 * 읽어서 dto 안의 값이 전부 null 이 된다
	 *
	 * [Spring] @ResponseBody : 반환값을 화면 이름이 아니라 응답 데이터로 보낸다 (Long → 숫자 4)
	 */
	@PostMapping("/save")
	public @ResponseBody Long boardSave(@RequestBody BoardDto boardDto) {
		log.info("게시글 등록 - title={}, writer={}", boardDto.getTitle(), boardDto.getWriter());

		return boardService.save(boardDto); // 저장된 새 글 번호를 그대로 응답
	}
}
