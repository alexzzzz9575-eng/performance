<template>
  <section>
    <header class="main-header">
      <h1>项目管理</h1>
    </header>

    <div class="section-header">
      <h2>项目列表</h2>
      <el-button type="primary" size="large" @click="openProjectForm">新增项目</el-button>
    </div>

    <el-dialog v-model="showProjectForm" :title="isEdit ? '编辑项目' : '新增项目'" width="1100px" :close-on-click-modal="false">
      <el-form label-width="100px" label-position="left">
        <el-form-item label="项目名称">
          <el-input v-model="newProject.name" placeholder="请输入项目名称" size="large" />
        </el-form-item>
        <el-form-item label="项目编码">
          <el-input v-model="newProject.code" placeholder="例如 CRM-2025" size="large" />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="newProject.status" style="width: 250px" size="large">
            <el-option label="启用" value="active" />
            <el-option label="归档" value="archived" />
          </el-select>
        </el-form-item>

        <el-form-item label="代码链接">
          <div class="repo-rows">
            <div
              class="repo-row"
              v-for="(row, index) in newProject.repoLinks"
              :key="index"
            >
              <el-select v-model="row.type" style="width: 160px" size="large">
                <el-option label="前端代码" value="frontend" />
                <el-option label="后端代码" value="backend" />
                <el-option label="数据库SQL" value="db" />
              </el-select>
              <el-input v-model="row.url" placeholder="请输入链接 URL" size="large" style="flex: 2" />
              <el-input v-model="row.description" placeholder="请输入描述,如:前端仓库" size="large" style="flex: 1" />
              <el-button
                type="primary"
                circle
                size="large"
                @click="addRepoRow"
                v-if="index === newProject.repoLinks.length - 1"
              >
                +
              </el-button>
              <el-button
                type="danger"
                circle
                size="large"
                @click="removeRepoRow(index)"
                v-if="newProject.repoLinks.length > 1"
              >
                -
              </el-button>
            </div>
          </div>
        </el-form-item>

        <el-form-item label="文档链接">
          <div class="repo-rows">
            <div
              class="repo-row"
              v-for="(row, index) in newProject.docLinks"
              :key="index"
            >
              <el-select v-model="row.type" style="width: 160px" size="large">
                <el-option label="需求文档" value="requirement" />
                <el-option label="设计文档" value="design" />
                <el-option label="接口文档" value="api" />
                <el-option label="其他文档" value="other" />
              </el-select>
              <el-input v-model="row.url" placeholder="请输入链接 URL" size="large" style="flex: 2" />
              <el-input v-model="row.description" placeholder="请输入描述,如:需求文档" size="large" style="flex: 1" />
              <el-button
                type="primary"
                circle
                size="large"
                @click="addDocRow"
                v-if="index === newProject.docLinks.length - 1"
              >
                +
              </el-button>
              <el-button
                type="danger"
                circle
                size="large"
                @click="removeDocRow(index)"
                v-if="newProject.docLinks.length > 1"
              >
                -
              </el-button>
            </div>
          </div>
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="cancelProjectForm" size="large">取 消</el-button>
        <el-button type="primary" @click="saveProject" size="large">保 存</el-button>
      </template>
    </el-dialog>

    <el-table :data="projectList" border style="width: 100%; margin-top: 12px; font-size: 20px">
      <el-table-column prop="name" label="项目名称" min-width="160" />
      <el-table-column prop="code" label="项目编码" min-width="140" />
      <el-table-column label="代码仓库" min-width="220">
        <template #default="scope">
          <div v-for="link in scope.row.repoLinks" :key="link.url">
            <span v-if="link.type === 'frontend'">【前端】</span>
            <span v-else-if="link.type === 'backend'">【后端】</span>
            <span v-else>【SQL】</span>
            <a :href="link.url" target="_blank">{{ link.name }}</a>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="文档链接" min-width="220">
        <template #default="scope">
          <div v-for="link in scope.row.docLinks" :key="link.url">
            <a :href="link.url" target="_blank">{{ link.name }}</a>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="状态" width="120">
        <template #default="scope">
          <el-tag type="success" v-if="scope.row.status === 'active'">启用</el-tag>
          <el-tag type="info" v-else>归档</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createdAt" label="创建时间" width="180" />
      <el-table-column label="操作" width="120">
        <template #default="scope">
          <el-button type="primary" link @click="editProject(scope.row)">编辑</el-button>
        </template>
      </el-table-column>
    </el-table>
  </section>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getProjects, addProject, updateProject, deleteProject } from '../api/project'

const projectList = ref([])

const showProjectForm = ref(false)
const isEdit = ref(false)
const editingId = ref(null)

const newProject = ref({
  name: '',
  code: '',
  status: 'active',
  repoLinks: [
    {
      type: 'frontend',
      url: '',
      description: ''
    }
  ],
  docLinks: [
    {
      type: 'requirement',
      url: '',
      description: ''
    }
  ]
})

onMounted(() => {
  loadProjects()
})

async function loadProjects() {
  try {
    projectList.value = await getProjects()
  } catch (error) {
    console.error('加载项目列表失败:', error)
  }
}

function openProjectForm() {
  isEdit.value = false
  editingId.value = null
  showProjectForm.value = true
}

function cancelProjectForm() {
  showProjectForm.value = false
  isEdit.value = false
  editingId.value = null
  newProject.value = {
    name: '',
    code: '',
    status: 'active',
    repoLinks: [
      {
        type: 'frontend',
        url: '',
        description: ''
      }
    ],
    docLinks: [
      {
        type: 'requirement',
        url: '',
        description: ''
      }
    ]
  }
}

async function saveProject() {
  if (!newProject.value.name || !newProject.value.code) {
    alert('请填写项目名称和项目编码')
    return
  }

  const repoLinks = newProject.value.repoLinks
    .filter((row) => row.url && row.url.trim())
    .map((row) => ({
      type: row.type,
      name:
        row.description ||
        (row.type === 'frontend'
          ? '前端代码'
          : row.type === 'backend'
          ? '后端代码'
          : '数据库SQL'),
      url: row.url
    }))

  const docLinks = newProject.value.docLinks
    .filter((row) => row.url && row.url.trim())
    .map((row) => ({
      type: row.type,
      name:
        row.description ||
        (row.type === 'requirement'
          ? '需求文档'
          : row.type === 'design'
          ? '设计文档'
          : row.type === 'api'
          ? '接口文档'
          : '其他文档'),
      url: row.url
    }))

  try {
    if (isEdit.value) {
      await updateProject(editingId.value, {
        name: newProject.value.name,
        code: newProject.value.code,
        status: newProject.value.status,
        repoLinks,
        docLinks
      })
    } else {
      await addProject({
        name: newProject.value.name,
        code: newProject.value.code,
        status: newProject.value.status,
        repoLinks,
        docLinks
      })
    }
    await loadProjects()
    cancelProjectForm()
  } catch (error) {
    console.error('保存失败:', error)
    alert('保存失败')
  }
}

function editProject(project) {
  isEdit.value = true
  editingId.value = project.id
  newProject.value = {
    name: project.name,
    code: project.code,
    status: project.status,
    repoLinks: project.repoLinks && project.repoLinks.length > 0
      ? project.repoLinks.map(link => ({
          type: link.type,
          url: link.url,
          description: link.name
        }))
      : [{ type: 'frontend', url: '', description: '' }],
    docLinks: project.docLinks && project.docLinks.length > 0
      ? project.docLinks.map(link => ({
          type: link.type,
          url: link.url,
          description: link.name
        }))
      : [{ type: 'requirement', url: '', description: '' }]
  }
  showProjectForm.value = true
}

function addRepoRow() {
  newProject.value.repoLinks.push({
    type: 'frontend',
    url: '',
    description: ''
  })
}

function removeRepoRow(index) {
  if (newProject.value.repoLinks.length <= 1) return
  newProject.value.repoLinks.splice(index, 1)
}

function addDocRow() {
  newProject.value.docLinks.push({
    type: 'requirement',
    url: '',
    description: ''
  })
}

function removeDocRow(index) {
  if (newProject.value.docLinks.length <= 1) return
  newProject.value.docLinks.splice(index, 1)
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

.repo-rows {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.repo-row {
  display: flex;
  align-items: center;
  gap: 8px;
}
</style>
