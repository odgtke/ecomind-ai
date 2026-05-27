<template>
  <div class="login-container">
    <div class="login-bg">
      <div class="bg-circle circle-1"></div>
      <div class="bg-circle circle-2"></div>
      <div class="bg-circle circle-3"></div>
    </div>

    <div class="login-wrapper">
      <div class="login-brand">
        <div class="brand-logo">
          <el-icon :size="48" color="#16A34A"><ChromeFilled /></el-icon>
        </div>
        <h1 class="brand-title">绿色低碳智慧管理平台</h1>
        <p class="brand-subtitle">Green Low-Carbon Smart Management Platform</p>
      </div>

      <el-card class="login-card" shadow="never">
        <h2 class="login-title">欢迎登录</h2>
        <p class="login-desc">请使用您的账号密码登录系统</p>

        <el-form
          ref="loginFormRef"
          :model="loginForm"
          :rules="loginRules"
          size="large"
          @keyup.enter="handleLogin"
        >
          <el-form-item prop="username">
            <el-input
              v-model="loginForm.username"
              placeholder="用户名"
              :prefix-icon="User"
              clearable
            />
          </el-form-item>

          <el-form-item prop="password">
            <el-input
              v-model="loginForm.password"
              type="password"
              placeholder="密码"
              :prefix-icon="Lock"
              show-password
              clearable
            />
          </el-form-item>

          <el-form-item>
            <el-button
              type="primary"
              class="login-btn"
              :loading="loading"
              @click="handleLogin"
            >
              登 录
            </el-button>
          </el-form-item>
        </el-form>

        <div class="login-footer">
          <span>绿色低碳 · 智慧未来</span>
        </div>
      </el-card>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, Lock, ChromeFilled } from '@element-plus/icons-vue'
import type { FormInstance, FormRules } from 'element-plus'
import { useUserStore } from '@/store/user'
import type { LoginForm } from '@/types'

const router = useRouter()
const userStore = useUserStore()
const loading = ref(false)
const loginFormRef = ref<FormInstance>()

const loginForm = reactive<LoginForm>({
  username: 'admin',
  password: 'admin123'
})

const loginRules: FormRules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, message: '密码长度不能少于6位', trigger: 'blur' }
  ]
}

const handleLogin = async () => {
  if (!loginFormRef.value) return

  try {
    await loginFormRef.value.validate()
    loading.value = true

    // 模拟登录（实际环境调用 API）
    // await userStore.login(loginForm)
    userStore.setToken('mock-token-' + Date.now())
    ElMessage.success('登录成功')
    router.push('/')
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}
</script>

<style scoped lang="scss">
@use '@/styles/variables.scss' as *;

.login-container {
  position: relative;
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #F0FDF4 0%, #E0F2FE 50%, #F0FDF4 100%);
  overflow: hidden;
}

.login-bg {
  position: absolute;
  inset: 0;
  pointer-events: none;
  overflow: hidden;
}

.bg-circle {
  position: absolute;
  border-radius: 50%;
  opacity: 0.4;

  &.circle-1 {
    width: 600px;
    height: 600px;
    background: radial-gradient(circle, rgba(34, 197, 94, 0.2) 0%, transparent 70%);
    top: -200px;
    right: -100px;
  }

  &.circle-2 {
    width: 500px;
    height: 500px;
    background: radial-gradient(circle, rgba(59, 130, 246, 0.15) 0%, transparent 70%);
    bottom: -150px;
    left: -100px;
  }

  &.circle-3 {
    width: 300px;
    height: 300px;
    background: radial-gradient(circle, rgba(16, 185, 129, 0.15) 0%, transparent 70%);
    top: 50%;
    left: 50%;
    transform: translate(-50%, -50%);
  }
}

.login-wrapper {
  position: relative;
  z-index: 1;
  width: 100%;
  max-width: 420px;
  padding: 0 20px;
}

.login-brand {
  text-align: center;
  margin-bottom: 32px;

  .brand-logo {
    margin-bottom: 16px;
  }

  .brand-title {
    font-size: 28px;
    font-weight: 700;
    color: $slate-900;
    margin: 0 0 8px;
  }

  .brand-subtitle {
    font-size: 15px;
    color: $slate-500;
    margin: 0;
  }
}

.login-card {
  border-radius: $radius-xl;
  border: 1px solid $slate-200;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);

  :deep(.el-card__body) {
    padding: 40px 32px;
  }
}

.login-title {
  font-size: 22px;
  font-weight: 600;
  color: $slate-900;
  margin: 0 0 8px;
  text-align: center;
}

.login-desc {
  font-size: 14px;
  color: $slate-500;
  margin: 0 0 28px;
  text-align: center;
}

.login-btn {
  width: 100%;
  height: 44px;
  font-size: 15px;
  border-radius: $radius-md;
}

.login-footer {
  margin-top: 24px;
  text-align: center;
  font-size: 13px;
  color: $slate-400;
}

@media (max-width: 480px) {
  .login-card :deep(.el-card__body) {
    padding: 28px 20px;
  }
}
</style>
