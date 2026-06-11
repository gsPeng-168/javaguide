import axios from 'axios'

const api = axios.create({
  baseURL: '/api',
  timeout: 60000
})

api.interceptors.request.use(
  config => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

api.interceptors.response.use(
  response => {
    if (response.data && response.data.code === 200) {
      return response.data.data
    }
    return response.data
  },
  error => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token')
      localStorage.removeItem('username')
      window.location.href = '/login'
    }
    return Promise.reject(error)
  }
)

export const authApi = {
  login(username, password) {
    return api.post('/auth/login', { username, password })
  },
  register(data) {
    return api.post('/auth/register', data)
  },
  getCurrentUser() {
    return api.get('/auth/me')
  }
}

export const knowledgeApi = {
  getAll() {
    return api.get('/knowledge')
  },
  getPaged(page = 0, size = 10) {
    return api.get('/knowledge/paged', { params: { page, size } })
  },
  getById(id) {
    return api.get(`/knowledge/${id}`)
  },
  getByCategory(category) {
    return api.get(`/knowledge/category/${category}`)
  },
  getByCategoryPaged(category, page = 0, size = 10) {
    return api.get(`/knowledge/category/${category}/paged`, { params: { page, size } })
  },
  search(keyword) {
    return api.get('/knowledge/search', { params: { keyword } })
  },
  searchPaged(keyword, page = 0, size = 10) {
    return api.get('/knowledge/search/paged', { params: { keyword, page, size } })
  },
  create(data) {
    return api.post('/knowledge', data)
  },
  update(id, data) {
    return api.put(`/knowledge/${id}`, data)
  },
  delete(id) {
    return api.delete(`/knowledge/${id}`)
  }
}

export const interviewApi = {
  getAll() {
    return api.get('/interview')
  },
  getPaged(page = 0, size = 10) {
    return api.get('/interview/paged', { params: { page, size } })
  },
  getById(id) {
    return api.get(`/interview/${id}`)
  },
  getByCategory(category) {
    return api.get(`/interview/category/${category}`)
  },
  getByCategoryPaged(category, page = 0, size = 10) {
    return api.get(`/interview/category/${category}/paged`, { params: { page, size } })
  },
  getByDifficulty(difficulty) {
    return api.get(`/interview/difficulty/${difficulty}`)
  },
  getByDifficultyPaged(difficulty, page = 0, size = 10) {
    return api.get(`/interview/difficulty/${difficulty}/paged`, { params: { page, size } })
  },
  search(keyword) {
    return api.get('/interview/search', { params: { keyword } })
  },
  searchPaged(keyword, page = 0, size = 10) {
    return api.get('/interview/search/paged', { params: { keyword, page, size } })
  },
  create(data) {
    return api.post('/interview', data)
  },
  update(id, data) {
    return api.put(`/interview/${id}`, data)
  },
  delete(id) {
    return api.delete(`/interview/${id}`)
  }
}

export const aiApi = {
  chat(message) {
    return api.post('/ai/chat', message, { headers: { 'Content-Type': 'text/plain' } })
  },
  generateAnswer(question) {
    return api.post('/ai/answer', question, { headers: { 'Content-Type': 'text/plain' } })
  },
  explainKnowledge(topic) {
    return api.post('/ai/explain', topic, { headers: { 'Content-Type': 'text/plain' } })
  },
  mockInterview(category, difficulty) {
    return api.post('/ai/mock-interview', null, { params: { category, difficulty } })
  }
}

export default api
