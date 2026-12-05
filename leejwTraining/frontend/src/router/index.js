import Vue from 'vue'
import VueRouter from 'vue-router'
import IndexPage from '@/views/index/IndexPage.vue'
import BoardListPage from '@/views/board/BoardListPage.vue'

Vue.use(VueRouter)

// 주소 → 페이지 연결표
export default new VueRouter({
  mode: 'history',
  routes: [
    { path: '/', redirect: '/index' },
    { path: '/index', name: 'index', component: IndexPage },
	{ path: '/board', name: 'board', component: BoardListPage }
  ]
})
