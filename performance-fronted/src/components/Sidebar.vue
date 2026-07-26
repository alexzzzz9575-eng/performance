<template>
  <aside class="sidebar">
    <div class="logo">部门绩效统计</div>
    <nav class="nav">
      <div
        class="nav-item"
        :class="{ active: currentPage === 'home' }"
        @click="handlePageChange('home')"
      >
        首页
      </div>

      <div
        class="nav-item nav-parent"
        :class="{ active: currentPage === 'project' || currentPage === 'user' || currentPage === 'projectUser' || currentPage === 'task', open: systemOpen }"
        @click="systemOpen = !systemOpen"
      >
        <span class="arrow">{{ systemOpen ? '▼' : '▶' }}</span>
        <span>系统管理</span>
      </div>
      <div class="nav-children" v-if="systemOpen">
        <div
          class="nav-item"
          :class="{ active: currentPage === 'project' }"
          @click.stop="handlePageChange('project')"
        >
          项目管理
        </div>
        <div
          class="nav-item"
          :class="{ active: currentPage === 'user' }"
          @click.stop="handlePageChange('user')"
        >
          人员管理
        </div>
        <div
          class="nav-item"
          :class="{ active: currentPage === 'projectUser' }"
          @click.stop="handlePageChange('projectUser')"
        >
          项目人员
        </div>
        <div
          class="nav-item"
          :class="{ active: currentPage === 'task' }"
          @click.stop="handlePageChange('task')"
        >
          任务管理
        </div>
      </div>
    </nav>
  </aside>
</template>

<script setup>
import { ref } from 'vue'

const props = defineProps({
  currentPage: {
    type: String,
    required: true
  }
})

const emit = defineEmits(['page-change'])

const systemOpen = ref(true)

function handlePageChange(page) {
  emit('page-change', page)
}
</script>

<style scoped>
.sidebar {
  width: 220px;
  background-color: #001529;
  color: #fff;
  display: flex;
  flex-direction: column;
}

.logo {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 18px;
  font-weight: bold;
  border-bottom: 1px solid rgba(255, 255, 255, 0.15);
}

.nav {
  flex: 1;
  padding: 12px 0;
}

.nav-item {
  padding: 10px 20px;
  cursor: pointer;
  color: rgba(255, 255, 255, 0.85);
  font-size: 15px;
}

.nav-children .nav-item {
  padding-left: 36px;
}

.nav-parent {
  display: flex;
  align-items: center;
}

.nav-parent .arrow {
  margin-right: 8px;
  font-size: 12px;
}

.nav-item:hover {
  background-color: #0c2135;
}

.nav-item.active {
  background-color: #1890ff;
  color: #fff;
}
</style>
