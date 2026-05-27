import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import Cookies from 'js-cookie'
import type { UserInfo, LoginForm } from '@/types'
import * as authApi from '@/api/auth'

const TOKEN_KEY = 'ecomind_token'

export const useUserStore = defineStore('user', () => {
  const token = ref<string>(Cookies.get(TOKEN_KEY) || '')
  const userInfo = ref<UserInfo | null>(null)

  const isLoggedIn = computed(() => !!token.value)

  const setToken = (value: string) => {
    token.value = value
    Cookies.set(TOKEN_KEY, value, { expires: 1 })
  }

  const clearToken = () => {
    token.value = ''
    userInfo.value = null
    Cookies.remove(TOKEN_KEY)
  }

  const login = async (form: LoginForm) => {
    const res = await authApi.login(form)
    if (res.data?.token) {
      setToken(res.data.token)
      await fetchUserInfo()
    }
    return res
  }

  const fetchUserInfo = async () => {
    try {
      const res = await authApi.getUserInfo()
      userInfo.value = res.data
      return res.data
    } catch {
      clearToken()
      return null
    }
  }

  const logout = async () => {
    try {
      await authApi.logout()
    } finally {
      clearToken()
    }
  }

  return {
    token,
    userInfo,
    isLoggedIn,
    setToken,
    login,
    logout,
    fetchUserInfo,
    clearToken
  }
})
