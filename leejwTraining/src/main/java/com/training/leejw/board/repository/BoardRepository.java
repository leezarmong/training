package com.training.leejw.board.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.training.leejw.board.entity.Board;


/*
 * Repository = DB 접근 담당 (MyBatis 의 Mapper 역할)
 *
 * JpaRepository<Board, Long>
 *   Board : 이 리포지토리가 다루는 엔티티
 *   Long  : 그 엔티티의 @Id(PK) 타입
 *
 * 인터페이스만 만들면 스프링이 실행할 때 구현 클래스를 자동으로 만들어서 빈(Bean)으로 등록한다.
 * 그래서 @Repository 어노테이션도, 구현 클래스도, SQL 도 직접 안 써도 된다.
 */

//@Repository
public interface BoardRepository extends JpaRepository<Board, Long>{

	// 아무것도 안 써도 아래 메서드를 바로 쓸 수 있다 (JpaRepository 가 제공)
	//   findAll()            → SELECT * FROM board
	//   findAll(Sort)        → SELECT * FROM board ORDER BY ...
	//   findById(id)         → SELECT * FROM board WHERE id = ?
	//   save(board)          → INSERT 또는 UPDATE
	//   deleteById(id)       → DELETE FROM board WHERE id = ?
	//   count()              → SELECT COUNT(*) FROM board

}
