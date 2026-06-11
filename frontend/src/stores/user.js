import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { authApi } from '../api'

export const useUserStore = defineStore('user', () => {
  const token = ref(localStorage.getItem('token') || '')
  const username = ref(localStorage.getItem('username') || '')
  const userInfo = ref(null)

  const isLoggedIn = computed(() => !!token.value)

  const login = async (usernameInput, password) => {
    try {
      const res = await authApi.login(usernameInput, password)
      token.value = res.token
      username.value = usernameInput
      localStorage.setItem('token', res.token)
      localStorage.setItem('username', usernameInput)
      return { success: true }
    } catch (error) {
      return { success: false, error: error.response?.data?.message || '登录失败' }
    }
  }

  const logout = () => {
    token.value = ''
    username.value = ''
    userInfo.value = null
    localStorage.removeItem('token')
    localStorage.removeItem('username')
  }

  const fetchUserInfo = async () => {
    if (!token.value) return
    try {
      const res = await authApi.getCurrentUser()
      userInfo.value = res
    } catch (error) {
      logout()
    }
  }

  return {
    token,
    username,
    userInfo,
    isLoggedIn,
    login,
    logout,
    fetchUserInfo
  }
})