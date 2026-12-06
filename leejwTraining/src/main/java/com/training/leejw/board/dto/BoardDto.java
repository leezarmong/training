package com.training.leejw.board.dto;

import java.time.LocalDateTime;

/*
 * 게시판 목록 DTO (Lombok 없이 직접 작성한 일반 클래스)
 *   화면(Vue)에 보낼 목록 데이터만 담는다. content(본문)는 목록에 필요 없어서 뺐다.
 *   JSON: {"id":1, "title":"...", "writer":"...", "createdAt":"2026-12-05T10:00:00"}
 */
public class BoardDto {

	private Long id;                    // 글 번호
	private String title;               // 제목
	private String writer;              // 작성자
	private LocalDateTime createdAt;    // 작성일
	private String content;

	// 기본 생성자 (JSON 라이브러리 등에서 쓸 수 있게 둔다)
	public BoardDto() {
	}

	// 전체 값을 받는 생성자
	public BoardDto(Long id, String title, String writer, LocalDateTime createdAt) {
		this.id = id;
		this.title = title;
		this.writer = writer;
		this.createdAt = createdAt;
	}

	// getter: 스프링이 JSON 으로 바꿀 때 getter 로 값을 읽는다 (getter 가 없으면 JSON 에 안 나간다)
	public Long getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public String getWriter() {
		return writer;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public String getContent () {
		return content;
	}

	// setter: 값을 바꿀 일이 있을 때 사용
	public void setId(Long id) {
		this.id = id;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public void setWriter(String writer) {
		this.writer = writer;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public void setContent(String content) {
		this.content = content;
	}
}
