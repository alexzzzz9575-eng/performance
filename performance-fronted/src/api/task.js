import request from './request'

// 获取任务列表
export function getTasks(params) {
  return request.get('/tasks', { params })
}

// 获取单个任务详情
export function getTaskById(id) {
  return request.get(`/tasks/${id}`)
}

// 创建任务
export function addTask(data) {
  return request.post('/tasks', data)
}

// 更新任务
export function updateTask(id, data) {
  return request.put(`/tasks/${id}`, data)
}

// 删除任务
export function deleteTask(id) {
  return request.delete(`/tasks/${id}`)
}

// 获取子任务列表
export function getSubTasks(parentId) {
  return request.get(`/tasks/${parentId}/subtasks`)
}

// 创建子任务
export function addSubTask(parentId, data) {
  return request.post(`/tasks/${parentId}/subtasks`, data)
}

// 更新子任务
export function updateSubTask(parentId, subTaskId, data) {
  return request.put(`/tasks/${parentId}/subtasks/${subTaskId}`, data)
}

// 删除子任务
export function deleteSubTask(parentId, subTaskId) {
  return request.delete(`/tasks/${parentId}/subtasks/${subTaskId}`)
}
