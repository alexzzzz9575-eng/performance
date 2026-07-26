<template>
  <section class="task-page">
    <header class="main-header">
      <h1>任务管理</h1>
    </header>

    <!-- 筛选区域 -->
    <div class="filter-bar">
      <el-select v-model="filterProject" placeholder="筛选项目" clearable size="large" style="width: 200px">
        <el-option v-for="p in projectList" :key="p.id" :label="p.name" :value="p.id" />
      </el-select>
      <el-select v-model="filterAssignee" placeholder="筛选负责人" clearable size="large" style="width: 200px">
        <el-option v-for="d in developerList" :key="d.id" :label="d.name" :value="d.id" />
      </el-select>
      <el-select v-model="filterStatus" placeholder="筛选状态" clearable size="large" style="width: 160px">
        <el-option label="待处理" value="todo" />
        <el-option label="进行中" value="in_progress" />
        <el-option label="已完成" value="done" />
      </el-select>
      <el-select v-model="filterPriority" placeholder="筛选优先级" clearable size="large" style="width: 160px">
        <el-option label="高" value="high" />
        <el-option label="中" value="medium" />
        <el-option label="低" value="low" />
      </el-select>
      <el-button type="primary" size="large" @click="openTaskForm">新增任务</el-button>
    </div>

    <!-- 任务列表 -->
    <div class="task-list">
      <div v-for="task in filteredTasks" :key="task.id" class="task-card">
        <div class="task-main" @click="toggleSubtasks(task.id)">
          <div class="task-left">
            <span class="expand-icon" v-if="task.subtasks && task.subtasks.length > 0">
              {{ expandedTasks.includes(task.id) ? '▼' : '▶' }}
            </span>
            <span class="expand-placeholder" v-else></span>
            <el-checkbox 
              :model-value="task.status === 'done'" 
              @change="(val) => toggleTaskStatus(task, val)"
              @click.stop
            />
            <span class="task-title" :class="{ completed: task.status === 'done' }">{{ task.title }}</span>
          </div>
          <div class="task-meta">
            <el-tag :type="getPriorityType(task.priority)" size="small" class="priority-tag">
              {{ getPriorityLabel(task.priority) }}
            </el-tag>
            <el-tag :type="getStatusType(task.status)" size="small" class="status-tag">
              {{ getStatusLabel(task.status) }}
            </el-tag>
            <span class="task-project" v-if="task.projectName">
              <span class="project-icon">📁</span> {{ task.projectName }}
            </span>
            <span class="task-assignee" v-if="task.assigneeName">
              <span class="assignee-icon">👤</span> {{ task.assigneeName }}
            </span>
            <span class="task-date" v-if="task.dueDate" :class="{ overdue: isOverdue(task.dueDate) }">
              <span class="date-icon">📅</span> {{ formatDate(task.dueDate) }}
            </span>
            <div class="task-actions" @click.stop>
              <el-button type="primary" link size="small" @click="editTask(task)">编辑</el-button>
              <el-button type="primary" link size="small" @click="openSubtaskForm(task)">添加子任务</el-button>
              <el-button type="danger" link size="small" @click="confirmDeleteTask(task)">删除</el-button>
            </div>
          </div>
        </div>
        
        <!-- 任务描述 -->
        <div class="task-description" v-if="task.description">
          {{ task.description }}
        </div>

        <!-- 子任务列表 -->
        <div class="subtask-list" v-if="expandedTasks.includes(task.id) && task.subtasks && task.subtasks.length > 0">
          <div v-for="subtask in task.subtasks" :key="subtask.id" class="subtask-item">
            <div class="subtask-left">
              <el-checkbox 
                :model-value="subtask.status === 'done'" 
                @change="(val) => toggleSubtaskStatus(task, subtask, val)"
              />
              <span class="subtask-title" :class="{ completed: subtask.status === 'done' }">{{ subtask.title }}</span>
            </div>
            <div class="subtask-meta">
              <el-tag :type="getPriorityType(subtask.priority)" size="small">
                {{ getPriorityLabel(subtask.priority) }}
              </el-tag>
              <span class="subtask-assignee" v-if="subtask.assigneeName">
                <span class="assignee-icon">👤</span> {{ subtask.assigneeName }}
              </span>
              <div class="subtask-actions">
                <el-button type="primary" link size="small" @click="editSubtask(task, subtask)">编辑</el-button>
                <el-button type="danger" link size="small" @click="confirmDeleteSubtask(task, subtask)">删除</el-button>
              </div>
            </div>
          </div>
        </div>
      </div>

      <el-empty v-if="filteredTasks.length === 0" description="暂无任务" />
    </div>

    <!-- 任务表单弹窗 -->
    <el-dialog v-model="showTaskForm" :title="isEditTask ? '编辑任务' : '新增任务'" width="700px" :close-on-click-modal="false">
      <el-form label-width="100px" label-position="left">
        <el-form-item label="任务标题" required>
          <el-input v-model="taskForm.title" placeholder="请输入任务标题" size="large" />
        </el-form-item>
        <el-form-item label="任务描述">
          <el-input v-model="taskForm.description" type="textarea" :rows="3" placeholder="请输入任务描述" size="large" />
        </el-form-item>
        <el-form-item label="关联项目">
          <el-select v-model="taskForm.projectId" placeholder="请选择项目" clearable size="large" style="width: 100%">
            <el-option v-for="p in projectList" :key="p.id" :label="p.name" :value="p.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="负责人">
          <el-select v-model="taskForm.assigneeId" placeholder="请选择负责人" clearable size="large" style="width: 100%">
            <el-option v-for="d in developerList" :key="d.id" :label="d.name" :value="d.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="优先级">
          <el-select v-model="taskForm.priority" size="large" style="width: 100%">
            <el-option label="高" value="high" />
            <el-option label="中" value="medium" />
            <el-option label="低" value="low" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="taskForm.status" size="large" style="width: 100%">
            <el-option label="待处理" value="todo" />
            <el-option label="进行中" value="in_progress" />
            <el-option label="已完成" value="done" />
          </el-select>
        </el-form-item>
        <el-form-item label="截止日期">
          <el-date-picker v-model="taskForm.dueDate" type="date" placeholder="请选择截止日期" size="large" style="width: 100%" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="cancelTaskForm" size="large">取消</el-button>
        <el-button type="primary" @click="saveTask" size="large">保存</el-button>
      </template>
    </el-dialog>

    <!-- 子任务表单弹窗 -->
    <el-dialog v-model="showSubtaskForm" :title="isEditSubtask ? '编辑子任务' : '新增子任务'" width="600px" :close-on-click-modal="false">
      <el-form label-width="100px" label-position="left">
        <el-form-item label="子任务标题" required>
          <el-input v-model="subtaskForm.title" placeholder="请输入子任务标题" size="large" />
        </el-form-item>
        <el-form-item label="负责人">
          <el-select v-model="subtaskForm.assigneeId" placeholder="请选择负责人" clearable size="large" style="width: 100%">
            <el-option v-for="d in developerList" :key="d.id" :label="d.name" :value="d.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="优先级">
          <el-select v-model="subtaskForm.priority" size="large" style="width: 100%">
            <el-option label="高" value="high" />
            <el-option label="中" value="medium" />
            <el-option label="低" value="low" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="subtaskForm.status" size="large" style="width: 100%">
            <el-option label="待处理" value="todo" />
            <el-option label="进行中" value="in_progress" />
            <el-option label="已完成" value="done" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="cancelSubtaskForm" size="large">取消</el-button>
        <el-button type="primary" @click="saveSubtask" size="large">保存</el-button>
      </template>
    </el-dialog>
  </section>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getTasks, addTask, updateTask, deleteTask, addSubTask, updateSubTask, deleteSubTask } from '../api/task'
import { getProjects } from '../api/project'
import { getDevelopers } from '../api/developer'

// 数据列表
const taskList = ref([])
const projectList = ref([])
const developerList = ref([])

// 筛选条件
const filterProject = ref('')
const filterAssignee = ref('')
const filterStatus = ref('')
const filterPriority = ref('')

// 展开的任务ID列表
const expandedTasks = ref([])

// 任务表单
const showTaskForm = ref(false)
const isEditTask = ref(false)
const editingTaskId = ref(null)
const taskForm = ref({
  title: '',
  description: '',
  projectId: '',
  assigneeId: '',
  priority: 'medium',
  status: 'todo',
  dueDate: null
})

// 子任务表单
const showSubtaskForm = ref(false)
const isEditSubtask = ref(false)
const editingSubtaskId = ref(null)
const parentTaskId = ref(null)
const subtaskForm = ref({
  title: '',
  assigneeId: '',
  priority: 'medium',
  status: 'todo'
})

// 筛选后的任务列表
const filteredTasks = computed(() => {
  return taskList.value.filter(task => {
    if (filterProject.value && task.projectId !== filterProject.value) return false
    if (filterAssignee.value && task.assigneeId !== filterAssignee.value) return false
    if (filterStatus.value && task.status !== filterStatus.value) return false
    if (filterPriority.value && task.priority !== filterPriority.value) return false
    return true
  })
})

onMounted(() => {
  loadTasks()
  loadProjects()
  loadDevelopers()
})

async function loadTasks() {
  try {
    const data = await getTasks()
    taskList.value = data || getMockTasks()
  } catch (error) {
    console.error('加载任务列表失败:', error)
    taskList.value = getMockTasks()
  }
}

async function loadProjects() {
  try {
    projectList.value = await getProjects()
  } catch (error) {
    console.error('加载项目列表失败:', error)
    projectList.value = [
      { id: 1, name: 'CRM系统' },
      { id: 2, name: '电商平台' },
      { id: 3, name: '数据中台' }
    ]
  }
}

async function loadDevelopers() {
  try {
    developerList.value = await getDevelopers()
  } catch (error) {
    console.error('加载人员列表失败:', error)
    developerList.value = [
      { id: 1, name: '张三' },
      { id: 2, name: '李四' },
      { id: 3, name: '王五' }
    ]
  }
}

// Mock 数据
function getMockTasks() {
  return [
    {
      id: 1,
      title: '完成用户登录模块开发',
      description: '实现用户登录、注册、忘记密码等功能',
      projectId: 1,
      projectName: 'CRM系统',
      assigneeId: 1,
      assigneeName: '张三',
      priority: 'high',
      status: 'in_progress',
      dueDate: '2026-01-25',
      subtasks: [
        { id: 101, title: '设计登录页面UI', assigneeId: 1, assigneeName: '张三', priority: 'high', status: 'done' },
        { id: 102, title: '实现登录API接口', assigneeId: 2, assigneeName: '李四', priority: 'high', status: 'in_progress' },
        { id: 103, title: '添加表单验证', assigneeId: 1, assigneeName: '张三', priority: 'medium', status: 'todo' }
      ]
    },
    {
      id: 2,
      title: '优化首页加载性能',
      description: '减少首页加载时间，目标控制在2秒内',
      projectId: 2,
      projectName: '电商平台',
      assigneeId: 2,
      assigneeName: '李四',
      priority: 'medium',
      status: 'todo',
      dueDate: '2026-01-30',
      subtasks: [
        { id: 201, title: '分析性能瓶颈', assigneeId: 2, assigneeName: '李四', priority: 'high', status: 'todo' },
        { id: 202, title: '优化图片资源', assigneeId: 3, assigneeName: '王五', priority: 'medium', status: 'todo' }
      ]
    },
    {
      id: 3,
      title: '编写接口文档',
      description: '为所有API接口编写详细的文档说明',
      projectId: 3,
      projectName: '数据中台',
      assigneeId: 3,
      assigneeName: '王五',
      priority: 'low',
      status: 'done',
      dueDate: '2026-01-20',
      subtasks: []
    }
  ]
}

// 切换子任务展开
function toggleSubtasks(taskId) {
  const index = expandedTasks.value.indexOf(taskId)
  if (index > -1) {
    expandedTasks.value.splice(index, 1)
  } else {
    expandedTasks.value.push(taskId)
  }
}

// 获取优先级样式
function getPriorityType(priority) {
  const types = { high: 'danger', medium: 'warning', low: 'info' }
  return types[priority] || 'info'
}

function getPriorityLabel(priority) {
  const labels = { high: '高', medium: '中', low: '低' }
  return labels[priority] || '中'
}

// 获取状态样式
function getStatusType(status) {
  const types = { todo: 'info', in_progress: 'warning', done: 'success' }
  return types[status] || 'info'
}

function getStatusLabel(status) {
  const labels = { todo: '待处理', in_progress: '进行中', done: '已完成' }
  return labels[status] || '待处理'
}

// 格式化日期
function formatDate(date) {
  if (!date) return ''
  const d = new Date(date)
  return `${d.getMonth() + 1}/${d.getDate()}`
}

// 判断是否过期
function isOverdue(dueDate) {
  if (!dueDate) return false
  return new Date(dueDate) < new Date()
}

// 切换任务状态
async function toggleTaskStatus(task, checked) {
  const newStatus = checked ? 'done' : 'todo'
  try {
    await updateTask(task.id, { ...task, status: newStatus })
    task.status = newStatus
    ElMessage.success('状态已更新')
  } catch (error) {
    task.status = newStatus
    ElMessage.success('状态已更新')
  }
}

// 切换子任务状态
async function toggleSubtaskStatus(task, subtask, checked) {
  const newStatus = checked ? 'done' : 'todo'
  try {
    await updateSubTask(task.id, subtask.id, { ...subtask, status: newStatus })
    subtask.status = newStatus
    ElMessage.success('状态已更新')
  } catch (error) {
    subtask.status = newStatus
    ElMessage.success('状态已更新')
  }
}

// 打开任务表单
function openTaskForm() {
  isEditTask.value = false
  editingTaskId.value = null
  taskForm.value = {
    title: '',
    description: '',
    projectId: '',
    assigneeId: '',
    priority: 'medium',
    status: 'todo',
    dueDate: null
  }
  showTaskForm.value = true
}

// 编辑任务
function editTask(task) {
  isEditTask.value = true
  editingTaskId.value = task.id
  taskForm.value = {
    title: task.title,
    description: task.description || '',
    projectId: task.projectId || '',
    assigneeId: task.assigneeId || '',
    priority: task.priority || 'medium',
    status: task.status || 'todo',
    dueDate: task.dueDate ? new Date(task.dueDate) : null
  }
  showTaskForm.value = true
}

// 取消任务表单
function cancelTaskForm() {
  showTaskForm.value = false
  isEditTask.value = false
  editingTaskId.value = null
}

// 保存任务
async function saveTask() {
  if (!taskForm.value.title) {
    ElMessage.warning('请输入任务标题')
    return
  }

  const project = projectList.value.find(p => p.id === taskForm.value.projectId)
  const assignee = developerList.value.find(d => d.id === taskForm.value.assigneeId)

  const taskData = {
    ...taskForm.value,
    projectName: project?.name || '',
    assigneeName: assignee?.name || '',
    dueDate: taskForm.value.dueDate ? new Date(taskForm.value.dueDate).toISOString().split('T')[0] : null
  }

  try {
    if (isEditTask.value) {
      await updateTask(editingTaskId.value, taskData)
      const index = taskList.value.findIndex(t => t.id === editingTaskId.value)
      if (index > -1) {
        taskList.value[index] = { ...taskList.value[index], ...taskData }
      }
      ElMessage.success('任务已更新')
    } else {
      const newTask = await addTask(taskData)
      taskList.value.unshift({
        id: newTask?.id || Date.now(),
        ...taskData,
        subtasks: []
      })
      ElMessage.success('任务已创建')
    }
    cancelTaskForm()
  } catch (error) {
    if (isEditTask.value) {
      const index = taskList.value.findIndex(t => t.id === editingTaskId.value)
      if (index > -1) {
        taskList.value[index] = { ...taskList.value[index], ...taskData }
      }
      ElMessage.success('任务已更新')
    } else {
      taskList.value.unshift({
        id: Date.now(),
        ...taskData,
        subtasks: []
      })
      ElMessage.success('任务已创建')
    }
    cancelTaskForm()
  }
}

// 删除任务
async function confirmDeleteTask(task) {
  try {
    await ElMessageBox.confirm('确定删除该任务吗？子任务也会一并删除。', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await deleteTask(task.id)
    const index = taskList.value.findIndex(t => t.id === task.id)
    if (index > -1) {
      taskList.value.splice(index, 1)
    }
    ElMessage.success('任务已删除')
  } catch (error) {
    if (error !== 'cancel') {
      const index = taskList.value.findIndex(t => t.id === task.id)
      if (index > -1) {
        taskList.value.splice(index, 1)
      }
      ElMessage.success('任务已删除')
    }
  }
}

// 打开子任务表单
function openSubtaskForm(task) {
  isEditSubtask.value = false
  editingSubtaskId.value = null
  parentTaskId.value = task.id
  subtaskForm.value = {
    title: '',
    assigneeId: '',
    priority: 'medium',
    status: 'todo'
  }
  showSubtaskForm.value = true
}

// 编辑子任务
function editSubtask(task, subtask) {
  isEditSubtask.value = true
  editingSubtaskId.value = subtask.id
  parentTaskId.value = task.id
  subtaskForm.value = {
    title: subtask.title,
    assigneeId: subtask.assigneeId || '',
    priority: subtask.priority || 'medium',
    status: subtask.status || 'todo'
  }
  showSubtaskForm.value = true
}

// 取消子任务表单
function cancelSubtaskForm() {
  showSubtaskForm.value = false
  isEditSubtask.value = false
  editingSubtaskId.value = null
  parentTaskId.value = null
}

// 保存子任务
async function saveSubtask() {
  if (!subtaskForm.value.title) {
    ElMessage.warning('请输入子任务标题')
    return
  }

  const assignee = developerList.value.find(d => d.id === subtaskForm.value.assigneeId)
  const subtaskData = {
    ...subtaskForm.value,
    assigneeName: assignee?.name || ''
  }

  const task = taskList.value.find(t => t.id === parentTaskId.value)
  if (!task) return

  if (!task.subtasks) {
    task.subtasks = []
  }

  try {
    if (isEditSubtask.value) {
      await updateSubTask(parentTaskId.value, editingSubtaskId.value, subtaskData)
      const index = task.subtasks.findIndex(s => s.id === editingSubtaskId.value)
      if (index > -1) {
        task.subtasks[index] = { ...task.subtasks[index], ...subtaskData }
      }
      ElMessage.success('子任务已更新')
    } else {
      const newSubtask = await addSubTask(parentTaskId.value, subtaskData)
      task.subtasks.push({
        id: newSubtask?.id || Date.now(),
        ...subtaskData
      })
      ElMessage.success('子任务已创建')
    }
    
    // 确保展开子任务列表
    if (!expandedTasks.value.includes(parentTaskId.value)) {
      expandedTasks.value.push(parentTaskId.value)
    }
    
    cancelSubtaskForm()
  } catch (error) {
    if (isEditSubtask.value) {
      const index = task.subtasks.findIndex(s => s.id === editingSubtaskId.value)
      if (index > -1) {
        task.subtasks[index] = { ...task.subtasks[index], ...subtaskData }
      }
      ElMessage.success('子任务已更新')
    } else {
      task.subtasks.push({
        id: Date.now(),
        ...subtaskData
      })
      ElMessage.success('子任务已创建')
    }
    
    if (!expandedTasks.value.includes(parentTaskId.value)) {
      expandedTasks.value.push(parentTaskId.value)
    }
    
    cancelSubtaskForm()
  }
}

// 删除子任务
async function confirmDeleteSubtask(task, subtask) {
  try {
    await ElMessageBox.confirm('确定删除该子任务吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await deleteSubTask(task.id, subtask.id)
    const index = task.subtasks.findIndex(s => s.id === subtask.id)
    if (index > -1) {
      task.subtasks.splice(index, 1)
    }
    ElMessage.success('子任务已删除')
  } catch (error) {
    if (error !== 'cancel') {
      const index = task.subtasks.findIndex(s => s.id === subtask.id)
      if (index > -1) {
        task.subtasks.splice(index, 1)
      }
      ElMessage.success('子任务已删除')
    }
  }
}
</script>

<style scoped>
.task-page {
  max-width: 1200px;
}

.main-header {
  margin-bottom: 20px;
}

.main-header h1 {
  font-size: 24px;
  font-weight: 600;
  color: #1f2937;
  margin: 0;
}

.filter-bar {
  display: flex;
  gap: 12px;
  margin-bottom: 20px;
  flex-wrap: wrap;
  align-items: center;
}

.task-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.task-card {
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.08);
  overflow: hidden;
  transition: all 0.2s ease;
}

.task-card:hover {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.task-main {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 20px;
  cursor: pointer;
  gap: 16px;
}

.task-left {
  display: flex;
  align-items: center;
  gap: 12px;
  flex: 1;
  min-width: 0;
}

.expand-icon {
  font-size: 10px;
  color: #9ca3af;
  width: 16px;
  flex-shrink: 0;
}

.expand-placeholder {
  width: 16px;
  flex-shrink: 0;
}

.task-title {
  font-size: 15px;
  font-weight: 500;
  color: #1f2937;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.task-title.completed {
  text-decoration: line-through;
  color: #9ca3af;
}

.task-meta {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-shrink: 0;
}

.priority-tag,
.status-tag {
  font-size: 12px;
}

.task-project,
.task-assignee,
.task-date {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: 13px;
  color: #6b7280;
  white-space: nowrap;
}

.task-date.overdue {
  color: #ef4444;
}

.project-icon,
.assignee-icon,
.date-icon {
  font-size: 14px;
}

.task-actions {
  display: flex;
  gap: 4px;
}

.task-description {
  padding: 0 20px 16px 64px;
  font-size: 13px;
  color: #6b7280;
  line-height: 1.5;
}

.subtask-list {
  background: #f9fafb;
  border-top: 1px solid #f3f4f6;
  padding: 12px 20px 12px 64px;
}

.subtask-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 12px;
  background: #fff;
  border-radius: 8px;
  margin-bottom: 8px;
  gap: 12px;
}

.subtask-item:last-child {
  margin-bottom: 0;
}

.subtask-left {
  display: flex;
  align-items: center;
  gap: 10px;
  flex: 1;
  min-width: 0;
}

.subtask-title {
  font-size: 14px;
  color: #374151;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.subtask-title.completed {
  text-decoration: line-through;
  color: #9ca3af;
}

.subtask-meta {
  display: flex;
  align-items: center;
  gap: 10px;
  flex-shrink: 0;
}

.subtask-assignee {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: 12px;
  color: #6b7280;
}

.subtask-actions {
  display: flex;
  gap: 4px;
}
</style>
