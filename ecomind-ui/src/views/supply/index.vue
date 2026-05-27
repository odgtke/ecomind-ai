<template>
  <div class="page-container">
    <!-- 供应链总览 -->
    <el-row :gutter="20" class="mb-5">
      <el-col :xs="24" :lg="8">
        <el-card shadow="never" class="overview-card">
          <template #header>
            <div class="card-header">
              <span>供应商碳评级分布</span>
            </div>
          </template>
          <v-chart class="chart-container" :option="ratingChartOption" autoresize />
        </el-card>
      </el-col>
      <el-col :xs="24" :lg="16">
        <el-card shadow="never" class="overview-card">
          <template #header>
            <div class="card-header">
              <span>供应商碳排放趋势</span>
            </div>
          </template>
          <v-chart class="chart-container" :option="trendChartOption" autoresize />
        </el-card>
      </el-col>
    </el-row>

    <!-- 供应商列表 -->
    <el-card shadow="never" class="table-card">
      <template #header>
        <div class="card-header">
          <div class="header-left">
            <span>供应商碳足迹管理</span>
            <el-tag type="info" size="small" class="ml-2">共 {{ supplierList.length }} 家</el-tag>
          </div>
          <el-button type="primary" :icon="Plus" @click="showAddDialog = true">
            添加供应商
          </el-button>
        </div>
      </template>

      <el-table :data="supplierList" stripe style="width: 100%">
        <el-table-column prop="name" label="供应商名称" min-width="160">
          <template #default="scope">
            <div class="supplier-name">
              <el-avatar :size="32" :icon="OfficeBuilding" class="supplier-avatar" />
              <span>{{ scope.row.name }}</span>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="industry" label="行业" width="120">
          <template #default="scope">
            <el-tag size="small" effect="plain">{{ scope.row.industry }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="rating" label="碳评级" width="100">
          <template #default="scope">
            <el-tag
              :type="getRatingType(scope.row.rating)"
              effect="dark"
              size="small"
              class="rating-tag"
            >
              {{ scope.row.rating }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="co2e" label="碳排放量(tCO₂e)" width="160">
          <template #default="scope">
            <span class="emission-value">{{ scope.row.co2e.toLocaleString() }}</span>
          </template>
        </el-table-column>
        <el-table-column label="数据填报进度" min-width="180">
          <template #default="scope">
            <div class="progress-wrapper">
              <el-progress
                :percentage="scope.row.progress"
                :status="scope.row.progress >= 100 ? 'success' : undefined"
                :stroke-width="8"
              />
              <span class="progress-text">{{ scope.row.progress }}%</span>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="contact" label="联系人" width="130" />
        <el-table-column label="操作" width="160" fixed="right">
          <template #default>
            <el-button link type="primary" size="small">详情</el-button>
            <el-button link type="primary" size="small">催报</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 添加供应商弹窗 -->
    <el-dialog v-model="showAddDialog" title="添加供应商" width="500px" destroy-on-close>
      <el-form ref="addFormRef" :model="addForm" :rules="addRules" label-width="100px">
        <el-form-item label="供应商名称" prop="name">
          <el-input v-model="addForm.name" placeholder="请输入供应商名称" />
        </el-form-item>
        <el-form-item label="所属行业" prop="industry">
          <el-select v-model="addForm.industry" placeholder="选择行业" style="width: 100%;">
            <el-option label="钢铁" value="钢铁" />
            <el-option label="化工" value="化工" />
            <el-option label="电子" value="电子" />
            <el-option label="纺织" value="纺织" />
            <el-option label="建材" value="建材" />
            <el-option label="物流" value="物流" />
          </el-select>
        </el-form-item>
        <el-form-item label="联系人" prop="contact">
          <el-input v-model="addForm.contact" placeholder="请输入联系人姓名" />
        </el-form-item>
        <el-form-item label="联系电话" prop="phone">
          <el-input v-model="addForm.phone" placeholder="请输入联系电话" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showAddDialog = false">取消</el-button>
        <el-button type="primary" @click="handleAdd">确认</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import { use } from 'echarts/core'
import { CanvasRenderer } from 'echarts/renderers'
import { PieChart, BarChart } from 'echarts/charts'
import {
  GridComponent, TooltipComponent, LegendComponent,
  TitleComponent, DatasetComponent
} from 'echarts/components'
import VChart from 'vue-echarts'
import {
  Plus, OfficeBuilding
} from '@element-plus/icons-vue'
import type { FormInstance, FormRules } from 'element-plus'
import type { SupplierItem } from '@/types'

use([
  CanvasRenderer, PieChart, BarChart,
  GridComponent, TooltipComponent, LegendComponent,
  TitleComponent, DatasetComponent
])

const showAddDialog = ref(false)
const addFormRef = ref<FormInstance>()
const addForm = reactive({
  name: '',
  industry: '',
  contact: '',
  phone: ''
})

const addRules: FormRules = {
  name: [{ required: true, message: '请输入供应商名称', trigger: 'blur' }],
  industry: [{ required: true, message: '请选择所属行业', trigger: 'change' }],
  contact: [{ required: true, message: '请输入联系人', trigger: 'blur' }],
  phone: [{ required: true, message: '请输入联系电话', trigger: 'blur' }]
}

const supplierList = ref<SupplierItem[]>([
  { id: 1, name: '供应商A', industry: '钢铁', rating: 'B', co2e: 5200, progress: 85, contact: '张三' },
  { id: 2, name: '供应商B', industry: '化工', rating: 'C', co2e: 3800, progress: 45, contact: '李四' },
  { id: 3, name: '供应商C', industry: '电子', rating: 'A', co2e: 1200, progress: 100, contact: '王五' },
  { id: 4, name: '供应商D', industry: '纺织', rating: 'B', co2e: 2100, progress: 72, contact: '赵六' },
  { id: 5, name: '供应商E', industry: '建材', rating: 'C', co2e: 4500, progress: 30, contact: '孙七' },
  { id: 6, name: '供应商F', industry: '物流', rating: 'A', co2e: 800, progress: 100, contact: '周八' }
])

const getRatingType = (rating: string) => {
  const map: Record<string, string> = { 'A': 'success', 'B': 'primary', 'C': 'warning', 'D': 'danger' }
  return map[rating] || 'info'
}

const handleAdd = async () => {
  if (!addFormRef.value) return
  await addFormRef.value.validate()
  supplierList.value.push({
    id: Date.now(),
    name: addForm.name,
    industry: addForm.industry,
    rating: 'B',
    co2e: 0,
    progress: 0,
    contact: addForm.contact
  })
  showAddDialog.value = false
  ElMessage.success('添加成功')
}

const ratingChartOption = ref({
  tooltip: { trigger: 'item', formatter: '{b}: {c}家 ({d}%)' },
  legend: { bottom: 0, left: 'center' },
  series: [
    {
      type: 'pie',
      radius: ['40%', '65%'],
      center: ['50%', '45%'],
      itemStyle: { borderRadius: 6, borderColor: '#fff', borderWidth: 2 },
      label: { show: true, formatter: '{b}\n{c}家' },
      data: [
        { value: 2, name: 'A级', itemStyle: { color: '#22C55E' } },
        { value: 2, name: 'B级', itemStyle: { color: '#3B82F6' } },
        { value: 2, name: 'C级', itemStyle: { color: '#F59E0B' } },
        { value: 0, name: 'D级', itemStyle: { color: '#EF4444' } }
      ]
    }
  ]
})

const trendChartOption = ref({
  tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
  grid: { left: '3%', right: '4%', bottom: '3%', top: '8%', containLabel: true },
  xAxis: {
    type: 'category',
    data: ['供应商A', '供应商B', '供应商C', '供应商D', '供应商E', '供应商F'],
    axisLine: { lineStyle: { color: '#E2E8F0' } },
    axisLabel: { color: '#64748B' }
  },
  yAxis: {
    type: 'value',
    axisLine: { show: false },
    splitLine: { lineStyle: { color: '#F1F5F9' } },
    axisLabel: { color: '#64748B' }
  },
  series: [
    {
      type: 'bar',
      data: [
        { value: 5200, itemStyle: { color: '#F59E0B', borderRadius: [4, 4, 0, 0] } },
        { value: 3800, itemStyle: { color: '#F59E0B', borderRadius: [4, 4, 0, 0] } },
        { value: 1200, itemStyle: { color: '#22C55E', borderRadius: [4, 4, 0, 0] } },
        { value: 2100, itemStyle: { color: '#3B82F6', borderRadius: [4, 4, 0, 0] } },
        { value: 4500, itemStyle: { color: '#F59E0B', borderRadius: [4, 4, 0, 0] } },
        { value: 800, itemStyle: { color: '#22C55E', borderRadius: [4, 4, 0, 0] } }
      ],
      barWidth: 32
    }
  ]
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

.overview-card {
  border-radius: $radius-lg;
  border: 1px solid $slate-200;

  :deep(.el-card__header) {
    padding: 16px 20px;
    border-bottom: 1px solid $slate-100;
  }

  :deep(.el-card__body) {
    padding: 16px 20px 20px;
  }
}

.table-card {
  border-radius: $radius-lg;
  border: 1px solid $slate-200;

  :deep(.el-card__header) {
    padding: 16px 20px;
  }

  :deep(.el-card__body) {
    padding: 0;
  }
}

.header-left {
  display: flex;
  align-items: center;
}

.ml-2 {
  margin-left: 8px;
}

.supplier-name {
  display: flex;
  align-items: center;
  gap: 10px;

  .supplier-avatar {
    background: $green-100;
    color: $green-700;
  }
}

.rating-tag {
  font-weight: 700;
  width: 32px;
  text-align: center;
}

.emission-value {
  font-weight: 600;
  color: $slate-800;
}

.progress-wrapper {
  display: flex;
  align-items: center;
  gap: 10px;

  .el-progress {
    flex: 1;
  }

  .progress-text {
    font-size: 13px;
    color: $slate-500;
    min-width: 36px;
  }
}

.chart-container {
  width: 100%;
  height: 280px;
}
</style>
