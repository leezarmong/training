<template>
	<div class="board">
		<h1>게시판</h1>

		<!-- 상태에 따라 하나만 보인다 (JSP 의 c:choose 와 비슷) -->
		<p v-if="loading">불러오는 중...</p>
		<p v-else-if="error" class="error">{{ error }}</p>

		<table v-else>
			<thead>
				<tr>
					<th>번호</th>
					<th>제목</th>
					<th>작성자</th>
					<th>작성일</th>
				</tr>
			</thead>
			<tbody>
				<!-- 데이터가 없을 때 -->
				<tr v-if="boards.length === 0">
					<td colspan="4">게시글이 없습니다.</td>
				</tr>
				<!-- v-for: 배열을 돌면서 <tr> 을 만든다 (JSP 의 c:forEach) -->
				<!-- :key: Vue 가 줄을 구분하는 값. v-for 에는 꼭 넣는다 -->
				<tr v-for="board in boards" :key="board.id">
					<td>{{ board.id }}</td>
					<td class="title">{{ board.title }}</td>
					<td>{{ board.writer }}</td>
					<td>{{ formatDate(board.createdAt) }}</td>
				</tr>
			</tbody>
		</table>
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

<!-- scoped: 이 화면에만 적용되는 스타일 -->
<style scoped>
.board {
	max-width: 800px;
	margin: 0 auto;
}

table {
	width: 100%;
	border-collapse: collapse;
}

th,
td {
	border-bottom: 1px solid #ddd;
	padding: 8px;
}

th {
	background: #f5f5f5;
}

.title {
	text-align: left;
}

.error {
	color: #d33;
}
</style>