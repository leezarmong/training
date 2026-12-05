package com.training.leejw.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.training.leejw.board.dto.BoardListDto;
import com.training.leejw.board.service.BoardService;

@RequestMapping("/api/board")
@Controller
public class BoardController {

	@Autowired
	private BoardService boardService;

	/**
	 * 보드 리스트
	 * @return
	 */
	@GetMapping
	public @ResponseBody List<BoardListDto> boardList() {

		return boardService.getList();
	}
}
