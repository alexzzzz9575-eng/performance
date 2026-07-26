import request from './request'

export function getDevelopers() {
  return request.get('/developers')
}

export function getDeveloperById(id) {
  return request.get(`/developers/${id}`)
}

export function addDeveloper(data) {
  return request.post('/developers', data)
}

export function updateDeveloper(id, data) {
  return request.put(`/developers/${id}`, data)
}

export function deleteDeveloper(id) {
  return request.delete(`/developers/${id}`)
}
