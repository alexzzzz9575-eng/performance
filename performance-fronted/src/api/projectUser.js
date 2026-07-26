import request from './request'

export function getProjectsWithUsers() {
  return request.get('/project-users')
}

export function getUsersByProjectId(projectId) {
  return request.get(`/project-users/${projectId}/users`)
}

export function saveProjectUsers(projectId, userIds) {
  return request.post('/project-users', { projectId, userIds })
}
