package com.training.leejw.board.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//JPA 가 관리하는 곳 엔티티 라고 표시
@Entity

// 테이블 이름 설정
@Table(name = "board")
@Getter
@Setter

//[Lombok] 매개변수 없는 기본 생성자 생성.(protected)
//변경 후
//[Lombok] 매개변수 없는 기본 생성자 생성 (public)
//JPA 가 DB 에서 읽을 때 사용 + Service 에서 new Board() 로 새 글을 만들 때 사용
@NoArgsConstructor
public class Board {

	// PK
	@Id

	// 상용자 아이디
	// PK 를 DB 가 만들도록 명령
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	// 타이틀 (제목)
	// not null, varchar 200
	@Column(nullable = false, length = 200)
	private String title;

	// 작성자
	// not null, varchar 200
	@Column(nullable = false, length = 200)
	private String writer;

	// 내용
	// 컬럼 타입을 TEXT 로 지
	@Column(columnDefinition = "TEXT")
	private String content;

	@Column(name = "created_at", // DB 컬럼 이름 (자바는 createdAt, DB 는 created_at)
			nullable = false, insertable = false, // INSERT 할 때 이 값은 안 보냄 → DB DEFAULT(CURRENT_TIMESTAMP) 사용
			updatable = false)
	private LocalDateTime createdAt;

}
