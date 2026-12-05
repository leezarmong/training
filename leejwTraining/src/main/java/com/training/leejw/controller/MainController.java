package com.training.leejw.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/api")
public class MainController {

	/**
	 * 테스트 페이지 입니다.
	 * 
	 * @return
	 */
	@GetMapping("/index")
	public @ResponseBody Map<String, String> indexMap() {
		Map<String, String> resultMap = new HashMap<>();

		resultMap.put("message", "안녕하세요 반갑습니다.");
		return resultMap;
	}
}
