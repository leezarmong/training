import axios from 'axios'

// 게시글 목록 → BoardController.boardList()  (GET /api/board)
export function getBoardList() {
  return axios.get('/api/board')
}

// 게시글 등록 → BoardController.boardSave()  (POST /api/board/save)
//   axios.post(주소, 객체) : 두 번째 인자 객체를 JSON 으로 바꿔서 body 에 담아 보낸다
//   → 컨트롤러의 @RequestBody BoardDto 가 이 JSON 을 받는다
export function saveBoard(board) {
  return axios.post('/api/board/save', board)
}