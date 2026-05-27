<template>
  <div class="app-container">
    <el-row class="mb-4">
      <el-button type="primary" plain :icon="Plus" @click="handleAdd">新增</el-button>
    </el-row>
    <el-table v-loading="loading" :data="deptList" row-key="deptId" default-expand-all :tree-props="{ children: 'children', hasChildren: 'hasChildren' }">
      <el-table-column prop="deptName" label="部门名称" width="200" />
      <el-table-column prop="orderNum" label="排序" width="80" />
      <el-table-column prop="leader" label="负责人" width="120" />
      <el-table-column prop="phone" label="联系电话" width="130" />
      <el-table-column prop="email" label="邮箱" width="180" />
      <el-table-column prop="status" label="状态" width="80"><template #default="scope"><el-tag :type="scope.row.status === '0' ? 'success' : 'danger'">{{ scope.row.status === '0' ? '正常' : '停用' }}</el-tag></template></el-table-column>
      <el-table-column prop="createTime" label="创建时间" width="160" />
      <el-table-column label="操作" fixed="right" width="200">
        <template #default="scope">
          <el-button link type="primary" :icon="Edit" @click="handleUpdate(scope.row)">修改</el-button>
          <el-button link type="primary" @click="handleAdd(scope.row)">新增</el-button>
          <el-button link type="danger" :icon="Delete" @click="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog :title="dialog.title" v-model="dialog.visible" width="600px" append-to-body>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="80px">
        <el-row>
          <el-col :span="24">
            <el-form-item label="上级部门">
              <el-tree-select v-model="form.parentId" :data="deptOptions" :props="{ value: 'deptId', label: 'deptName', children: 'children' }"
                value-key="deptId" placeholder="选择上级部门" check-strictly />
            </el-form-item>
          </el-col>
          <el-col :span="12"><el-form-item label="部门名称" prop="deptName"><el-input v-model="form.deptName" placeholder="请输入部门名称" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="显示排序" prop="orderNum"><el-input-number v-model="form.orderNum" :min="0" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="负责人"><el-input v-model="form.leader" placeholder="请输入负责人" maxlength="20" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="联系电话"><el-input v-model="form.phone" placeholder="请输入联系电话" maxlength="11" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="邮箱"><el-input v-model="form.email" placeholder="请输入邮箱" maxlength="50" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="部门状态"><el-radio-group v-model="form.status"><el-radio label="0">正常</el-radio><el-radio label="1">停用</el-radio></el-radio-group></el-form-item></el-col>
        </el-row>
      </el-form>
      <template #footer>
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="dialog.visible = false">取 消</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Delete, Edit } from '@element-plus/icons-vue'
import { listDept, getDept, addDept, updateDept, delDept } from '@/api/system'

const loading = ref(false)
const deptList = ref<any[]>([])
const deptOptions = ref<any[]>([])
const dialog = reactive({ visible: false, title: '' })
const form = reactive<any>({ status: '0', parentId: 0, orderNum: 0 })
const formRef = ref()
const rules = { deptName: [{ required: true, message: '部门名称不能为空', trigger: 'blur' }], orderNum: [{ required: true, message: '显示排序不能为空', trigger: 'blur' }] }

function getList() {
  loading.value = true
  listDept({}).then((res: any) => { deptList.value = buildTree(res.data || []); loading.value = false }).catch(() => loading.value = false)
}
function buildTree(data: any[], parentId = 0) {
  const tree: any[] = []
  data.forEach(item => { if (item.parentId === parentId) { const children = buildTree(data, item.deptId); if (children.length) item.children = children; tree.push(item) } })
  return tree
}
function getDeptOptions() {
  listDept({}).then((res: any) => { deptOptions.value = [{ deptId: 0, deptName: '主类目', children: buildTree(res.data || []) }] })
}
function handleAdd(row?: any) {
  resetForm(); dialog.visible = true; dialog.title = '添加部门'; getDeptOptions()
  if (row && row.deptId) { form.parentId = row.deptId }
}
function handleUpdate(row: any) {
  resetForm(); dialog.visible = true; dialog.title = '修改部门'; getDeptOptions()
  getDept(row.deptId).then((res: any) => { Object.assign(form, res.data) })
}
function handleDelete(row: any) {
  ElMessageBox.confirm('确认删除名称为"' + row.deptName + '"的部门？', '提示', { type: 'warning' }).then(() => {
    delDept(row.deptId).then(() => { getList(); ElMessage.success('删除成功') })
  })
}
function submitForm() {
  formRef.value.validate((valid: boolean) => {
    if (!valid) return
    if (form.deptId) {
      updateDept(form).then(() => { dialog.visible = false; getList(); ElMessage.success('修改成功') })
    } else {
      addDept(form).then(() => { dialog.visible = false; getList(); ElMessage.success('新增成功') })
    }
  })
}
function resetForm() { Object.assign(form, { deptId: undefined, parentId: 0, deptName: '', orderNum: 0, leader: '', phone: '', email: '', status: '0' }) }
onMounted(() => getList())
</script>
<style scoped>.app-container { padding: 20px; }</style>
