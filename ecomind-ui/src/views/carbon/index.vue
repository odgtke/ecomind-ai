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
            <div class="stat-value">{{ total }}</div>
            <div class="stat-label">企业总数</div>
          </div>
        </div>
      </el-col>
      <el-col :xs="24" :sm="12" :lg="6">
        <div class="stat-card">
          <div class="stat-icon" style="background: #EFF6FF; color: #3B82F6;">
            <el-icon :size="24"><DocumentChecked /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ normalCount }}</div>
            <div class="stat-label">正常运营</div>
          </div>
        </div>
      </el-col>
      <el-col :xs="24" :sm="12" :lg="6">
        <div class="stat-card">
          <div class="stat-icon" style="background: #FEF2F2; color: #DC2626;">
            <el-icon :size="24"><Warning /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ disabledCount }}</div>
            <div class="stat-label">停用企业</div>
          </div>
        </div>
      </el-col>
      <el-col :xs="24" :sm="12" :lg="6">
        <div class="stat-card">
          <div class="stat-icon" style="background: #FFFBEB; color: #D97706;">
            <el-icon :size="24"><Timer /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ industryCount }}</div>
            <div class="stat-label">行业类型</div>
          </div>
        </div>
      </el-col>
    </el-row>

    <!-- 数据表格 -->
    <el-card shadow="never" class="table-card">
      <template #header>
        <div class="card-header">
          <div class="header-left">
            <span>企业管理</span>
            <el-input
              v-model="searchQuery"
              placeholder="搜索企业名称"
              size="small"
              style="width: 220px; margin-left: 16px;"
              clearable
              @clear="handleSearch"
              @keyup.enter="handleSearch"
            >
              <template #prefix>
                <el-icon><Search /></el-icon>
              </template>
              <template #append>
                <el-button :icon="Search" @click="handleSearch" />
              </template>
            </el-input>
          </div>
          <el-button type="primary" :icon="Plus" @click="openDialog()">
            新增企业
          </el-button>
        </div>
      </template>

      <el-table
        :data="tableData"
        stripe
        style="width: 100%"
        v-loading="loading"
      >
        <el-table-column prop="enterpriseName" label="企业名称" min-width="180" show-overflow-tooltip />
        <el-table-column prop="enterpriseCode" label="统一社会信用代码" min-width="200" show-overflow-tooltip />
        <el-table-column prop="industryType" label="行业类型" width="120" />
        <el-table-column prop="contactName" label="联系人" width="100" />
        <el-table-column prop="contactPhone" label="联系电话" width="130" />
        <el-table-column prop="status" label="状态" width="80" align="center">
          <template #default="scope">
            <el-tag
              :type="scope.row.status === '0' ? 'success' : 'danger'"
              size="small"
            >
              {{ scope.row.status === '0' ? '正常' : '停用' }}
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
          @size-change="handleSizeChange"
          @current-change="handlePageChange"
        />
      </div>
    </el-card>

    <!-- 新增/编辑弹窗 -->
    <el-dialog
      v-model="dialogVisible"
      :title="isEdit ? '编辑企业' : '新增企业'"
      width="600px"
      destroy-on-close
    >
      <el-form
        ref="formRef"
        :model="form"
        :rules="formRules"
        label-width="120px"
      >
        <el-form-item label="企业名称" prop="enterpriseName">
          <el-input v-model="form.enterpriseName" placeholder="请输入企业名称" />
        </el-form-item>
        <el-form-item label="信用代码" prop="enterpriseCode">
          <el-input v-model="form.enterpriseCode" placeholder="请输入统一社会信用代码" />
        </el-form-item>
        <el-form-item label="行业类型" prop="industryType">
          <el-select v-model="form.industryType" placeholder="请选择行业类型" style="width: 100%;">
            <el-option label="制造业" value="制造业" />
            <el-option label="能源业" value="能源业" />
            <el-option label="化工业" value="化工业" />
            <el-option label="建筑业" value="建筑业" />
            <el-option label="交通运输业" value="交通运输业" />
            <el-option label="其他" value="其他" />
          </el-select>
        </el-form-item>
        <el-form-item label="地址" prop="address">
          <el-input v-model="form.address" placeholder="请输入地址" />
        </el-form-item>
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="联系人" prop="contactName">
              <el-input v-model="form.contactName" placeholder="请输入联系人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="联系电话" prop="contactPhone">
              <el-input v-model="form.contactPhone" placeholder="请输入联系电话" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="法人代表" prop="legalPerson">
              <el-input v-model="form.legalPerson" placeholder="请输入法人代表" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="注册资本(万)" prop="registeredCapital">
              <el-input-number v-model="form.registeredCapital" :min="0" :precision="2" style="width: 100%;" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="员工人数" prop="employeeCount">
          <el-input-number v-model="form.employeeCount" :min="0" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio value="0">正常</el-radio>
            <el-radio value="1">停用</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmit">确认</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  Plus, Search, OfficeBuilding, DocumentChecked,
  Timer, Warning
} from '@element-plus/icons-vue'
import type { FormInstance, FormRules } from 'element-plus'
import {
  listEnterprise,
  addEnterprise,
  updateEnterprise,
  delEnterprise
} from '@/api/carbon/enterprise'

const loading = ref(false)
const submitLoading = ref(false)
const searchQuery = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)

// 企业列表数据
const tableData = ref<any[]>([])

// 统计卡片数据
const normalCount = computed(() => tableData.value.filter(i => i.status === '0').length)
const disabledCount = computed(() => tableData.value.filter(i => i.status === '1').length)
const industryCount = computed(() => [...new Set(tableData.value.map(i => i.industryType).filter(Boolean))].length)

// 加载企业列表
const loadData = async () => {
  loading.value = true
  try {
    const res = await listEnterprise({
      pageNum: currentPage.value,
      pageSize: pageSize.value,
      enterpriseName: searchQuery.value || undefined
    })
    const data = res.data
    tableData.value = data.records || data.rows || []
    total.value = data.total || 0
  } catch (error) {
    console.error('加载数据失败:', error)
    ElMessage.error('加载数据失败')
  } finally {
    loading.value = false
  }
}

// 搜索
const handleSearch = () => {
  currentPage.value = 1
  loadData()
}

// 分页大小变化
const handleSizeChange = (val: number) => {
  pageSize.value = val
  currentPage.value = 1
  loadData()
}

// 页码变化
const handlePageChange = (val: number) => {
  currentPage.value = val
  loadData()
}

const dialogVisible = ref(false)
const isEdit = ref(false)
const formRef = ref<FormInstance>()
const form = reactive<any>({
  enterpriseId: undefined,
  enterpriseName: '',
  enterpriseCode: '',
  industryType: '',
  regionCode: '',
  address: '',
  contactName: '',
  contactPhone: '',
  legalPerson: '',
  registeredCapital: undefined,
  employeeCount: undefined,
  status: '0'
})

const formRules: FormRules = {
  enterpriseName: [{ required: true, message: '请输入企业名称', trigger: 'blur' }],
  enterpriseCode: [{ required: true, message: '请输入统一社会信用代码', trigger: 'blur' }],
  status: [{ required: true, message: '请选择状态', trigger: 'change' }]
}

const openDialog = (row?: any) => {
  isEdit.value = !!row
  if (row) {
    Object.assign(form, {
      enterpriseId: row.enterpriseId,
      enterpriseName: row.enterpriseName,
      enterpriseCode: row.enterpriseCode,
      industryType: row.industryType || '',
      regionCode: row.regionCode || '',
      address: row.address || '',
      contactName: row.contactName || '',
      contactPhone: row.contactPhone || '',
      legalPerson: row.legalPerson || '',
      registeredCapital: row.registeredCapital,
      employeeCount: row.employeeCount,
      status: row.status
    })
  } else {
    Object.assign(form, {
      enterpriseId: undefined,
      enterpriseName: '',
      enterpriseCode: '',
      industryType: '',
      regionCode: '',
      address: '',
      contactName: '',
      contactPhone: '',
      legalPerson: '',
      registeredCapital: undefined,
      employeeCount: undefined,
      status: '0'
    })
  }
  dialogVisible.value = true
}

const handleSubmit = async () => {
  if (!formRef.value) return
  await formRef.value.validate()
  submitLoading.value = true
  try {
    if (isEdit.value) {
      await updateEnterprise(form)
      ElMessage.success('更新成功')
    } else {
      await addEnterprise(form)
      ElMessage.success('新增成功')
    }
    dialogVisible.value = false
    loadData()
  } catch (error) {
    console.error('提交失败:', error)
  } finally {
    submitLoading.value = false
  }
}

const handleDelete = (row: any) => {
  ElMessageBox.confirm(`确认删除企业"${row.enterpriseName}"吗？`, '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await delEnterprise(row.enterpriseId)
      ElMessage.success('删除成功')
      loadData()
    } catch (error) {
      console.error('删除失败:', error)
    }
  }).catch(() => {})
}

onMounted(() => {
  loadData()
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

.pagination-wrapper {
  display: flex;
  justify-content: flex-end;
  padding: 16px 20px;
  border-top: 1px solid $slate-100;
}
</style>
