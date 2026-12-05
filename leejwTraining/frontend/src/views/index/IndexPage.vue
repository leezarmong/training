<template>
	<div>
		<h1>{{ message }}</h1>
		<h1>맥북</h1>
	</div>
</template>

<script>
import axios from 'axios'

export default {
	name: 'IndexPage',
	data() {
		return { message: '불러오는 중...' }
	},
	created() {
		// 스프링 MainController.indexMap() 호출 → {"message": "..."}
		axios.get('/api/index')
			.then(res => { this.message = res.data.message })
			.catch(e => { this.message = '호출 실패: ' + e.message })
	}
}
</script>
