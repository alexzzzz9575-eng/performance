<template>
  <section>
    <header class="main-header">
      <h1>项目人员关联</h1>
    </header>

    <div class="user-pool">
      <div class="pool-title">人员列表（拖动到项目中）</div>
      <div class="pool-users">
        <div
          v-for="user in allUsers"
          :key="user.id"
          class="draggable-user"
          draggable="true"
          @dragstart="onDragStart($event, user)"
        >
          {{ user.name }}
        </div>
      </div>
    </div>

    <div class="project-cards">
      <div
        class="project-card"
        v-for="project in projectList"
        :key="project.id"
        @dragover.prevent
        @drop="onDrop($event, project)"
      >
        <div class="card-header">
          <span class="project-name">{{ project.name }}</span>
        </div>
        <div class="card-body">
          <div v-if="project.users && project.users.length > 0" class="user-tags">
            <el-tag
              v-for="user in project.users"
              :key="user.id"
              class="user-tag"
              closable
              @close="removeUser(project, user)"
            >
              {{ user.name }}
            </el-tag>
          </div>
          <div v-else class="no-users">拖动人员到此处</div>
        </div>
      </div>
    </div>
  </section>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getDevelopers } from '../api/developer'
import { getProjectsWithUsers, saveProjectUsers } from '../api/projectUser'

const projectList = ref([])
const allUsers = ref([])

onMounted(() => {
  loadData()
})

async function loadData() {
  try {
    const [projects, users] = await Promise.all([
      getProjectsWithUsers(),
      getDevelopers()
    ])
    allUsers.value = users
    projectList.value = projects
  } catch (error) {
    console.error('加载数据失败:', error)
  }
}

function onDragStart(event, user) {
  event.dataTransfer.setData('userId', user.id.toString())
}

async function onDrop(event, project) {
  const userId = parseInt(event.dataTransfer.getData('userId'))
  const existingUserIds = project.users ? project.users.map(u => u.id) : []
  
  if (!existingUserIds.includes(userId)) {
    const newUserIds = [...existingUserIds, userId]
    try {
      await saveProjectUsers(project.id, newUserIds)
      const user = allUsers.value.find(u => u.id === userId)
      if (user) {
        if (!project.users) {
          project.users = []
        }
        project.users.push({ id: user.id, name: user.name })
      }
    } catch (error) {
      console.error('保存失败:', error)
    }
  }
}

async function removeUser(project, user) {
  const newUserIds = project.users.filter(u => u.id !== user.id).map(u => u.id)
  try {
    await saveProjectUsers(project.id, newUserIds)
    project.users = project.users.filter(u => u.id !== user.id)
  } catch (error) {
    console.error('删除失败:', error)
  }
}
</script>

<style scoped>
.main-header {
  margin-bottom: 16px;
}

.user-pool {
  background: #fff;
  border: 1px solid #e4e7ed;
  border-radius: 8px;
  padding: 16px;
  margin-bottom: 20px;
}

.pool-title {
  font-size: 14px;
  color: #606266;
  margin-bottom: 12px;
}

.pool-users {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.draggable-user {
  padding: 8px 16px;
  background: #409eff;
  color: #fff;
  border-radius: 4px;
  cursor: grab;
  font-size: 14px;
  user-select: none;
}

.draggable-user:active {
  cursor: grabbing;
}

.project-cards {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 16px;
}

.project-card {
  border: 2px dashed #e4e7ed;
  border-radius: 8px;
  background: #fff;
  overflow: hidden;
  transition: border-color 0.2s;
}

.project-card:hover {
  border-color: #409eff;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 16px;
  background: #f5f7fa;
  border-bottom: 1px solid #e4e7ed;
}

.project-name {
  font-weight: bold;
  font-size: 16px;
}

.card-body {
  padding: 16px;
  min-height: 80px;
}

.user-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.user-tag {
  font-size: 14px;
}

.no-users {
  color: #909399;
  font-size: 14px;
  text-align: center;
  padding: 20px 0;
}
</style>
