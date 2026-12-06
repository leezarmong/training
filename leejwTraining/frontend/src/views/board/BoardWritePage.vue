<template>
	<div class="write">
		<div class="write-head">
			<h1>글쓰기</h1>
			<p class="sub">제목과 작성자는 꼭 입력해 주세요.</p>
		</div>

		<div class="card form">
			<!--
			v-model : 입력칸 ↔ data 값 양방향 연결
			입력칸에 타이핑 → this.form.title 이 바로 바뀜
			-->
			<div class="field">
				<label for="title">제목 <em>*</em></label>
				<input id="title" v-model="form.title" type="text" maxlength="200" placeholder="제목을 입력하세요" />
			</div>

			<div class="field">
				<label for="writer">작성자 <em>*</em></label>
				<input id="writer" v-model="form.writer" type="text" maxlength="50" placeholder="이름" class="writer" />
			</div>

			<div class="field">
				<label for="content">내용</label>
				<textarea id="content" v-model="form.content" rows="12" placeholder="내용을 입력하세요"></textarea>
			</div>

			<!-- @click : 버튼을 누르면 methods 의 함수 실행 -->
			<div class="actions">
				<button class="btn btn-light" @click="goList">목록</button>
				<button class="btn btn-primary" @click="save" :disabled="saving">
					{{ saving ? '저장 중...' : '저장' }}
				</button>
			</div>
		</div>
	</div>
</template>

<script>
// board.js 의 export function → 중괄호로 이름 그대로 가져온다
import { saveBoard } from '@/board/board'

export default {
	name: 'BoardWritePage',

	// 이 화면이 쓰는 값 → template 의 form, saving
	data() {
		return {
			form: {            // 입력칸 3개와 v-model 로 연결 → 이 객체가 그대로 JSON 으로 나감
				title: '',
				writer: '',
				content: ''
			},
			saving: false      // 저장 중이면 버튼 비활성화 (두 번 클릭 방지)
		}
	},

	// 이 화면의 함수 → template 의 @click="save", @click="goList"
	methods: {
		async save() {
			// 1) 필수값 확인 (DB 에서 title, writer 가 NOT NULL)
			if (!this.form.title || !this.form.writer) {
				alert('제목과 작성자를 입력하세요')
				return
			}

			this.saving = true
			try {
				// 2) POST /api/board/save  body: {"title":"...","writer":"...","content":"..."}
				const res = await saveBoard(this.form)

				// 3) res.data = 컨트롤러가 반환한 새 글 번호
				alert(res.data + '번 글이 등록되었습니다')

				// 4) 목록 화면으로 이동
				this.goList()
			} catch (e) {
				alert('저장 실패: ' + e.message)
			} finally {
				this.saving = false
			}
		},

		// 목록으로 이동 : $router.push(주소) = 새로고침 없이 화면 전환
		goList() {
			this.$router.push('/board')
		}
	}
}
</script>

<!-- scoped: 이 화면에만 적용되는 스타일 (버튼 · 카드 공통 스타일은 App.vue) -->
<style scoped>
.write-head {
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

.form {
	padding: 32px;
}

.field {
	margin-bottom: 22px;
}

label {
	display: block;
	margin-bottom: 8px;
	font-size: 14px;
	font-weight: 600;
	color: #374151;
}

label em {
	color: #ef4444;
	font-style: normal;
}

input,
textarea {
	width: 100%;
	padding: 12px 14px;
	border: 1px solid #d1d5db;
	border-radius: 8px;
	font-size: 15px;
	font-family: inherit;
	color: #1f2937;
	background: #fff;
	transition: border-color 0.15s, box-shadow 0.15s;
}

input::placeholder,
textarea::placeholder {
	color: #9ca3af;
}

/* 입력칸을 클릭했을 때 테두리 강조 */
input:focus,
textarea:focus {
	outline: none;
	border-color: #4f46e5;
	box-shadow: 0 0 0 3px rgba(79, 70, 229, 0.15);
}

.writer {
	max-width: 240px;
}

textarea {
	resize: vertical;
	line-height: 1.6;
}

.actions {
	display: flex;
	justify-content: flex-end;
	gap: 8px;
	padding-top: 8px;
	border-top: 1px solid #f1f2f4;
	margin-top: 8px;
	padding-top: 24px;
}
</style>
