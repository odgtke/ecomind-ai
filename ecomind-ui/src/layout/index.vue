<template>
  <el-container class="layout-container">
    <!-- 侧边栏 -->
    <el-aside
      :width="appStore.sidebarCollapsed ? '64px' : '240px'"
      class="sidebar"
    >
      <div class="logo" :class="{ collapsed: appStore.sidebarCollapsed }">
        <el-icon :size="28" class="logo-icon"><ChromeFilled /></el-icon>
        <span v-show="!appStore.sidebarCollapsed" class="logo-text">绿色低碳平台</span>
      </div>

      <el-menu
        :default-active="$route.path"
        :collapse="appStore.sidebarCollapsed"
        :collapse-transition="false"
        router
        class="sidebar-menu"
      >
        <template v-for="item in menuList" :key="item.path || item.title">
          <el-sub-menu v-if="item.children" :index="item.title">
            <template #title>
              <el-icon><component :is="item.icon" /></el-icon>
              <span>{{ item.title }}</span>
            </template>
            <el-menu-item
              v-for="child in item.children"
              :key="child.path"
              :index="child.path"
            >
              <el-icon><component :is="child.icon" /></el-icon>
              <template #title>
                <span>{{ child.title }}</span>
              </template>
            </el-menu-item>
          </el-sub-menu>
          <el-menu-item v-else :index="item.path">
            <el-icon><component :is="item.icon" /></el-icon>
            <template #title>
              <span>{{ item.title }}</span>
            </template>
          </el-menu-item>
        </template>
      </el-menu>

      <div class="sidebar-footer" :class="{ collapsed: appStore.sidebarCollapsed }">
        <el-tooltip
          v-if="appStore.sidebarCollapsed"
          content="展开侧边栏"
          placement="right"
        >
          <el-button link @click="appStore.toggleSidebar">
            <el-icon><Expand /></el-icon>
          </el-button>
        </el-tooltip>
        <el-button v-else link @click="appStore.toggleSidebar">
          <el-icon><Fold /></el-icon>
          <span class="ml-2">收起菜单</span>
        </el-button>
      </div>
    </el-aside>

    <el-container class="main-wrapper">
      <!-- 顶部导航 -->
      <el-header class="header">
        <div class="breadcrumb">
          <el-breadcrumb>
            <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
            <el-breadcrumb-item
              v-for="(item, index) in breadcrumbList"
              :key="index"
              :to="item.path ? { path: item.path } : undefined"
            >
              {{ item.title }}
            </el-breadcrumb-item>
          </el-breadcrumb>
        </div>

        <div class="header-right">
          <el-tooltip content="全屏" placement="bottom">
            <el-button link class="header-btn" @click="toggleFullscreen">
              <el-icon><FullScreen /></el-icon>
            </el-button>
          </el-tooltip>

          <el-dropdown @command="handleCommand">
            <div class="user-info">
              <el-avatar :size="32" :icon="UserFilled" class="user-avatar" />
              <span class="user-name">{{ userStore.userInfo?.nickname || '管理员' }}</span>
              <el-icon class="user-arrow"><ArrowDown /></el-icon>
            </div>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="profile">
                  <el-icon><User /></el-icon>个人中心
                </el-dropdown-item>
                <el-dropdown-item divided command="logout">
                  <el-icon><SwitchButton /></el-icon>退出登录
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>

      <!-- 主内容区 -->
      <el-main class="main-content">
        <router-view v-slot="{ Component }">
          <transition name="fade" mode="out-in">
            <component :is="Component" />
          </transition>
        </router-view>
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup lang="ts">
import { useRouter, useRoute } from 'vue-router'
import { computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  ChromeFilled, Fold, Expand, FullScreen, UserFilled,
  ArrowDown, User, SwitchButton
} from '@element-plus/icons-vue'
import { useAppStore } from '@/store/app'
import { useUserStore } from '@/store/user'

const router = useRouter()
const route = useRoute()
const appStore = useAppStore()
const userStore = useUserStore()

const breadcrumbList = computed(() => {
  const list: { title: string; path?: string }[] = []
  const path = route.path
  if (path.startsWith('/system/')) {
    list.push({ title: '系统管理' })
  }
  list.push({ title: route.meta.title as string })
  return list
})

interface MenuItem {
  path?: string
  title: string
  icon: string
  children?: MenuItem[]
}

const menuList: MenuItem[] = [
  { path: '/dashboard', title: '仪表盘', icon: 'DataLine' },
  { path: '/carbon', title: '碳核算管理', icon: 'Coordinate' },
  { path: '/report', title: 'AI智能报告', icon: 'Document' },
  { path: '/supply', title: '供应链碳足迹', icon: 'Connection' },
  { path: '/visual', title: '数据可视化大屏', icon: 'Monitor' },
  {
    title: '系统管理',
    icon: 'Setting',
    children: [
      { path: '/system/user', title: '用户管理', icon: 'User' },
      { path: '/system/role', title: '角色管理', icon: 'UserFilled' },
      { path: '/system/menu', title: '菜单管理', icon: 'Menu' },
      { path: '/system/dept', title: '部门管理', icon: 'OfficeBuilding' },
      { path: '/system/post', title: '岗位管理', icon: 'Suitcase' },
      { path: '/system/dict', title: '字典管理', icon: 'Collection' },
      { path: '/system/config', title: '参数管理', icon: 'Tools' }
    ]
  }
]

const toggleFullscreen = () => {
  if (!document.fullscreenElement) {
    document.documentElement.requestFullscreen()
  } else {
    document.exitFullscreen()
  }
}

const handleCommand = (command: string) => {
  switch (command) {
    case 'profile':
      ElMessage.info('个人中心功能开发中')
      break
    case 'logout':
      ElMessageBox.confirm('确认退出登录吗？', '提示', {
        confirmButtonText: '确认',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        userStore.logout()
        router.push('/login')
        ElMessage.success('已退出登录')
      })
      break
  }
}
</script>

<style scoped lang="scss">
@use '@/styles/variables.scss' as *;

.layout-container {
  height: 100vh;
}

.sidebar {
  background: $slate-900;
  transition: width 0.3s ease;
  display: flex;
  flex-direction: column;

  .logo {
    height: 60px;
    display: flex;
    align-items: center;
    padding: 0 20px;
    color: #fff;
    border-bottom: 1px solid rgba(255, 255, 255, 0.06);
    transition: all 0.3s ease;

    &.collapsed {
      justify-content: center;
      padding: 0;
    }

    .logo-icon {
      color: $green-400;
      flex-shrink: 0;
    }

    .logo-text {
      margin-left: 12px;
      font-size: 18px;
      font-weight: 700;
      white-space: nowrap;
    }
  }

  .sidebar-menu {
    flex: 1;
    border-right: none;
    background: transparent;
    padding: 12px 0;

    :deep(.el-menu-item) {
      color: $slate-400;
      height: 48px;
      line-height: 48px;
      margin: 4px 12px;
      border-radius: $radius-md;

      &:hover {
        color: #fff;
        background: rgba(255, 255, 255, 0.05);
      }

      &.is-active {
        color: $green-400;
        background: rgba(34, 197, 94, 0.1);
        font-weight: 600;
      }

      .el-icon {
        font-size: 18px;
      }
    }

    :deep(.el-sub-menu) {
      .el-sub-menu__title {
        color: $slate-400;
        height: 48px;
        line-height: 48px;
        margin: 4px 12px;
        border-radius: $radius-md;

        &:hover {
          color: #fff;
          background: rgba(255, 255, 255, 0.05);
        }

        .el-icon {
          font-size: 18px;
        }
      }

      &.is-active .el-sub-menu__title {
        color: $green-400;
      }

      .el-menu {
        background: transparent;
      }
    }
  }

  .sidebar-footer {
    padding: 16px 20px;
    border-top: 1px solid rgba(255, 255, 255, 0.06);
    display: flex;
    align-items: center;
    color: $slate-500;

    &.collapsed {
      justify-content: center;
      padding: 16px 0;
    }

    .el-button {
      color: $slate-500;
      font-size: 14px;

      &:hover {
        color: #fff;
      }
    }
  }
}

.main-wrapper {
  background: $slate-50;
}

.header {
  height: 60px;
  background: #fff;
  border-bottom: 1px solid $slate-200;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;

  .breadcrumb {
    :deep(.el-breadcrumb__item) {
      font-size: 14px;

      .el-breadcrumb__inner.is-link {
        color: $slate-500;
        font-weight: 400;

        &:hover {
          color: $green-600;
        }
      }

      &:last-child .el-breadcrumb__inner {
        color: $slate-800;
        font-weight: 500;
      }
    }
  }

  .header-right {
    display: flex;
    align-items: center;
    gap: 8px;

    .header-btn {
      color: $slate-500;
      font-size: 18px;
      padding: 8px;

      &:hover {
        color: $slate-800;
        background: $slate-100;
      }
    }

    .user-info {
      display: flex;
      align-items: center;
      gap: 8px;
      padding: 4px 12px 4px 4px;
      border-radius: $radius-lg;
      cursor: pointer;
      transition: background 0.2s;

      &:hover {
        background: $slate-100;
      }

      .user-avatar {
        background: $green-100;
        color: $green-700;
      }

      .user-name {
        font-size: 14px;
        color: $slate-700;
      }

      .user-arrow {
        color: $slate-400;
        font-size: 12px;
      }
    }
  }
}

.main-content {
  padding: 24px;
  overflow-y: auto;
}

// 页面切换动画
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.2s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}

.ml-2 {
  margin-left: 8px;
}
</style>
