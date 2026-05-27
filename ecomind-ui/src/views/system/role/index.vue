<template>
  <div class="app-container">
    <el-form :model="queryParams" :inline="true" class="mb-4">
      <el-form-item label="角色名称"><el-input v-model="queryParams.roleName" placeholder="角色名称" clearable /></el-form-item>
      <el-form-item label="权限字符"><el-input v-model="queryParams.roleKey" placeholder="权限字符" clearable /></el-form-item>
      <el-form-item label="状态">
        <el-select v-model="queryParams.status" placeholder="状态" clearable><el-option label="正常" value="0" /><el-option label="停用" value="1" /></el-select>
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
    <el-table v-loading="loading" :data="roleList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" />
      <el-table-column label="角色编号" prop="roleId" width="80" />
      <el-table-column label="角色名称" prop="roleName" width="140" />
      <el-table-column label="权限字符" prop="roleKey" width="140" />
      <el-table-column label="显示顺序" prop="roleSort" width="90" />
      <el-table-column label="状态" width="80"><template #default="scope"><el-switch v-model="scope.row.status" active-value="0" inactive-value="1" @change="handleStatusChange(scope.row)" /></template></el-table-column>
      <el-table-column label="创建时间" prop="createTime" width="160" />
      <el-table-column label="操作" fixed="right" width="200">
        <template #default="scope">
          <el-button link type="primary" :icon="Edit" @click="handleUpdate(scope.row)">修改</el-button>
          <el-button link type="primary" @click="handleDataScope(scope.row)">数据权限</el-button>
          <el-button link type="danger" :icon="Delete" @click="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="角色名称" prop="roleName"><el-input v-model="form.roleName" placeholder="请输入角色名称" /></el-form-item>
        <el-form-item label="权限字符" prop="roleKey"><el-input v-model="form.roleKey" placeholder="请输入权限字符" /></el-form-item>
        <el-form-item label="显示顺序" prop="roleSort"><el-input-number v-model="form.roleSort" :min="0" /></el-form-item>
        <el-form-item label="状态"><el-radio-group v-model="form.status"><el-radio label="0">正常</el-radio><el-radio label="1">停用</el-radio></el-radio-group></el-form-item>
        <el-form-item label="菜单权限">
          <el-tree ref="menuRef" :data="menuOptions" show-checkbox node-key="menuId" :props="{ label: 'menuName', children: 'children' }" />
        </el-form-item>
        <el-form-item label="备注"><el-input v-model="form.remark" type="textarea" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="dialog.visible = false">取 消</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, nextTick } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search, Refresh, Plus, Delete, Edit } from '@element-plus/icons-vue'
import { listRole, getRole, addRole, updateRole, delRole, treeselect, roleMenuTreeselect } from '@/api/system'

const loading = ref(false)
const roleList = ref<any[]>([])
const total = ref(0)
const selectedIds = ref<number[]>([])
const menuOptions = ref<any[]>([])
const menuRef = ref()
const queryParams = reactive({ pageNum: 1, pageSize: 10, roleName: '', roleKey: '', status: '' })
const dialog = reactive({ visible: false, title: '' })
const form = reactive<any>({})
const formRef = ref()
const rules = { roleName: [{ required: true, message: '角色名称不能为空', trigger: 'blur' }], roleKey: [{ required: true, message: '权限字符不能为空', trigger: 'blur' }] }

function getList() {
  loading.value = true
  listRole(queryParams).then((res: any) => { roleList.value = res.data.records || []; total.value = res.data.total || 0; loading.value = false }).catch(() => loading.value = false)
}
function getMenuTreeselect() {
  treeselect().then((res: any) => { menuOptions.value = res.data || [] })
}
function handleQuery() { queryParams.pageNum = 1; getList() }
function resetQuery() { queryParams.roleName = ''; queryParams.roleKey = ''; queryParams.status = ''; handleQuery() }
function handleSelectionChange(selection: any[]) { selectedIds.value = selection.map(i => i.roleId) }
function handleAdd() { resetForm(); dialog.visible = true; dialog.title = '添加角色'; getMenuTreeselect(); nextTick(() => menuRef.value?.setCheckedKeys([])) }
function handleUpdate(row: any) {
  resetForm(); dialog.visible = true; dialog.title = '修改角色'; getMenuTreeselect()
  getRole(row.roleId).then((res: any) => { Object.assign(form, res.data) })
  roleMenuTreeselect(row.roleId).then((res: any) => { nextTick(() => menuRef.value?.setCheckedKeys(res.data || [])) })
}
function handleDelete(row?: any) {
  const roleIds = row ? [row.roleId] : selectedIds.value
  if (!roleIds.length) return
  ElMessageBox.confirm('确认删除角色编号为"' + roleIds + '"的数据？', '提示', { type: 'warning' }).then(() => {
    delRole(roleIds).then(() => { getList(); ElMessage.success('删除成功') })
  })
}
function handleStatusChange(row: any) {
  const text = row.status === '0' ? '启用' : '停用'
  ElMessageBox.confirm('确认要' + text + '"' + row.roleName + '"角色吗？', '提示', { type: 'warning' }).then(() => {
    updateRole({ roleId: row.roleId, status: row.status }).then(() => ElMessage.success(text + '成功'))
  }).catch(() => { row.status = row.status === '0' ? '1' : '0' })
}
function handleDataScope(_row: any) { ElMessage.info('数据权限功能开发中') }
function submitForm() {
  formRef.value.validate((valid: boolean) => {
    if (!valid) return
    form.menuIds = menuRef.value?.getCheckedKeys(false)
    if (form.roleId) {
      updateRole(form).then(() => { dialog.visible = false; getList(); ElMessage.success('修改成功') })
    } else {
      addRole(form).then(() => { dialog.visible = false; getList(); ElMessage.success('新增成功') })
    }
  })
}
function resetForm() { Object.keys(form).forEach(k => delete form[k]); form.status = '0'; form.roleSort = 0 }
onMounted(() => getList())
</script>
<style scoped>.app-container { padding: 20px; }</style>
