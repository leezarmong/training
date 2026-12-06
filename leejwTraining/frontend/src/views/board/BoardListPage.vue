<template>
	<div class="board">
		<!-- 제목 줄: 왼쪽 제목 · 오른쪽 글쓰기 버튼 -->
		<div class="board-head">
			<div>
				<h1>게시판</h1>
				<p class="sub">전체 <strong>{{ boards.length }}</strong>건</p>
			</div>

			<!--
			router-link : vue-router 의 링크 (JSP 의 <a href> 와 비슷)
			to="/board/write" → 클릭하면 새로고침 없이 글쓰기 화면으로 전환
			<a href> 를 쓰면 페이지 전체가 새로 로드된다
			-->
			<router-link to="/board/write" class="btn btn-primary">+ 글쓰기</router-link>
		</div>

		<div class="card">
			<!-- 상태에 따라 하나만 보인다 (JSP 의 c:choose 와 비슷) -->
			<p v-if="loading" class="state">불러오는 중...</p>
			<p v-else-if="error" class="state error">{{ error }}</p>

			<table v-else>
				<thead>
					<tr>
						<th class="col-no">번호</th>
						<th>제목</th>
						<th class="col-writer">작성자</th>
						<th class="col-date">작성일</th>
					</tr>
				</thead>
				<tbody>
					<!-- 데이터가 없을 때 -->
					<tr v-if="boards.length === 0">
						<td colspan="4" class="state">게시글이 없습니다. 첫 글을 써 보세요!</td>
					</tr>
					<!-- v-for: 배열을 돌면서 <tr> 을 만든다 (JSP 의 c:forEach) -->
					<!-- :key: Vue 가 줄을 구분하는 값. v-for 에는 꼭 넣는다 -->
					<tr v-for="board in boards" :key="board.id" class="row">
						<td class="col-no">{{ board.id }}</td>
						<td class="title">{{ board.title }}</td>
						<td class="col-writer">{{ board.writer }}</td>
						<td class="col-date">{{ formatDate(board.createdAt) }}</td>
					</tr>
				</tbody>
			</table>
		</div>
	</div>
</template>

<script>
import { getBoardList } from '@/board/board'

export default {
	name: 'BoardListPage',

	// 화면에서 쓰는 변수 (JSP 의 model.addAttribute 자리)
	data() {
		return {
			boards: [],      // 스프링에서 받은 목록
			loading: false,  // 불러오는 중 표시
			error: ''        // 오류 문구
		}
	},

	// 화면이 만들어질 때 한 번 실행 → 목록 조회
	created() {
		this.fetchList()
	},

	methods: {
		// 스프링 호출 → 받은 JSON 배열을 boards 에 넣으면 화면이 자동으로 다시 그려진다
		fetchList() {
			this.loading = true
			getBoardList()
				.then(res => { this.boards = res.data })
				.catch(e => { this.error = '목록 조회 실패: ' + e.message })
				.finally(() => { this.loading = false })
		},

		// "2026-12-05T15:11:21" → "2026-12-05 15:11"
		formatDate(value) {
			return value ? value.replace('T', ' ').slice(0, 16) : ''
		}
	}
}
</script>

<!-- scoped: 이 화면에만 적용되는 스타일 (버튼 · 카드 공통 스타일은 App.vue) -->
<style scoped>
.board-head {
	display: flex;
	align-items: flex-end;
	justify-content: space-between;
	margin-bottom: 20px;
}

h1 {
	margin: 0;
	font-size: 28px;
	font-weight: 800;
}

.sub {
	margin: 6px 0 0;
	color: #6b7280;
	font-size: 14px;
}

.sub strong {
	color: #4f46e5;
}

.card {
	overflow: hidden;
}

table {
	width: 100%;
	border-collapse: collapse;
	font-size: 15px;
}

th {
	padding: 14px 16px;
	background: #f9fafb;
	color: #6b7280;
	font-size: 13px;
	font-weight: 600;
	text-align: left;
	border-bottom: 1px solid #e5e7eb;
}

td {
	padding: 16px;
	border-bottom: 1px solid #f1f2f4;
}

tbody tr:last-child td {
	border-bottom: none;
}

.row {
	transition: background 0.15s;
}

.row:hover {
	background: #f5f7ff;
}

.col-no {
	width: 80px;
	text-align: center;
	color: #9ca3af;
}

.col-writer {
	width: 130px;
	color: #4b5563;
}

.col-date {
	width: 170px;
	color: #9ca3af;
	font-size: 14px;
}

.title {
	font-weight: 600;
}

.state {
	margin: 0;
	padding: 60px 16px;
	text-align: center;
	color: #9ca3af;
}

.error {
	color: #dc2626;
}
</style>
