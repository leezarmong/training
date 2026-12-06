import Vue from 'vue'
import VueRouter from 'vue-router'
import BoardListPage from '@/views/board/BoardListPage.vue'
import BoardWritePage from '@/views/board/BoardWritePage.vue'

Vue.use(VueRouter)

// 주소 → 페이지 연결표
export default new VueRouter({
  mode: 'history',
  routes: [
    // 메인(/) 으로 들어오면 게시판 목록으로 보낸다
    { path: '/', redirect: '/board' },
    { path: '/board', name: 'board', component: BoardListPage },
    { path: '/board/write', name: 'boardWrite', component: BoardWritePage }
  ]
})
