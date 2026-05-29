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
          <el-button type="primary" :icon="DocumentAdd" size="large" @click="handleCreateReport">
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
          <div class="header-actions">
            <el-radio-group v-model="filterStatus" size="small">
              <el-radio-button value="all">全部</el-radio-button>
              <el-radio-button value="2">已完成</el-radio-button>
              <el-radio-button value="1">生成中</el-radio-button>
              <el-radio-button value="0">待生成</el-radio-button>
            </el-radio-group>
            <el-button :icon="Refresh" circle @click="loadReportList" />
          </div>
        </div>
      </template>

      <el-table
        v-loading="loading"
        :data="reportList"
        style="width: 100%"
        @selection-change="handleSelectionChange"
      >
        <el-table-column type="selection" width="55" />
        <el-table-column label="任务名称" prop="taskName" min-width="180" show-overflow-tooltip />
        <el-table-column label="报告类型" prop="taskType" width="120">
          <template #default="{ row }">
            {{ getTaskTypeText(row.taskType) }}
          </template>
        </el-table-column>
        <el-table-column label="报告年度" prop="reportYear" width="100" align="center" />
        <el-table-column label="任务状态" prop="taskStatus" width="100" align="center">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.taskStatus)" size="small">
              {{ getStatusText(row.taskStatus) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="进度" prop="progress" width="150" align="center">
          <template #default="{ row }">
            <el-progress
              :percentage="row.progress || 0"
              :status="row.taskStatus === '2' ? 'success' : undefined"
              :stroke-width="8"
            />
          </template>
        </el-table-column>
        <el-table-column label="AI 模型" prop="aiModel" width="120" show-overflow-tooltip />
        <el-table-column label="创建时间" prop="createTime" width="160" align="center" />
        <el-table-column label="操作" width="200" align="center" fixed="right">
          <template #default="{ row }">
            <el-button link type="primary" size="small" @click="handleViewDetail(row.taskId)">
              查看详情
            </el-button>
            <el-button link type="primary" size="small" @click="handleViewContent(row.taskId)" :disabled="row.taskStatus !== '2'">
              查看内容
            </el-button>
            <el-button link type="danger" size="small" @click="handleDelete(row.taskId)">
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination-container">
        <el-pagination
          v-model:current-page="queryParams.pageNum"
          v-model:page-size="queryParams.pageSize"
          :total="total"
          :page-sizes="[10, 20, 50, 100]"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="loadReportList"
          @current-change="loadReportList"
        />
      </div>
    </el-card>

    <!-- 新建报告弹窗 -->
    <el-dialog
      v-model="showCreateDialog"
      title="新建 AI 智能报告"
      width="700px"
      destroy-on-close
      :close-on-click-modal="false"
    >
      <el-form
        ref="formRef"
        :model="createForm"
        :rules="formRules"
        label-width="100px"
      >
        <el-form-item label="报告名称" prop="taskName">
          <el-input v-model="createForm.taskName" placeholder="例如：2026年Q2碳排放披露报告" />
        </el-form-item>
        <el-form-item label="报告类型" prop="taskType">
          <el-select v-model="createForm.taskType" placeholder="请选择报告类型" style="width: 100%">
            <el-option label="碳排放报告" value="1" />
            <el-option label="ESG 报告" value="2" />
            <el-option label="减排计划" value="3" />
            <el-option label="供应链分析" value="4" />
            <el-option label="其他" value="5" />
          </el-select>
        </el-form-item>
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="报告年度" prop="reportYear">
              <el-date-picker
                v-model="yearValue"
                type="year"
                placeholder="选择年度"
                style="width: 100%"
                value-format="YYYY"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报告格式" prop="reportFormat">
              <el-select v-model="createForm.reportFormat" placeholder="选择格式" style="width: 100%">
                <el-option label="PDF" value="PDF" />
                <el-option label="Word" value="Word" />
                <el-option label="HTML" value="HTML" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="企业名称" prop="orgId">
          <el-select v-model="createForm.orgId" placeholder="选择企业" style="width: 100%">
            <el-option
              v-for="org in orgList"
              :key="org.enterpriseId"
              :label="org.enterpriseName"
              :value="org.enterpriseId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="数据范围" prop="dataScope">
          <el-input v-model="createForm.dataScope" type="textarea" placeholder="例如：范围一、范围二、范围三" />
        </el-form-item>
        <el-form-item label="报告模板" prop="templateId">
          <el-select v-model="createForm.templateId" placeholder="选择模板" style="width: 100%">
            <el-option
              v-for="tpl in templateList"
              :key="tpl.templateId"
              :label="tpl.templateName"
              :value="tpl.templateId"
            >
              <span>{{ tpl.templateName }}</span>
              <span style="color: #8492a6; font-size: 13px; margin-left: 8px">
                {{ tpl.standardType }}
              </span>
            </el-option>
          </el-select>
        </el-form-item>
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="语言" prop="language">
              <el-select v-model="createForm.language" placeholder="选择语言" style="width: 100%">
                <el-option label="简体中文" value="zh-CN" />
                <el-option label="English" value="en-US" />
                <el-option label="日本語" value="ja-JP" />
                <el-option label="Français" value="fr-FR" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="AI 模型" prop="aiModel">
              <el-select v-model="createForm.aiModel" placeholder="选择模型" style="width: 100%">
                <el-option label="GPT-4" value="gpt-4" />
                <el-option label="GPT-3.5" value="gpt-3.5-turbo" />
                <el-option label="Claude 3" value="claude-3" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer>
        <el-button @click="showCreateDialog = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmitCreate">
          确认生成
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Cpu, DocumentAdd, Refresh } from '@element-plus/icons-vue'
import {
  listReportTask,
  createReportTask,
  delReportTask,
  listReportTemplate
} from '@/api/report/task'
import { listEnterprise } from '@/api/carbon/enterprise'

const router = useRouter()
const loading = ref(false)
const submitLoading = ref(false)
const showCreateDialog = ref(false)
const formRef = ref(null)
const filterStatus = ref('all')
const reportList = ref([])
const total = ref(0)
const templateList = ref([])
const orgList = ref([])
const yearValue = ref(new Date().getFullYear().toString())

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  taskStatus: undefined
})

const createForm = ref({
  taskName: '',
  taskType: '1',
  reportYear: new Date().getFullYear(),
  orgId: undefined,
  dataScope: '',
  templateId: undefined,
  reportFormat: 'PDF',
  language: 'zh-CN',
  aiModel: 'gpt-4'
})

const formRules = {
  taskName: [{ required: true, message: '请输入报告名称', trigger: 'blur' }],
  taskType: [{ required: true, message: '请选择报告类型', trigger: 'change' }],
  reportYear: [{ required: true, message: '请选择报告年度', trigger: 'change' }],
  orgId: [{ required: true, message: '请选择企业', trigger: 'change' }],
  templateId: [{ required: true, message: '请选择报告模板', trigger: 'change' }],
  reportFormat: [{ required: true, message: '请选择报告格式', trigger: 'change' }]
}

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

// 加载报告列表
const loadReportList = async () => {
  loading.value = true
  try {
    const params = { ...queryParams }
    if (filterStatus.value !== 'all') {
      params.taskStatus = filterStatus.value
    }
    const res = await listReportTask(params)
    reportList.value = res.data.records || res.data || []
    total.value = res.data.total || 0
  } catch (error) {
    console.error('加载报告列表失败:', error)
  } finally {
    loading.value = false
  }
}

// 加载模板列表
const loadTemplateList = async () => {
  try {
    const res = await listReportTemplate({ pageNum: 1, pageSize: 100 })
    templateList.value = res.data.records || res.data || []
  } catch (error) {
    console.error('加载模板列表失败:', error)
  }
}

// 加载企业列表
const loadOrgList = async () => {
  try {
    const res = await listEnterprise({ pageNum: 1, pageSize: 100 })
    orgList.value = res.data.rows || res.data || []
  } catch (error) {
    console.error('加载企业列表失败:', error)
  }
}

// 创建报告
const handleCreateReport = () => {
  showCreateDialog.value = true
  loadTemplateList()
  loadOrgList()
}

// 提交创建
const handleSubmitCreate = async () => {
  if (!formRef.value) return

  await formRef.value.validate(async (valid) => {
    if (!valid) return

    submitLoading.value = true
    try {
      const data = {
        ...createForm.value,
        reportYear: parseInt(yearValue.value)
      }
      await createReportTask(data)
      ElMessage.success('报告生成任务已提交')
      showCreateDialog.value = false
      loadReportList()
    } catch (error) {
      console.error('创建报告失败:', error)
    } finally {
      submitLoading.value = false
    }
  })
}

// 查看详情
const handleViewDetail = (taskId) => {
  router.push({ path: '/report/detail', query: { taskId } })
}

// 查看内容
const handleViewContent = (taskId) => {
  router.push({ path: '/report/content', query: { taskId } })
}

// 删除报告
const handleDelete = (taskId) => {
  ElMessageBox.confirm('确认删除该报告任务吗？', '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await delReportTask(taskId)
      ElMessage.success('删除成功')
      loadReportList()
    } catch (error) {
      console.error('删除失败:', error)
    }
  })
}

// 多选
const handleSelectionChange = (selection) => {
  // 处理多选逻辑
}

onMounted(() => {
  loadReportList()
})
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

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;

  .header-actions {
    display: flex;
    align-items: center;
    gap: 16px;
  }
}

.pagination-container {
  display: flex;
  justify-content: flex-end;
  margin-top: 20px;
}
</style>
