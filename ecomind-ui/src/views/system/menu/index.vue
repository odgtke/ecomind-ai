<template>
  <div class="app-container">
    <el-row class="mb-4">
      <el-button type="primary" plain :icon="Plus" @click="handleAdd">新增</el-button>
    </el-row>
    <el-table v-loading="loading" :data="menuList" row-key="menuId" default-expand-all :tree-props="{ children: 'children', hasChildren: 'hasChildren' }">
      <el-table-column prop="menuName" label="菜单名称" width="160" />
      <el-table-column prop="icon" label="图标" width="80"><template #default="scope"><el-icon v-if="scope.row.icon"><component :is="scope.row.icon.replace('el-icon-','')" /></el-icon></template></el-table-column>
      <el-table-column prop="orderNum" label="排序" width="60" />
      <el-table-column prop="perms" label="权限标识" width="160" />
      <el-table-column prop="component" label="组件路径" width="180" />
      <el-table-column prop="status" label="状态" width="80"><template #default="scope"><el-tag :type="scope.row.status === '0' ? 'success' : 'danger'">{{ scope.row.status === '0' ? '正常' : '停用' }}</el-tag></template></el-table-column>
      <el-table-column prop="createTime" label="创建时间" width="160" />
      <el-table-column label="操作" fixed="right" width="180">
        <template #default="scope">
          <el-button link type="primary" :icon="Edit" @click="handleUpdate(scope.row)">修改</el-button>
          <el-button link type="primary" @click="handleAdd(scope.row)">新增</el-button>
          <el-button link type="danger" :icon="Delete" @click="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog :title="dialog.title" v-model="dialog.visible" width="680px" append-to-body>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="24">
            <el-form-item label="上级菜单">
              <el-tree-select v-model="form.parentId" :data="menuOptions" :props="{ value: 'menuId', label: 'menuName', children: 'children' }"
                value-key="menuId" placeholder="选择上级菜单" check-strictly />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="菜单类型" prop="menuType">
              <el-radio-group v-model="form.menuType"><el-radio label="M">目录</el-radio><el-radio label="C">菜单</el-radio><el-radio label="F">按钮</el-radio></el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24"><el-form-item label="菜单图标" v-if="form.menuType !== 'F'"><el-input v-model="form.icon" placeholder="请输入图标" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="菜单名称" prop="menuName"><el-input v-model="form.menuName" placeholder="请输入菜单名称" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="显示排序" prop="orderNum"><el-input-number v-model="form.orderNum" :min="0" /></el-form-item></el-col>
          <el-col :span="12" v-if="form.menuType !== 'F'"><el-form-item label="路由地址"><el-input v-model="form.path" placeholder="请输入路由地址" /></el-form-item></el-col>
          <el-col :span="12" v-if="form.menuType === 'C'"><el-form-item label="组件路径"><el-input v-model="form.component" placeholder="请输入组件路径" /></el-form-item></el-col>
          <el-col :span="12" v-if="form.menuType !== 'F'"><el-form-item label="权限字符"><el-input v-model="form.perms" placeholder="请输入权限标识" maxlength="100" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="菜单状态"><el-radio-group v-model="form.status"><el-radio label="0">正常</el-radio><el-radio label="1">停用</el-radio></el-radio-group></el-form-item></el-col>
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
import { listMenu, getMenu, addMenu, updateMenu, delMenu, treeselect } from '@/api/system'

const loading = ref(false)
const menuList = ref<any[]>([])
const menuOptions = ref<any[]>([])
const dialog = reactive({ visible: false, title: '' })
const form = reactive<any>({ menuType: 'M', status: '0', parentId: 0, orderNum: 0 })
const formRef = ref()
const rules = { menuName: [{ required: true, message: '菜单名称不能为空', trigger: 'blur' }], menuType: [{ required: true, message: '菜单类型不能为空', trigger: 'blur' }] }

function getList() {
  loading.value = true
  listMenu({}).then((res: any) => { menuList.value = buildTree(res.data || []); loading.value = false }).catch(() => loading.value = false)
}
function buildTree(data: any[], parentId = 0) {
  const tree: any[] = []
  data.forEach(item => { if (item.parentId === parentId) { const children = buildTree(data, item.menuId); if (children.length) item.children = children; tree.push(item) } })
  return tree
}
function getTreeselect() {
  treeselect().then((res: any) => { menuOptions.value = [{ menuId: 0, menuName: '主类目', children: res.data || [] }] })
}
function handleAdd(row?: any) {
  resetForm()
  dialog.visible = true
  dialog.title = '添加菜单'
  getTreeselect()
  if (row && row.menuId) { form.parentId = row.menuId }
}
function handleUpdate(row: any) {
  resetForm(); dialog.visible = true; dialog.title = '修改菜单'; getTreeselect()
  getMenu(row.menuId).then((res: any) => { Object.assign(form, res.data) })
}
function handleDelete(row: any) {
  ElMessageBox.confirm('确认删除名称为"' + row.menuName + '"的菜单？', '提示', { type: 'warning' }).then(() => {
    delMenu(row.menuId).then(() => { getList(); ElMessage.success('删除成功') })
  })
}
function submitForm() {
  formRef.value.validate((valid: boolean) => {
    if (!valid) return
    if (form.menuId) {
      updateMenu(form).then(() => { dialog.visible = false; getList(); ElMessage.success('修改成功') })
    } else {
      addMenu(form).then(() => { dialog.visible = false; getList(); ElMessage.success('新增成功') })
    }
  })
}
function resetForm() { Object.assign(form, { menuId: undefined, parentId: 0, menuName: '', icon: '', path: '', component: '', perms: '', menuType: 'M', orderNum: 0, status: '0' }) }
onMounted(() => getList())
</script>
<style scoped>.app-container { padding: 20px; }</style>
