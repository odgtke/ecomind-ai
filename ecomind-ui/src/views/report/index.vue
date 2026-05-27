<template>
  <div class="page-container">
    <!-- AI 助手入口 -->
    <el-card shadow="never" class="ai-card mb-5">
      <div class="ai-intro">
        <div class="ai-icon">
          <el-icon :size="40" color="#16A34A"><Cpu /></el-icon>
        </div>
        <div class="ai-content">
          <h3>EcoMind AI 智能报告助手</h3>
          <p>基于大语言模型和碳核算数据，自动生成符合 GRI、TCFD、CDP 等国际标准的企业碳排放披露报告</p>
          <el-button type="primary" :icon="DocumentAdd" size="large" @click="showCreateDialog = true">
            新建 AI 报告
          </el-button>
        </div>
      </div>
    </el-card>

    <!-- 报告列表 -->
    <el-card shadow="never" class="list-card">
      <template #header>
        <div class="card-header">
          <span>报告列表</span>
          <el-radio-group v-model="filterStatus" size="small">
            <el-radio-button label="all">全部</el-radio-button>
            <el-radio-button label="completed">已完成</el-radio-button>
            <el-radio-button label="generating">生成中</el-radio-button>
            <el-radio-button label="draft">草稿</el-radio-button>
          </el-radio-group>
        </div>
      </template>

      <el-empty v-if="filteredReports.length === 0" description="暂无报告" />

      <div v-else class="report-grid">
        <el-card
          v-for="report in filteredReports"
          :key="report.id"
          shadow="hover"
          class="report-item"
        >
          <div class="report-header">
            <el-tag size="small" :type="getStatusType(report.status)" effect="light">
              {{ report.status }}
            </el-tag>
            <el-dropdown trigger="click">
              <el-button link>
                <el-icon><MoreFilled /></el-icon>
              </el-button>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item :icon="View">查看详情</el-dropdown-item>
                  <el-dropdown-item :icon="Download">下载 PDF</el-dropdown-item>
                  <el-dropdown-item :icon="Edit">编辑</el-dropdown-item>
                  <el-dropdown-item divided :icon="Delete" @click="handleDelete(report)">删除</el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </div>

          <div class="report-body">
            <h4 class="report-title">{{ report.name }}</h4>
            <div class="report-meta">
              <span class="meta-item">
                <el-icon><CollectionTag /></el-icon>
                {{ report.standard }}
              </span>
              <span class="meta-item">
                <el-icon><Clock /></el-icon>
                {{ report.updateTime }}
              </span>
            </div>
          </div>

          <div class="report-footer">
            <el-progress
              v-if="report.status === '生成中'"
              :percentage="report.progress"
              :status="report.progress === 100 ? 'success' : undefined"
              :stroke-width="6"
            />
            <div v-else class="report-actions">
              <el-button link type="primary" size="small">
                <el-icon><View /></el-icon>预览
              </el-button>
              <el-button link type="primary" size="small">
                <el-icon><Download /></el-icon>下载
              </el-button>
            </div>
          </div>
        </el-card>
      </div>
    </el-card>

    <!-- 新建报告弹窗 -->
    <el-dialog
      v-model="showCreateDialog"
      title="新建 AI 智能报告"
      width="600px"
      destroy-on-close
    >
      <el-steps :active="activeStep" simple finish-status="success">
        <el-step title="选择模板" />
        <el-step title="配置数据" />
        <el-step title="生成报告" />
      </el-steps>

      <div v-if="activeStep === 0" class="step-content">
        <el-row :gutter="16">
          <el-col :span="12" v-for="tpl in templates" :key="tpl.id">
            <div
              class="template-card"
              :class="{ active: selectedTemplate === tpl.id }"
              @click="selectedTemplate = tpl.id"
            >
              <el-icon :size="32" :color="selectedTemplate === tpl.id ? '#16A34A' : '#94A3B8'">
                <Document />
              </el-icon>
              <h4>{{ tpl.name }}</h4>
              <p>{{ tpl.desc }}</p>
            </div>
          </el-col>
        </el-row>
      </div>

      <div v-else-if="activeStep === 1" class="step-content">
        <el-form label-width="100px">
          <el-form-item label="报告名称">
            <el-input v-model="createForm.name" placeholder="例如：2026年Q2碳排放披露报告" />
          </el-form-item>
          <el-form-item label="核算周期">
            <el-date-picker
              v-model="createForm.period"
              type="daterange"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              style="width: 100%;"
            />
          </el-form-item>
          <el-form-item label="核算企业">
            <el-select v-model="createForm.enterprises" multiple placeholder="选择核算企业" style="width: 100%;">
              <el-option label="某某制造集团" value="1" />
              <el-option label="某某科技有限公司" value="2" />
              <el-option label="某某物流股份" value="3" />
            </el-select>
          </el-form-item>
          <el-form-item label="披露标准">
            <el-checkbox-group v-model="createForm.standards">
              <el-checkbox label="GRI">GRI Standards</el-checkbox>
              <el-checkbox label="TCFD">TCFD</el-checkbox>
              <el-checkbox label="CDP">CDP</el-checkbox>
              <el-checkbox label="ISSB">ISSB</el-checkbox>
            </el-checkbox-group>
          </el-form-item>
        </el-form>
      </div>

      <div v-else class="step-content generating">
        <el-result
          icon="success"
          title="报告生成中"
          sub-title="AI 正在分析碳核算数据并生成报告，请稍候..."
        >
          <template #icon>
            <el-icon :size="60" color="#22C55E" class="generating-icon"><Loading /></el-icon>
          </template>
        </el-result>
      </div>

      <template #footer>
        <el-button v-if="activeStep > 0" @click="activeStep--">上一步</el-button>
        <el-button v-if="activeStep < 2" type="primary" @click="activeStep++">下一步</el-button>
        <el-button v-else type="primary" @click="handleCreate">确认生成</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  Cpu, DocumentAdd, View, Download, Edit, Delete,
  MoreFilled, CollectionTag, Clock, Document, Loading
} from '@element-plus/icons-vue'
import type { ReportItem } from '@/types'

const filterStatus = ref('all')
const showCreateDialog = ref(false)
const activeStep = ref(0)
const selectedTemplate = ref(1)

const createForm = ref({
  name: '',
  period: [],
  enterprises: [],
  standards: ['GRI']
})

const templates = [
  { id: 1, name: '碳排放披露报告', desc: '符合 GRI 305 标准的企业碳排放披露报告' },
  { id: 2, name: 'ESG 综合报告', desc: '涵盖环境、社会和治理的综合可持续发展报告' },
  { id: 3, name: 'TCFD 气候报告', desc: '基于 TCFD 建议的气候相关财务信息披露' },
  { id: 4, name: 'CDP 问卷回复', desc: 'CDP 碳披露项目标准问卷自动回复' }
]

const reportList = ref<(ReportItem & { progress?: number })[]>([
  { id: 1, name: '2026年Q1碳排放披露报告', standard: 'GRI 305', status: '已完成', createTime: '2026-04-15', updateTime: '2026-04-20', progress: 100 },
  { id: 2, name: '2025年度ESG综合报告', standard: 'TCFD + GRI', status: '已完成', createTime: '2026-01-10', updateTime: '2026-02-28', progress: 100 },
  { id: 3, name: '2026年Q2碳排放披露报告', standard: 'GRI 305', status: '生成中', createTime: '2026-05-20', updateTime: '2026-05-20', progress: 65 },
  { id: 4, name: 'CDP 2026年度问卷回复', standard: 'CDP', status: '草稿', createTime: '2026-05-18', updateTime: '2026-05-18', progress: 0 }
])

const filteredReports = computed(() => {
  if (filterStatus.value === 'all') return reportList.value
  const map: Record<string, string> = {
    completed: '已完成',
    generating: '生成中',
    draft: '草稿'
  }
  return reportList.value.filter(r => r.status === map[filterStatus.value])
})

const getStatusType = (status: string) => {
  const map: Record<string, string> = {
    '已完成': 'success',
    '生成中': 'primary',
    '草稿': 'info'
  }
  return map[status] || 'info'
}

const handleCreate = () => {
  ElMessage.success('报告生成任务已提交')
  showCreateDialog.value = false
  activeStep.value = 0
}

const handleDelete = (report: ReportItem) => {
  ElMessageBox.confirm(`确认删除报告 "${report.name}" 吗？`, '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    reportList.value = reportList.value.filter(r => r.id !== report.id)
    ElMessage.success('删除成功')
  })
}
</script>

<style scoped lang="scss">
@use '@/styles/variables.scss' as *;

.page-container {
  padding: 24px;
}

.mb-5 {
  margin-bottom: 20px;
}

.ai-card {
  border-radius: $radius-lg;
  border: 1px solid $slate-200;
  background: linear-gradient(135deg, #F0FDF4 0%, #FFFFFF 100%);

  :deep(.el-card__body) {
    padding: 32px;
  }

  .ai-intro {
    display: flex;
    align-items: center;
    gap: 24px;

    .ai-icon {
      width: 72px;
      height: 72px;
      border-radius: 50%;
      background: #F0FDF4;
      display: flex;
      align-items: center;
      justify-content: center;
      flex-shrink: 0;
    }

    .ai-content {
      flex: 1;

      h3 {
        font-size: 20px;
        font-weight: 600;
        color: $slate-900;
        margin: 0 0 8px;
      }

      p {
        font-size: 14px;
        color: $slate-500;
        margin: 0 0 16px;
        line-height: 1.6;
      }
    }
  }
}

.list-card {
  border-radius: $radius-lg;
  border: 1px solid $slate-200;

  :deep(.el-card__header) {
    padding: 16px 20px;
  }

  :deep(.el-card__body) {
    padding: 20px;
  }
}

.report-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}

.report-item {
  border-radius: $radius-lg;
  border: 1px solid $slate-200;
  transition: all 0.2s ease;

  &:hover {
    transform: translateY(-2px);
    box-shadow: $shadow-lg;
  }

  :deep(.el-card__body) {
    padding: 20px;
  }

  .report-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 16px;
  }

  .report-title {
    font-size: 16px;
    font-weight: 600;
    color: $slate-800;
    margin: 0 0 12px;
    line-height: 1.4;
  }

  .report-meta {
    display: flex;
    flex-direction: column;
    gap: 8px;

    .meta-item {
      display: flex;
      align-items: center;
      gap: 6px;
      font-size: 13px;
      color: $slate-500;
    }
  }

  .report-footer {
    margin-top: 16px;
    padding-top: 16px;
    border-top: 1px solid $slate-100;
  }

  .report-actions {
    display: flex;
    gap: 16px;
  }
}

.step-content {
  padding: 24px 0;

  &.generating {
    text-align: center;

    .generating-icon {
      animation: spin 2s linear infinite;
    }
  }
}

.template-card {
  border: 2px solid $slate-200;
  border-radius: $radius-lg;
  padding: 24px;
  text-align: center;
  cursor: pointer;
  transition: all 0.2s ease;
  margin-bottom: 16px;

  &:hover, &.active {
    border-color: $green-500;
    background: #F0FDF4;
  }

  h4 {
    font-size: 15px;
    font-weight: 600;
    color: $slate-800;
    margin: 12px 0 8px;
  }

  p {
    font-size: 13px;
    color: $slate-500;
    margin: 0;
    line-height: 1.5;
  }
}

@keyframes spin {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}
</style>
