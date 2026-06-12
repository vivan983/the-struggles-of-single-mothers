import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { authApi } from '@/api/auth'
import router from '@/router'

export const useAuthStore = defineStore('auth', () => {
  const user = ref(null)
  const token = ref(localStorage.getItem('token') || null)
  const refreshToken = ref(localStorage.getItem('refreshToken') || null)

  const isAuthenticated = computed(() => !!token.value)
  const isAdmin = computed(() => user.value?.role === 'SUPER_ADMIN' || user.value?.role === 'EDITOR' || user.value?.role === 'MODERATOR')

  async function login(email, password) {
    const response = await authApi.login(email, password)
    const data = response.data.data
    token.value = data.accessToken
    refreshToken.value = data.refreshToken
    user.value = { id: data.userId, email: data.email, name: data.name, role: data.role }
    localStorage.setItem('token', data.accessToken)
    localStorage.setItem('refreshToken', data.refreshToken)
    return data
  }

  function logout() {
    token.value = null
    refreshToken.value = null
    user.value = null
    localStorage.removeItem('token')
    localStorage.removeItem('refreshToken')
    router.push('/admin/login')
  }

  async function refreshAccessToken() {
    try {
      const response = await authApi.refreshToken(refreshToken.value)
      const data = response.data.data
      token.value = data.accessToken
      refreshToken.value = data.refreshToken
      localStorage.setItem('token', data.accessToken)
      localStorage.setItem('refreshToken', data.refreshToken)
      return data.accessToken
    } catch {
      logout()
      return null
    }
  }

  return { user, token, refreshToken, isAuthenticated, isAdmin, login, logout, refreshAccessToken }
})
