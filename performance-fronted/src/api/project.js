import request from './request'

export function getProjects() {
  return request.get('/projects')
}

export function getProjectById(id) {
  return request.get(`/projects/${id}`)
}

export function addProject(data) {
  return request.post('/projects', data)
}

export function updateProject(id, data) {
  return request.put(`/projects/${id}`, data)
}

export function deleteProject(id) {
  return request.delete(`/projects/${id}`)
}
