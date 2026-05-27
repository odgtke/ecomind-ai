<template>
  <div class="app-container">
    <el-form :model="queryParams" :inline="true" class="mb-4">
      <el-form-item label="参数名称"><el-input v-model="queryParams.configName" placeholder="参数名称" clearable /></el-form-item>
      <el-form-item label="参数键名"><el-input v-model="queryParams.configKey" placeholder="参数键名" clearable /></el-form-item>
      <el-form-item label="系统内置">
        <el-select v-model="queryParams.configType" placeholder="系统内置" clearable><el-option label="是" value="Y" /><el-option label="否" value="N" /></el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" :icon="Search" @click="handleQuery">搜索</el-button>
        <el-button :icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>
    <el-row class="mb-4">
      <el-button type="primary" plain :icon="Plus" @click="handleAdd">新增</el-button>
      <el-button type="danger" plain :icon="Delete" :disabled="!selectedIds.length" @click="handleDelete">删除</el-button>
    </el-row>
    <el-table v-loading="loading" :data="configList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" />
      <el-table-column label="参数主键" prop="configId" width="80" />
      <el-table-column label="参数名称" prop="configName" />
      <el-table-column label="参数键名" prop="configKey" />
      <el-table-column label="参数键值" prop="configValue" />
      <el-table-column label="系统内置" width="90"><template #default="scope"><el-tag :type="scope.row.configType === 'Y' ? 'danger' : ''">{{ scope.row.configType === 'Y' ? '是' : '否' }}</el-tag></template></el-table-column>
      <el-table-column label="备注" prop="remark" />
      <el-table-column label="创建时间" prop="createTime" width="160" />
      <el-table-column label="操作" fixed="right" width="150">
        <template #default="scope">
          <el-button link type="primary" :icon="Edit" @click="handleUpdate(scope.row)">修改</el-button>
          <el-button link type="danger" :icon="Delete" @click="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="参数名称" prop="configName"><el-input v-model="form.configName" placeholder="请输入参数名称" /></el-form-item>
        <el-form-item label="参数键名" prop="configKey"><el-input v-model="form.configKey" placeholder="请输入参数键名" /></el-form-item>
        <el-form-item label="参数键值" prop="configValue"><el-input v-model="form.configValue" placeholder="请输入参数键值" /></el-form-item>
        <el-form-item label="系统内置"><el-radio-group v-model="form.configType"><el-radio label="Y">是</el-radio><el-radio label="N">否</el-radio></el-radio-group></el-form-item>
        <el-form-item label="备注"><el-input v-model="form.remark" type="textarea" /></el-form-item>
      </el-form>
      <template #footer><el-button type="primary" @click="submitForm">确 定</el-button><el-button @click="dialog.visible = false">取 消</el-button></template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search, Refresh, Plus, Delete, Edit } from '@element-plus/icons-vue'
import { listConfig, getConfig, addConfig, updateConfig, delConfig } from '@/api/system'

const loading = ref(false)
const configList = ref<any[]>([])
const total = ref(0)
const selectedIds = ref<number[]>([])
const queryParams = reactive({ pageNum: 1, pageSize: 10, configName: '', configKey: '', configType: '' })
const dialog = reactive({ visible: false, title: '' })
const form = reactive<any>({})
const formRef = ref()
const rules = { configName: [{ required: true, message: '参数名称不能为空', trigger: 'blur' }], configKey: [{ required: true, message: '参数键名不能为空', trigger: 'blur' }], configValue: [{ required: true, message: '参数键值不能为空', trigger: 'blur' }] }

function getList() {
  loading.value = true
  listConfig(queryParams).then((res: any) => { configList.value = res.data.records || []; total.value = res.data.total || 0; loading.value = false }).catch(() => loading.value = false)
}
function handleQuery() { queryParams.pageNum = 1; getList() }
function resetQuery() { queryParams.configName = ''; queryParams.configKey = ''; queryParams.configType = ''; handleQuery() }
function handleSelectionChange(selection: any[]) { selectedIds.value = selection.map(i => i.configId) }
function handleAdd() { resetForm(); dialog.visible = true; dialog.title = '添加参数' }
function handleUpdate(row: any) { resetForm(); dialog.visible = true; dialog.title = '修改参数'; getConfig(row.configId).then((res: any) => { Object.assign(form, res.data) }) }
function handleDelete(row?: any) {
  const configIds = row ? [row.configId] : selectedIds.value
  if (!configIds.length) return
  ElMessageBox.confirm('确认删除参数编号为"' + configIds + '"的数据？', '提示', { type: 'warning' }).then(() => {
    delConfig(configIds).then(() => { getList(); ElMessage.success('删除成功') })
  })
}
function submitForm() {
  formRef.value.validate((valid: boolean) => {
    if (!valid) return
    if (form.configId) {
      updateConfig(form).then(() => { dialog.visible = false; getList(); ElMessage.success('修改成功') })
    } else {
      addConfig(form).then(() => { dialog.visible = false; getList(); ElMessage.success('新增成功') })
    }
  })
}
function resetForm() { Object.keys(form).forEach(k => delete form[k]); form.configType = 'N' }
onMounted(() => getList())
</script>
<style scoped>.app-container { padding: 20px; }</style>
