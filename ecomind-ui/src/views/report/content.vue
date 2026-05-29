<template>
  <div class="page-container">
    <!-- 页面头部 -->
    <div class="page-header">
      <el-button :icon="ArrowLeft" @click="goBack">返回列表</el-button>
      <h2 class="page-title">{{ reportContent.taskName || '报告详情' }}</h2>
    </div>

    <el-row :gutter="20">
      <!-- 左侧章节目录 -->
      <el-col :span="6">
        <el-card shadow="never" class="chapter-card">
          <template #header>
            <div class="card-header">
              <span>章节目录</span>
            </div>
          </template>
          <el-menu
            :default-active="activeChapter"
            class="chapter-menu"
            @select="handleChapterSelect"
          >
            <el-menu-item
              v-for="chapter in chapters"
              :key="chapter.chapterNo"
              :index="chapter.chapterNo.toString()"
            >
              <span class="chapter-index">第{{ chapter.chapterNo }}章</span>
              <span class="chapter-title">{{ chapter.chapterTitle }}</span>
            </el-menu-item>
          </el-menu>
        </el-card>
      </el-col>

      <!-- 右侧章节内容 -->
      <el-col :span="18">
        <el-card shadow="never" class="content-card" v-loading="contentLoading">
          <template #header>
            <div class="card-header">
              <span>{{ currentChapter?.chapterTitle }}</span>
              <div class="header-actions">
                <el-button :icon="Download" size="small" @click="handleDownload">
                  下载报告
                </el-button>
              </div>
            </div>
          </template>

          <!-- 章节内容 -->
          <div class="chapter-content" v-if="currentChapter">
            <div
              class="content-html"
              v-html="currentChapter.chapterContent"
            />

            <!-- 图表数据 -->
            <div v-if="currentChapter.chartsData" class="charts-section">
              <el-divider>相关图表</el-divider>
              <div class="charts-grid">
                <el-card
                  v-for="(chart, index) in parsedCharts"
                  :key="index"
                  shadow="hover"
                  class="chart-item"
                >
                  <h4>{{ chart.title }}</h4>
                  <div :ref="el => setChartRef(el, index)" class="chart-container" />
                </el-card>
              </div>
            </div>
          </div>

          <el-empty v-else description="暂无章节内容" />
        </el-card>
      </el-col>
    </el-row>

    <!-- 任务信息卡片 -->
    <el-card shadow="never" class="info-card" style="margin-top: 20px">
      <template #header>
        <span>任务信息</span>
      </template>
      <el-descriptions :column="3" border>
        <el-descriptions-item label="任务名称">{{ reportContent.taskName }}</el-descriptions-item>
        <el-descriptions-item label="报告类型">{{ getTaskTypeText(reportContent.taskType) }}</el-descriptions-item>
        <el-descriptions-item label="报告年度">{{ reportContent.reportYear }}</el-descriptions-item>
        <el-descriptions-item label="任务状态">
          <el-tag :type="getStatusType(reportContent.taskStatus)" size="small">
            {{ getStatusText(reportContent.taskStatus) }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="AI 模型">{{ reportContent.aiModel }}</el-descriptions-item>
        <el-descriptions-item label="报告格式">{{ reportContent.reportFormat }}</el-descriptions-item>
        <el-descriptions-item label="语言">{{ reportContent.language }}</el-descriptions-item>
        <el-descriptions-item label="Prompt Tokens">{{ reportContent.promptTokens || 0 }}</el-descriptions-item>
        <el-descriptions-item label="Completion Tokens">{{ reportContent.completionTokens || 0 }}</el-descriptions-item>
        <el-descriptions-item label="开始时间" :span="3">{{ reportContent.startTime }}</el-descriptions-item>
        <el-descriptions-item label="完成时间" :span="3">{{ reportContent.endTime }}</el-descriptions-item>
        <el-descriptions-item v-if="reportContent.errorMsg" label="错误信息" :span="3">
          <span style="color: #ef4444">{{ reportContent.errorMsg }}</span>
        </el-descriptions-item>
      </el-descriptions>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted, nextTick } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ArrowLeft, Download } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import * as echarts from 'echarts'
import { getReportContent, getReportTask } from '@/api/report/task'

const route = useRoute()
const router = useRouter()
const contentLoading = ref(false)
const activeChapter = ref('1')
const chartRefs = ref([])
const chartInstances = ref([])

const taskId = computed(() => route.query.taskId)

const reportContent = ref({})
const chapters = ref([])

const currentChapter = computed(() => {
  return chapters.value.find(c => c.chapterNo.toString() === activeChapter.value)
})

const parsedCharts = computed(() => {
  if (!currentChapter.value?.chartsData) return []
  try {
    return JSON.parse(currentChapter.value.chartsData)
  } catch {
    return []
  }
})

// 状态文本映射
const getTaskTypeText = (type) => {
  const map = {
    '1': '碳排放报告',
    '2': 'ESG 报告',
    '3': '减排计划',
    '4': '供应链分析',
    '5': '其他'
  }
  return map[type] || '未知'
}

const getStatusText = (status) => {
  const map = {
    '0': '待生成',
    '1': '生成中',
    '2': '已完成',
    '3': '失败'
  }
  return map[status] || '未知'
}

const getStatusType = (status) => {
  const map = {
    '0': 'info',
    '1': 'primary',
    '2': 'success',
    '3': 'danger'
  }
  return map[status] || 'info'
}

// 加载报告内容
const loadContent = async () => {
  if (!taskId.value) return

  contentLoading.value = true
  try {
    // 加载任务详情
    const taskRes = await getReportTask(taskId.value)
    reportContent.value = taskRes.data || {}

    // 加载章节内容
    const contentRes = await getReportContent(taskId.value)
    chapters.value = contentRes.data?.chapters || []

    // 渲染图表
    if (chapters.value.length > 0) {
      await nextTick()
      renderCharts()
    }
  } catch (error) {
    console.error('加载报告内容失败:', error)
    ElMessage.error('加载报告内容失败')
  } finally {
    contentLoading.value = false
  }
}

// 渲染图表
const renderCharts = () => {
  // 销毁旧实例
  chartInstances.value.forEach(instance => instance?.dispose())
  chartInstances.value = []

  // 创建新实例
  parsedCharts.value.forEach((chart, index) => {
    const el = chartRefs.value[index]
    if (el && chart.option) {
      const instance = echarts.init(el)
      instance.setOption(chart.option)
      chartInstances.value.push(instance)
    }
  })
}

// 设置图表 ref
const setChartRef = (el, index) => {
  if (el) {
    chartRefs.value[index] = el
  }
}

// 切换章节
const handleChapterSelect = (index) => {
  activeChapter.value = index
}

// 返回
const goBack = () => {
  router.back()
}

// 下载报告
const handleDownload = () => {
  ElMessage.info('报告下载功能开发中...')
}

onMounted(() => {
  loadContent()

  // 窗口大小变化时重新渲染图表
  window.addEventListener('resize', () => {
    chartInstances.value.forEach(instance => instance?.resize())
  })
})

onBeforeUnmount(() => {
  // 销毁图表实例
  chartInstances.value.forEach(instance => instance?.dispose())
})
</script>

<style scoped lang="scss">
@use '@/styles/variables.scss' as *;

.page-container {
  padding: 24px;
}

.page-header {
  display: flex;
  align-items: center;
  gap: 16px;
  margin-bottom: 20px;

  .page-title {
    font-size: 20px;
    font-weight: 600;
    color: $slate-900;
    margin: 0;
  }
}

.chapter-card {
  border-radius: $radius-lg;
  border: 1px solid $slate-200;
  position: sticky;
  top: 20px;

  :deep(.el-card__header) {
    padding: 16px 20px;
  }
}

.chapter-menu {
  border-right: none;
  max-height: calc(100vh - 200px);
  overflow-y: auto;

  .chapter-index {
    font-size: 12px;
    color: $slate-400;
    margin-right: 8px;
  }

  .chapter-title {
    font-size: 14px;
    color: $slate-700;
  }
}

.content-card {
  border-radius: $radius-lg;
  border: 1px solid $slate-200;

  :deep(.el-card__header) {
    padding: 16px 20px;
  }

  :deep(.el-card__body) {
    padding: 24px;
  }
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.chapter-content {
  .content-html {
    font-size: 15px;
    line-height: 1.8;
    color: $slate-700;

    :deep(h1), :deep(h2), :deep(h3) {
      color: $slate-900;
      margin-top: 24px;
      margin-bottom: 12px;
    }

    :deep(p) {
      margin-bottom: 12px;
    }

    :deep(table) {
      width: 100%;
      border-collapse: collapse;
      margin: 16px 0;

      th, td {
        border: 1px solid $slate-200;
        padding: 8px 12px;
        text-align: left;
      }

      th {
        background: $slate-50;
        font-weight: 600;
      }
    }
  }
}

.charts-section {
  margin-top: 32px;
}

.charts-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(400px, 1fr));
  gap: 20px;
}

.chart-item {
  border-radius: $radius-lg;
  border: 1px solid $slate-200;

  h4 {
    font-size: 15px;
    font-weight: 600;
    color: $slate-800;
    margin: 0 0 16px;
  }

  .chart-container {
    width: 100%;
    height: 300px;
  }
}

.info-card {
  border-radius: $radius-lg;
  border: 1px solid $slate-200;

  :deep(.el-card__header) {
    padding: 16px 20px;
  }
}
</style>
