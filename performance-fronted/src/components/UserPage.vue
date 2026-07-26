<template>
  <section>
    <header class="main-header">
      <h1>人员管理</h1>
    </header>

    <div class="section-header">
      <h2>人员列表</h2>
      <el-button type="primary" size="large" @click="openUserForm">新增人员</el-button>
    </div>

    <el-dialog v-model="showUserForm" :title="isEdit ? '编辑人员' : '新增人员'" width="500px" :close-on-click-modal="false">
      <el-form label-width="100px" label-position="left">
        <el-form-item label="人员名称">
          <el-input v-model="newUser.name" placeholder="请输入人员名称" size="large" />
        </el-form-item>
        <el-form-item label="Git账号">
          <el-input v-model="newUser.gitAccount" placeholder="请输入Git账号名称" size="large" />
        </el-form-item>
        <el-form-item label="前后端类型">
          <el-select v-model="newUser.devType" style="width: 100%" size="large">
            <el-option label="前端" value="frontend" />
            <el-option label="后端" value="backend" />
            <el-option label="全栈" value="fullstack" />
          </el-select>
        </el-form-item>
        <el-form-item label="人员状态">
          <el-select v-model="newUser.status" style="width: 100%" size="large">
            <el-option label="在职" value="active" />
            <el-option label="请假" value="leave" />
            <el-option label="离职" value="resigned" />
          </el-select>
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="cancelUserForm" size="large">取 消</el-button>
        <el-button type="primary" @click="saveUser" size="large">保 存</el-button>
      </template>
    </el-dialog>

    <el-table :data="userList" border style="width: 100%; margin-top: 12px; font-size: 20px">
      <el-table-column prop="name" label="人员名称" min-width="160" />
      <el-table-column prop="gitAccount" label="Git账号" min-width="180" />
      <el-table-column prop="devType" label="类型" width="140">
        <template #default="scope">
          <el-tag type="primary" v-if="scope.row.devType === 'frontend'">前端</el-tag>
          <el-tag type="success" v-else-if="scope.row.devType === 'backend'">后端</el-tag>
          <el-tag type="warning" v-else>全栈</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="120">
        <template #default="scope">
          <el-tag type="success" v-if="scope.row.status === 'active'">在职</el-tag>
          <el-tag type="warning" v-else-if="scope.row.status === 'leave'">请假</el-tag>
          <el-tag type="info" v-else>离职</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="150">
        <template #default="scope">
          <el-button type="primary" link @click="editUser(scope.row)">编辑</el-button>
          <el-button type="danger" link @click="deleteUser(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
  </section>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getDevelopers, addDeveloper, updateDeveloper, deleteDeveloper } from '../api/developer'

const userList = ref([])

const showUserForm = ref(false)
const isEdit = ref(false)
const editingId = ref(null)

const newUser = ref({
  name: '',
  gitAccount: '',
  devType: 'frontend',
  status: 'active'
})

onMounted(() => {
  loadDevelopers()
})

async function loadDevelopers() {
  try {
    userList.value = await getDevelopers()
  } catch (error) {
    console.error('加载人员列表失败:', error)
  }
}

function openUserForm() {
  isEdit.value = false
  editingId.value = null
  showUserForm.value = true
}

function cancelUserForm() {
  showUserForm.value = false
  newUser.value = {
    name: '',
    gitAccount: '',
    devType: 'frontend',
    status: 'active'
  }
}

async function saveUser() {
  if (!newUser.value.name || !newUser.value.gitAccount) {
    alert('请填写人员名称和Git账号')
    return
  }

  try {
    if (isEdit.value) {
      await updateDeveloper(editingId.value, newUser.value)
    } else {
      await addDeveloper(newUser.value)
    }
    await loadDevelopers()
    cancelUserForm()
  } catch (error) {
    console.error('保存失败:', error)
    alert('保存失败')
  }
}

function editUser(user) {
  isEdit.value = true
  editingId.value = user.id
  newUser.value = {
    name: user.name,
    gitAccount: user.gitAccount,
    devType: user.devType,
    status: user.status
  }
  showUserForm.value = true
}

async function deleteUser(id) {
  try {
    await deleteDeveloper(id)
    await loadDevelopers()
  } catch (error) {
    console.error('删除失败:', error)
    alert('删除失败')
  }
}
</script>

<style scoped>
.main-header {
  margin-bottom: 16px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}
</style>
