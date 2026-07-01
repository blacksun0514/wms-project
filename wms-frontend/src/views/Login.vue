<template>
  <div class="login-container">
    <div class="login-left">
      <div class="login-logo">
        <div class="logo-icon">
          <el-icon size="48"><HomeFilled /></el-icon>
        </div>
        <h1 class="logo-title">仓库管理系统</h1>
        <p class="logo-desc">Warehouse Management System</p>
      </div>
      <div class="login-features">
        <div class="feature-item">
          <el-icon size="32" color="#409eff"><Box /></el-icon>
          <span>智能库存管理</span>
        </div>
        <div class="feature-item">
          <el-icon size="32" color="#67c23a"><Download /></el-icon>
          <span>高效入库流程</span>
        </div>
        <div class="feature-item">
          <el-icon size="32" color="#e6a23c"><Upload /></el-icon>
          <span>便捷出库管理</span>
        </div>
        <div class="feature-item">
          <el-icon size="32" color="#f56c6c"><DataAnalysis /></el-icon>
          <span>实时数据统计</span>
        </div>
      </div>
    </div>
    <div class="login-right">
      <div class="login-card">
        <h2 class="card-title">欢迎登录</h2>
        <p class="card-desc">请输入您的账号信息</p>
        <el-form :model="loginForm" :rules="rules" ref="loginFormRef" class="login-form">
          <el-form-item prop="username">
            <el-input
              v-model="loginForm.username"
              placeholder="用户名"
              :prefix-icon="User"
              size="large"
            />
          </el-form-item>
          <el-form-item prop="password">
            <el-input
              v-model="loginForm.password"
              type="password"
              placeholder="密码"
              :prefix-icon="Lock"
              size="large"
              @keyup.enter="handleLogin"
            />
          </el-form-item>
          <el-form-item>
            <el-button
              type="primary"
              size="large"
              class="login-btn"
              :loading="loading"
              @click="handleLogin"
            >
              登 录
            </el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { HomeFilled, Box, Download, Upload, DataAnalysis, User, Lock } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { login } from '../api/auth'

const router = useRouter()

const loginFormRef = ref(null)
const loading = ref(false)

const loginForm = reactive({
  username: '',
  password: ''
})

const rules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 3, max: 20, message: '用户名长度在3到20个字符', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度在6到20个字符', trigger: 'blur' }
  ]
}

const handleLogin = async () => {
  if (!loginFormRef.value) return
  await loginFormRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true
      try {
        const response = await login(loginForm)
        if (response.code === 200) {
          localStorage.setItem('userId', response.data.userId)
          localStorage.setItem('username', response.data.username)
          localStorage.setItem('realName', response.data.realName)
          ElMessage.success('登录成功')
          router.push('/dashboard')
        } else {
          ElMessage.error(response.message || '登录失败')
        }
      } catch (error) {
        ElMessage.error('登录失败，请稍后重试')
      } finally {
        loading.value = false
      }
    }
  })
}
</script>

<style scoped>
.login-container {
  display: flex;
  height: 100vh;
}

.login-left {
  flex: 1;
  background: linear-gradient(135deg, #1e293b 0%, #334155 100%);
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  padding: 60px;
}

.login-logo {
  text-align: center;
  margin-bottom: 80px;
}

.logo-icon {
  width: 80px;
  height: 80px;
  border-radius: 16px;
  background: linear-gradient(135deg, #409eff 0%, #667eea 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 20px;
  color: white;
}

.logo-title {
  font-size: 32px;
  font-weight: 700;
  color: #f1f5f9;
  margin-bottom: 8px;
}

.logo-desc {
  font-size: 14px;
  color: #94a3b8;
}

.login-features {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 30px;
}

.feature-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 12px;
  color: #cbd5e1;
  font-size: 14px;
}

.login-right {
  width: 480px;
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: #f8fafc;
}

.login-card {
  width: 100%;
  max-width: 400px;
  padding: 48px 40px;
  background-color: white;
  border-radius: 16px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.08);
}

.card-title {
  font-size: 24px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 8px;
}

.card-desc {
  font-size: 14px;
  color: #64748b;
  margin-bottom: 32px;
}

.login-form {
  width: 100%;
}

.login-form :deep(.el-form-item) {
  margin-bottom: 20px;
}

.login-btn {
  width: 100%;
  height: 44px;
  font-size: 16px;
  font-weight: 500;
}
</style>