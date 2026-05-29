<template>
  <div class="app-container">
    <!-- 搜索区域 -->
    <el-form :model="queryParams" :inline="true" class="mb-4">
      <el-form-item label="模板名称">
        <el-input v-model="queryParams.templateName" placeholder="请输入模板名称" clearable style="width: 200px" />
      </el-form-item>
      <el-form-item label="标准类型">
        <el-select v-model="queryParams.standardType" placeholder="请选择标准类型" clearable style="width: 160px">
          <el-option label="GRI" value="GRI" />
          <el-option label="TCFD" value="TCFD" />
          <el-option label="ISSB" value="ISSB" />
          <el-option label="CSRD" value="CSRD" />
          <el-option label="SEC" value="SEC" />
          <el-option label="CBAM" value="CBAM" />
          <el-option label="ESG_CN" value="ESG_CN" />
        </el-select>
      </el-form-item>
      <el-form-item label="语言">
        <el-select v-model="queryParams.language" placeholder="请选择语言" clearable style="width: 140px">
          <el-option label="简体中文" value="zh-CN" />
          <el-option label="English" value="en-US" />
          <el-option label="日本語" value="ja-JP" />
          <el-option label="Français" value="fr-FR" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态">
        <el-select v-model="queryParams.status" placeholder="状态" clearable style="width: 120px">
          <el-option label="正常" value="0" />
          <el-option label="停用" value="1" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" :icon="Search" @click="loadTemplateList">搜索</el-button>
        <el-button :icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 操作按钮 -->
    <el-row class="mb-4">
      <el-button type="primary" plain :icon="Plus" @click="handleAdd">新增模板</el-button>
      <el-button type="danger" plain :icon="Delete" :disabled="!selectedIds.length" @click="handleDelete">删除选中</el-button>
    </el-row>

    <!-- 表格 -->
    <el-table
      v-loading="loading"
      :data="templateList"
      @selection-change="handleSelectionChange"
      row-key="templateId"
    >
      <el-table-column type="selection" width="55" />
      <el-table-column label="模板编码" prop="templateCode" width="140" show-overflow-tooltip />
      <el-table-column label="模板名称" prop="templateName" min-width="180" show-overflow-tooltip />
      <el-table-column label="标准类型" prop="standardType" width="120" align="center">
        <template #default="{ row }">
          <el-tag size="small" type="primary">{{ row.standardType }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="语言" prop="language" width="100" align="center">
        <template #default="{ row }">
          {{ getLanguageText(row.language) }}
        </template>
      </el-table-column>
      <el-table-column label="版本" prop="version" width="100" align="center" />
      <el-table-column label="状态" prop="status" width="80" align="center">
        <template #default="{ row }">
          <el-tag :type="row.status === '0' ? 'success' : 'danger'" size="small">
            {{ row.status === '0' ? '正常' : '停用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="描述" prop="description" min-width="200" show-overflow-tooltip />
      <el-table-column label="创建时间" prop="createTime" width="160" align="center" />
      <el-table-column label="操作" width="160" align="center" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" size="small" @click="handleView(row)">查看</el-button>
          <el-button link type="primary" size="small" @click="handleUpdate(row)">编辑</el-button>
          <el-button link type="danger" size="small" @click="handleDelete(row.templateId)">删除</el-button>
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
        @size-change="loadTemplateList"
        @current-change="loadTemplateList"
      />
    </div>

    <!-- 新增/编辑对话框 -->
    <el-dialog
      :title="dialog.title"
      v-model="dialog.visible"
      width="800px"
      append-to-body
      :close-on-click-modal="false"
    >
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="模板编码" prop="templateCode">
              <el-input v-model="form.templateCode" placeholder="请输入模板编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="模板名称" prop="templateName">
              <el-input v-model="form.templateName" placeholder="请输入模板名称" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="标准类型" prop="standardType">
              <el-select v-model="form.standardType" placeholder="请选择标准类型" style="width: 100%">
                <el-option label="GRI" value="GRI" />
                <el-option label="TCFD" value="TCFD" />
                <el-option label="ISSB" value="ISSB" />
                <el-option label="CSRD" value="CSRD" />
                <el-option label="SEC" value="SEC" />
                <el-option label="CBAM" value="CBAM" />
                <el-option label="ESG_CN" value="ESG_CN" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="语言" prop="language">
              <el-select v-model="form.language" placeholder="请选择语言" style="width: 100%">
                <el-option label="简体中文" value="zh-CN" />
                <el-option label="English" value="en-US" />
                <el-option label="日本語" value="ja-JP" />
                <el-option label="Français" value="fr-FR" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="版本号" prop="version">
              <el-input v-model="form.version" placeholder="例如：v1.0" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-radio-group v-model="form.status">
                <el-radio value="0">正常</el-radio>
                <el-radio value="1">停用</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="模板内容" prop="templateContent">
          <el-input
            v-model="form.templateContent"
            type="textarea"
            :rows="10"
            placeholder="请输入模板内容（JSON 格式）"
          />
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input
            v-model="form.description"
            type="textarea"
            :rows="3"
            placeholder="请输入模板描述"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialog.visible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">确定</el-button>
      </template>
    </el-dialog>

    <!-- 查看详情对话框 -->
    <el-dialog
      title="模板详情"
      v-model="viewDialog.visible"
      width="800px"
      append-to-body
    >
      <el-descriptions :column="2" border>
        <el-descriptions-item label="模板编码">{{ viewData.templateCode }}</el-descriptions-item>
        <el-descriptions-item label="模板名称">{{ viewData.templateName }}</el-descriptions-item>
        <el-descriptions-item label="标准类型">{{ viewData.standardType }}</el-descriptions-item>
        <el-descriptions-item label="语言">{{ getLanguageText(viewData.language) }}</el-descriptions-item>
        <el-descriptions-item label="版本号">{{ viewData.version }}</el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag :type="viewData.status === '0' ? 'success' : 'danger'" size="small">
            {{ viewData.status === '0' ? '正常' : '停用' }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="描述" :span="2">{{ viewData.description }}</el-descriptions-item>
        <el-descriptions-item label="模板内容" :span="2">
          <pre class="json-pre">{{ formatJson(viewData.templateContent) }}</pre>
        </el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search, Plus, Delete, Refresh } from '@element-plus/icons-vue'
import {
  listReportTemplate,
  getReportTemplate,
  addReportTemplate,
  updateReportTemplate,
  delReportTemplate
} from '@/api/report/task'

const loading = ref(false)
const templateList = ref([])
const total = ref(0)
const selectedIds = ref([])
const formRef = ref(null)

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  templateName: undefined,
  standardType: undefined,
  language: undefined,
  status: undefined
})

const dialog = reactive({
  visible: false,
  title: ''
})

const form = reactive({
  templateId: undefined,
  templateCode: '',
  templateName: '',
  standardType: '',
  language: 'zh-CN',
  templateContent: '',
  version: 'v1.0',
  description: '',
  status: '0'
})

const rules = {
  templateCode: [{ required: true, message: '模板编码不能为空', trigger: 'blur' }],
  templateName: [{ required: true, message: '模板名称不能为空', trigger: 'blur' }],
  standardType: [{ required: true, message: '标准类型不能为空', trigger: 'change' }],
  language: [{ required: true, message: '语言不能为空', trigger: 'change' }],
  templateContent: [{ required: true, message: '模板内容不能为空', trigger: 'blur' }]
}

const viewDialog = reactive({
  visible: false
})

const viewData = reactive({})

// 获取语言文本
const getLanguageText = (language) => {
  const map = {
    'zh-CN': '简体中文',
    'en-US': 'English',
    'ja-JP': '日本語',
    'fr-FR': 'Français'
  }
  return map[language] || language
}

// 加载模板列表
const loadTemplateList = async () => {
  loading.value = true
  try {
    const res = await listReportTemplate(queryParams)
    templateList.value = res.data.records || res.data || []
    total.value = res.data.total || 0
  } catch (error) {
    console.error('加载模板列表失败:', error)
  } finally {
    loading.value = false
  }
}

// 重置查询
const resetQuery = () => {
  queryParams.templateName = undefined
  queryParams.standardType = undefined
  queryParams.language = undefined
  queryParams.status = undefined
  queryParams.pageNum = 1
  loadTemplateList()
}

// 选择变化
const handleSelectionChange = (selection) => {
  selectedIds.value = selection.map(item => item.templateId)
}

// 新增
const handleAdd = () => {
  resetForm()
  dialog.visible = true
  dialog.title = '新增报告模板'
}

// 编辑
const handleUpdate = async (row) => {
  resetForm()
  try {
    const res = await getReportTemplate(row.templateId)
    Object.assign(form, res.data)
    dialog.visible = true
    dialog.title = '编辑报告模板'
  } catch (error) {
    console.error('获取模板详情失败:', error)
  }
}

// 查看
const handleView = async (row) => {
  try {
    const res = await getReportTemplate(row.templateId)
    Object.assign(viewData, res.data)
    viewDialog.visible = true
  } catch (error) {
    console.error('获取模板详情失败:', error)
  }
}

// 删除
const handleDelete = (ids) => {
  const templateIds = ids.templateId ? ids.templateId : selectedIds.value
  if (!templateIds.length) {
    ElMessage.warning('请选择要删除的数据')
    return
  }

  ElMessageBox.confirm(`确认删除选中的模板吗？`, '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await delReportTemplate(templateIds)
      ElMessage.success('删除成功')
      loadTemplateList()
    } catch (error) {
      console.error('删除失败:', error)
    }
  })
}

// 提交表单
const submitForm = () => {
  formRef.value.validate(async (valid) => {
    if (!valid) return

    try {
      if (form.templateId) {
        await updateReportTemplate(form.templateId, { ...form })
        ElMessage.success('修改成功')
      } else {
        await addReportTemplate({ ...form })
        ElMessage.success('新增成功')
      }
      dialog.visible = false
      loadTemplateList()
    } catch (error) {
      console.error('提交失败:', error)
    }
  })
}

// 重置表单
const resetForm = () => {
  Object.keys(form).forEach(key => {
    form[key] = undefined
  })
  form.language = 'zh-CN'
  form.version = 'v1.0'
  form.status = '0'
}

// 格式化 JSON
const formatJson = (jsonStr) => {
  if (!jsonStr) return ''
  try {
    return JSON.stringify(JSON.parse(jsonStr), null, 2)
  } catch {
    return jsonStr
  }
}

onMounted(() => {
  loadTemplateList()
})
</script>

<style scoped lang="scss">
@use '@/styles/variables.scss' as *;

.app-container {
  padding: 20px;
}

.mb-4 {
  margin-bottom: 16px;
}

.pagination-container {
  display: flex;
  justify-content: flex-end;
  margin-top: 20px;
}

.json-pre {
  white-space: pre-wrap;
  word-wrap: break-word;
  font-family: monospace;
  font-size: 13px;
  line-height: 1.6;
  max-height: 400px;
  overflow: auto;
  background: $slate-50;
  padding: 12px;
  border-radius: $radius-md;
}
</style>
