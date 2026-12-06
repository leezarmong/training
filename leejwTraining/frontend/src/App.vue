<template>
  <div id="app">
    <!-- 모든 페이지 공통 상단 바 -->
    <header class="topbar">
      <router-link to="/board" class="logo">leejw<span>Board</span></router-link>
    </header>

    <!-- 주소에 맞는 페이지가 여기에 들어온다 -->
    <main class="container">
      <router-view />
    </main>
  </div>
</template>

<script>
export default {
  name: 'App'
}
</script>

<!-- scoped 없음: 모든 페이지에 적용되는 공통 스타일 -->
<style>
* {
  box-sizing: border-box;
}

body {
  margin: 0;
  background: #f4f6fa;
  color: #1f2937;
  font-family: -apple-system, BlinkMacSystemFont, 'Apple SD Gothic Neo', 'Pretendard', 'Malgun Gothic', sans-serif;
  -webkit-font-smoothing: antialiased;
}

.topbar {
  height: 60px;
  padding: 0 24px;
  display: flex;
  align-items: center;
  background: #fff;
  border-bottom: 1px solid #e5e7eb;
}

.logo {
  font-size: 20px;
  font-weight: 800;
  color: #1f2937;
  text-decoration: none;
}

.logo span {
  color: #4f46e5;
}

.container {
  max-width: 900px;
  margin: 40px auto;
  padding: 0 20px;
}

/* 공통 버튼 */
.btn {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  height: 40px;
  padding: 0 18px;
  border: 1px solid transparent;
  border-radius: 8px;
  font-size: 14px;
  font-weight: 600;
  text-decoration: none;
  cursor: pointer;
  transition: background 0.15s, border-color 0.15s;
}

.btn-primary {
  background: #4f46e5;
  color: #fff;
}

.btn-primary:hover {
  background: #4338ca;
}

.btn-primary:disabled {
  background: #a5b4fc;
  cursor: not-allowed;
}

.btn-light {
  background: #fff;
  color: #374151;
  border-color: #d1d5db;
}

.btn-light:hover {
  background: #f9fafb;
}

/* 공통 카드 */
.card {
  background: #fff;
  border: 1px solid #e5e7eb;
  border-radius: 12px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.04);
}
</style>
