import axios from 'axios'

// 게시글 목록 → BoardController.boardList()  (GET /api/board)
export function getBoardList() {
  return axios.get('/api/board')
}