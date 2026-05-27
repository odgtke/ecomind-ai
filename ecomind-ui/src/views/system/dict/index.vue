<template>
  <div class="app-container">
    <el-row :gutter="20">
      <el-col :span="10">
        <el-form :model="typeQuery" :inline="true" class="mb-4">
          <el-form-item label="字典名称"><el-input v-model="typeQuery.dictName" placeholder="字典名称" clearable /></el-form-item>
          <el-form-item><el-button type="primary" :icon="Search" @click="getTypeList">搜索</el-button></el-form-item>
        </el-form>
        <el-row class="mb-4">
          <el-button type="primary" plain :icon="Plus" @click="handleTypeAdd">新增</el-button>
          <el-button type="danger" plain :icon="Delete" :disabled="!selectedTypeIds.length" @click="handleTypeDelete">删除</el-button>
        </el-row>
        <el-table v-loading="typeLoading" :data="typeList" highlight-current-row @row-click="handleTypeRowClick" @selection-change="handleTypeSelectionChange">
          <el-table-column type="selection" width="55" />
          <el-table-column label="字典名称" prop="dictName" />
          <el-table-column label="字典类型" prop="dictType" />
          <el-table-column label="状态" width="70"><template #default="scope"><el-tag :type="scope.row.status === '0' ? 'success' : 'danger'">{{ scope.row.status === '0' ? '正常' : '停用' }}</el-tag></template></el-table-column>
          <el-table-column label="操作" width="120"><template #default="scope"><el-button link type="primary" :icon="Edit" @click.stop="handleTypeUpdate(scope.row)">修改</el-button></template></el-table-column>
        </el-table>
      </el-col>
      <el-col :span="14">
        <el-form :model="dataQuery" :inline="true" class="mb-4">
          <el-form-item label="字典标签"><el-input v-model="dataQuery.dictLabel" placeholder="字典标签" clearable /></el-form-item>
          <el-form-item><el-button type="primary" :icon="Search" @click="getDataList">搜索</el-button></el-form-item>
        </el-form>
        <el-row class="mb-4">
          <el-button type="primary" plain :icon="Plus" @click="handleDataAdd" :disabled="!currentDictType">新增</el-button>
          <el-button type="danger" plain :icon="Delete" :disabled="!selectedDataIds.length" @click="handleDataDelete">删除</el-button>
        </el-row>
        <el-table v-loading="dataLoading" :data="dataList" @selection-change="handleDataSelectionChange">
          <el-table-column type="selection" width="55" />
          <el-table-column label="字典编码" prop="dictCode" width="80" />
          <el-table-column label="字典标签" prop="dictLabel" />
          <el-table-column label="字典键值" prop="dictValue" />
          <el-table-column label="字典排序" prop="dictSort" width="80" />
          <el-table-column label="状态" width="70"><template #default="scope"><el-tag :type="scope.row.status === '0' ? 'success' : 'danger'">{{ scope.row.status === '0' ? '正常' : '停用' }}</el-tag></template></el-table-column>
          <el-table-column label="操作" width="120"><template #default="scope"><el-button link type="primary" :icon="Edit" @click="handleDataUpdate(scope.row)">修改</el-button></template></el-table-column>
        </el-table>
      </el-col>
    </el-row>

    <el-dialog :title="typeDialog.title" v-model="typeDialog.visible" width="500px" append-to-body>
      <el-form ref="typeFormRef" :model="typeForm" :rules="typeRules" label-width="80px">
        <el-form-item label="字典名称" prop="dictName"><el-input v-model="typeForm.dictName" placeholder="请输入字典名称" /></el-form-item>
        <el-form-item label="字典类型" prop="dictType"><el-input v-model="typeForm.dictType" placeholder="请输入字典类型" /></el-form-item>
        <el-form-item label="状态"><el-radio-group v-model="typeForm.status"><el-radio label="0">正常</el-radio><el-radio label="1">停用</el-radio></el-radio-group></el-form-item>
        <el-form-item label="备注"><el-input v-model="typeForm.remark" type="textarea" /></el-form-item>
      </el-form>
      <template #footer><el-button type="primary" @click="submitTypeForm">确 定</el-button><el-button @click="typeDialog.visible = false">取 消</el-button></template>
    </el-dialog>

    <el-dialog :title="dataDialog.title" v-model="dataDialog.visible" width="500px" append-to-body>
      <el-form ref="dataFormRef" :model="dataForm" :rules="dataRules" label-width="80px">
        <el-form-item label="字典类型"><el-input v-model="dataForm.dictType" disabled /></el-form-item>
        <el-form-item label="数据标签" prop="dictLabel"><el-input v-model="dataForm.dictLabel" placeholder="请输入数据标签" /></el-form-item>
        <el-form-item label="数据键值" prop="dictValue"><el-input v-model="dataForm.dictValue" placeholder="请输入数据键值" /></el-form-item>
        <el-form-item label="显示排序" prop="dictSort"><el-input-number v-model="dataForm.dictSort" :min="0" /></el-form-item>
        <el-form-item label="回显样式"><el-input v-model="dataForm.listClass" placeholder="请输入回显样式" /></el-form-item>
        <el-form-item label="状态"><el-radio-group v-model="dataForm.status"><el-radio label="0">正常</el-radio><el-radio label="1">停用</el-radio></el-radio-group></el-form-item>
        <el-form-item label="备注"><el-input v-model="dataForm.remark" type="textarea" /></el-form-item>
      </el-form>
      <template #footer><el-button type="primary" @click="submitDataForm">确 定</el-button><el-button @click="dataDialog.visible = false">取 消</el-button></template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search, Plus, Delete, Edit } from '@element-plus/icons-vue'
import { listDictType, addDictType, updateDictType, delDictType, listDictData, addDictData, updateDictData, delDictData } from '@/api/system'

const typeLoading = ref(false)
const dataLoading = ref(false)
const typeList = ref<any[]>([])
const dataList = ref<any[]>([])
const selectedTypeIds = ref<number[]>([])
const selectedDataIds = ref<number[]>([])
const currentDictType = ref('')
const typeQuery = reactive({ dictName: '' })
const dataQuery = reactive({ dictType: '', dictLabel: '' })

const typeDialog = reactive({ visible: false, title: '' })
const typeForm = reactive<any>({ status: '0' })
const typeFormRef = ref()
const typeRules = { dictName: [{ required: true, message: '字典名称不能为空', trigger: 'blur' }], dictType: [{ required: true, message: '字典类型不能为空', trigger: 'blur' }] }

const dataDialog = reactive({ visible: false, title: '' })
const dataForm = reactive<any>({ status: '0', dictSort: 0 })
const dataFormRef = ref()
const dataRules = { dictLabel: [{ required: true, message: '数据标签不能为空', trigger: 'blur' }], dictValue: [{ required: true, message: '数据键值不能为空', trigger: 'blur' }] }

function getTypeList() {
  typeLoading.value = true
  listDictType(typeQuery).then((res: any) => { typeList.value = res.data.records || []; typeLoading.value = false }).catch(() => typeLoading.value = false)
}
function getDataList() {
  if (!currentDictType.value) return
  dataLoading.value = true
  dataQuery.dictType = currentDictType.value
  listDictData(dataQuery).then((res: any) => { dataList.value = res.data.records || []; dataLoading.value = false }).catch(() => dataLoading.value = false)
}
function handleTypeRowClick(row: any) { currentDictType.value = row.dictType; getDataList() }
function handleTypeSelectionChange(selection: any[]) { selectedTypeIds.value = selection.map(i => i.dictId) }
function handleDataSelectionChange(selection: any[]) { selectedDataIds.value = selection.map(i => i.dictCode) }
function handleTypeAdd() { resetTypeForm(); typeDialog.visible = true; typeDialog.title = '添加字典类型' }
function handleTypeUpdate(row: any) { resetTypeForm(); typeDialog.visible = true; typeDialog.title = '修改字典类型'; Object.assign(typeForm, row) }
function handleTypeDelete() {
  if (!selectedTypeIds.value.length) return
  ElMessageBox.confirm('确认删除字典编号为"' + selectedTypeIds.value + '"的数据？', '提示', { type: 'warning' }).then(() => {
    delDictType(selectedTypeIds.value).then(() => { getTypeList(); ElMessage.success('删除成功') })
  })
}
function submitTypeForm() {
  typeFormRef.value.validate((valid: boolean) => {
    if (!valid) return
    if (typeForm.dictId) {
      updateDictType(typeForm).then(() => { typeDialog.visible = false; getTypeList(); ElMessage.success('修改成功') })
    } else {
      addDictType(typeForm).then(() => { typeDialog.visible = false; getTypeList(); ElMessage.success('新增成功') })
    }
  })
}
function resetTypeForm() { Object.keys(typeForm).forEach(k => delete typeForm[k]); typeForm.status = '0' }

function handleDataAdd() { resetDataForm(); dataDialog.visible = true; dataDialog.title = '添加字典数据'; dataForm.dictType = currentDictType.value }
function handleDataUpdate(row: any) { resetDataForm(); dataDialog.visible = true; dataDialog.title = '修改字典数据'; Object.assign(dataForm, row) }
function handleDataDelete() {
  if (!selectedDataIds.value.length) return
  ElMessageBox.confirm('确认删除字典编码为"' + selectedDataIds.value + '"的数据？', '提示', { type: 'warning' }).then(() => {
    delDictData(selectedDataIds.value).then(() => { getDataList(); ElMessage.success('删除成功') })
  })
}
function submitDataForm() {
  dataFormRef.value.validate((valid: boolean) => {
    if (!valid) return
    if (dataForm.dictCode) {
      updateDictData(dataForm).then(() => { dataDialog.visible = false; getDataList(); ElMessage.success('修改成功') })
    } else {
      addDictData(dataForm).then(() => { dataDialog.visible = false; getDataList(); ElMessage.success('新增成功') })
    }
  })
}
function resetDataForm() { Object.keys(dataForm).forEach(k => delete dataForm[k]); dataForm.status = '0'; dataForm.dictSort = 0 }

onMounted(() => getTypeList())
</script>
<style scoped>.app-container { padding: 20px; }</style>
