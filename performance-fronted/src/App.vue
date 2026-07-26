<template>
  <div class="layout">
    <Sidebar :current-page="currentPage" @page-change="handlePageChange" />

    <main class="main-content">
      <HomePage v-if="currentPage === 'home'" />
      <ProjectPage v-else-if="currentPage === 'project'" />
      <UserPage v-else-if="currentPage === 'user'" />
      <ProjectUserPage v-else-if="currentPage === 'projectUser'" />
      <TaskPage v-else-if="currentPage === 'task'" />
    </main>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import Sidebar from './components/Sidebar.vue'
import HomePage from './components/HomePage.vue'
import ProjectPage from './components/ProjectPage.vue'
import UserPage from './components/UserPage.vue'
import ProjectUserPage from './components/ProjectUserPage.vue'
import TaskPage from './components/TaskPage.vue'

const currentPage = ref('home')

function handlePageChange(page) {
  currentPage.value = page
}
</script>

<style scoped>
.layout {
  display: flex;
  height: 100vh;
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, 'Noto Sans', sans-serif;
  font-size: 15px;
}

.main-content {
  flex: 1;
  padding: 20px 24px;
  background-color: #f5f5f5;
  overflow: auto;
}
</style>
