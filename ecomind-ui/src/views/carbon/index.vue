<template>
  <div class="page-container">
    <!-- 统计卡片 -->
    <el-row :gutter="20" class="mb-5">
      <el-col :xs="24" :sm="12" :lg="6">
        <div class="stat-card">
          <div class="stat-icon" style="background: #F0FDF4; color: #16A34A;">
            <el-icon :size="24"><OfficeBuilding /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">24</div>
            <div class="stat-label">核算企业数</div>
          </div>
        </div>
      </el-col>
      <el-col :xs="24" :sm="12" :lg="6">
        <div class="stat-card">
          <div class="stat-icon" style="background: #EFF6FF; color: #3B82F6;">
            <el-icon :size="24"><DocumentChecked /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">156</div>
            <div class="stat-label">已核算记录</div>
          </div>
        </div>
      </el-col>
      <el-col :xs="24" :sm="12" :lg="6">
        <div class="stat-card">
          <div class="stat-icon" style="background: #FFFBEB; color: #D97706;">
            <el-icon :size="24"><Timer /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">12</div>
            <div class="stat-label">待审核</div>
          </div>
        </div>
      </el-col>
      <el-col :xs="24" :sm="12" :lg="6">
        <div class="stat-card">
          <div class="stat-icon" style="background: #FEF2F2; color: #DC2626;">
            <el-icon :size="24"><Warning /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">3</div>
            <div class="stat-label">异常告警</div>
          </div>
        </div>
      </el-col>
    </el-row>

    <!-- 数据表格 -->
    <el-card shadow="never" class="table-card">
      <template #header>
        <div class="card-header">
          <div class="header-left">
            <span>碳核算记录</span>
            <el-input
              v-model="searchQuery"
              placeholder="搜索企业名称"
              size="small"
              style="width: 220px; margin-left: 16px;"
              clearable
            >
              <template #prefix>
                <el-icon><Search /></el-icon>
              </template>
            </el-input>
          </div>
          <el-button type="primary" :icon="Plus" @click="openDialog()">
            录入能耗数据
          </el-button>
        </div>
      </template>

      <el-table
        :data="filteredData"
        stripe
        style="width: 100%"
        v-loading="loading"
      >
        <el-table-column prop="enterprise" label="企业" min-width="160" />
        <el-table-column prop="scope" label="核算范围" width="120">
          <template #default="scope">
            <el-tag size="small" effect="plain">{{ scope.row.scope }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="period" label="核算周期" width="130" />
        <el-table-column prop="emission" label="排放量(tCO₂e)" width="150">
          <template #default="scope">
            <span class="emission-value">{{ scope.row.emission.toLocaleString() }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="scope">
            <el-tag
              :type="scope.row.status === '已核算' ? 'success' : scope.row.status === '待审核' ? 'warning' : 'info'"
              size="small"
            >
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="160" />
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="scope">
            <el-button link type="primary" size="small" @click="openDialog(scope.row)">编辑</el-button>
            <el-button link type="danger" size="small" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination-wrapper">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :total="total"
          :page-sizes="[10, 20, 50]"
          layout="total, sizes, prev, pager, next"
          background
        />
      </div>
    </el-card>

    <!-- 录入/编辑弹窗 -->
    <el-dialog
      v-model="dialogVisible"
      :title="isEdit ? '编辑核算记录' : '录入能耗数据'"
      width="560px"
      destroy-on-close
    >
      <el-form
        ref="formRef"
        :model="form"
        :rules="formRules"
        label-width="100px"
      >
        <el-form-item label="企业名称" prop="enterprise">
          <el-input v-model="form.enterprise" placeholder="请输入企业名称" />
        </el-form-item>
        <el-form-item label="核算范围" prop="scope">
          <el-select v-model="form.scope" placeholder="请选择核算范围" style="width: 100%;">
            <el-option label="Scope 1（直接排放）" value="Scope 1" />
            <el-option label="Scope 2（间接排放）" value="Scope 2" />
            <el-option label="Scope 1/2" value="Scope 1/2" />
            <el-option label="Scope 3（价值链）" value="Scope 3" />
          </el-select>
        </el-form-item>
        <el-form-item label="核算周期" prop="period">
          <el-date-picker
            v-model="form.period"
            type="month"
            placeholder="选择月份"
            style="width: 100%;"
            value-format="YYYY年M月"
          />
        </el-form-item>
        <el-form-item label="排放量" prop="emission">
          <el-input-number
            v-model="form.emission"
            :precision="2"
            :min="0"
            style="width: 100%;"
            placeholder="单位：tCO₂e"
          />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio label="已核算">已核算</el-radio>
            <el-radio label="核算中">核算中</el-radio>
            <el-radio label="待审核">待审核</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确认</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, reactive } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  Plus, Search, OfficeBuilding, DocumentChecked,
  Timer, Warning
} from '@element-plus/icons-vue'
import type { FormInstance, FormRules } from 'element-plus'
import type { CarbonRecord } from '@/types'

const loading = ref(false)
const searchQuery = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(8)

const tableData = ref<CarbonRecord[]>([
  { id: 1, enterprise: '某某制造集团', scope: 'Scope 1/2', period: '2026年5月', emission: 3250.50, status: '已核算', createTime: '2026-05-20 10:30' },
  { id: 2, enterprise: '某某科技有限公司', scope: 'Scope 2', period: '2026年5月', emission: 1280.30, status: '核算中', createTime: '2026-05-19 14:20' },
  { id: 3, enterprise: '某某物流股份', scope: 'Scope 1', period: '2026年5月', emission: 2890.00, status: '已核算', createTime: '2026-05-18 09:15' },
  { id: 4, enterprise: '某某化工实业', scope: 'Scope 1/2', period: '2026年4月', emission: 5620.80, status: '待审核', createTime: '2026-05-15 16:45' },
  { id: 5, enterprise: '某某电子集团', scope: 'Scope 2', period: '2026年4月', emission: 980.50, status: '已核算', createTime: '2026-05-12 11:00' },
  { id: 6, enterprise: '某某建材公司', scope: 'Scope 1', period: '2026年4月', emission: 4150.20, status: '已核算', createTime: '2026-05-10 08:30' },
  { id: 7, enterprise: '某某纺织集团', scope: 'Scope 3', period: '2026年3月', emission: 1850.60, status: '核算中', createTime: '2026-05-08 15:20' },
  { id: 8, enterprise: '某某能源公司', scope: 'Scope 1/2', period: '2026年3月', emission: 7890.40, status: '待审核', createTime: '2026-05-05 10:00' }
])

const filteredData = computed(() => {
  let result = tableData.value
  if (searchQuery.value) {
    const q = searchQuery.value.toLowerCase()
    result = result.filter(item => item.enterprise.toLowerCase().includes(q))
  }
  return result.slice((currentPage.value - 1) * pageSize.value, currentPage.value * pageSize.value)
})

const dialogVisible = ref(false)
const isEdit = ref(false)
const formRef = ref<FormInstance>()
const form = reactive<Partial<CarbonRecord>>({
  enterprise: '',
  scope: '',
  period: '',
  emission: 0,
  status: '核算中'
})

const formRules: FormRules = {
  enterprise: [{ required: true, message: '请输入企业名称', trigger: 'blur' }],
  scope: [{ required: true, message: '请选择核算范围', trigger: 'change' }],
  period: [{ required: true, message: '请选择核算周期', trigger: 'change' }],
  emission: [{ required: true, message: '请输入排放量', trigger: 'blur' }],
  status: [{ required: true, message: '请选择状态', trigger: 'change' }]
}

const openDialog = (row?: CarbonRecord) => {
  isEdit.value = !!row
  if (row) {
    Object.assign(form, row)
  } else {
    Object.assign(form, {
      enterprise: '', scope: '', period: '', emission: 0, status: '核算中'
    })
  }
  dialogVisible.value = true
}

const handleSubmit = async () => {
  if (!formRef.value) return
  await formRef.value.validate()
  ElMessage.success(isEdit.value ? '更新成功' : '录入成功')
  dialogVisible.value = false
}

const handleDelete = (row: CarbonRecord) => {
  ElMessageBox.confirm(`确认删除 ${row.enterprise} 的核算记录吗？`, '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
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

.stat-card {
  background: #fff;
  border-radius: $radius-lg;
  border: 1px solid $slate-200;
  padding: 20px;
  display: flex;
  align-items: center;
  gap: 16px;
  transition: all 0.2s ease;
  margin-bottom: 20px;

  &:hover {
    box-shadow: $shadow-md;
  }

  .stat-icon {
    width: 48px;
    height: 48px;
    border-radius: $radius-lg;
    display: flex;
    align-items: center;
    justify-content: center;
  }

  .stat-info {
    .stat-value {
      font-size: 22px;
      font-weight: 700;
      color: $slate-900;
      line-height: 1.2;
    }

    .stat-label {
      font-size: 13px;
      color: $slate-500;
      margin-top: 4px;
    }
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

  .el-table {
    --el-table-header-bg-color: #{$slate-50};
  }
}

.header-left {
  display: flex;
  align-items: center;
}

.emission-value {
  font-weight: 600;
  color: $slate-800;
}

.pagination-wrapper {
  display: flex;
  justify-content: flex-end;
  padding: 16px 20px;
  border-top: 1px solid $slate-100;
}
</style>
