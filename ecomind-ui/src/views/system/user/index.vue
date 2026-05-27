<template>
  <div class="app-container">
    <el-row :gutter="20" class="mb-4">
      <el-col :span="24">
        <el-form :model="queryParams" ref="queryRef" :inline="true">
          <el-form-item label="用户名称" prop="userName">
            <el-input v-model="queryParams.userName" placeholder="请输入用户名称" clearable />
          </el-form-item>
          <el-form-item label="手机号码" prop="phonenumber">
            <el-input v-model="queryParams.phonenumber" placeholder="请输入手机号码" clearable />
          </el-form-item>
          <el-form-item label="状态" prop="status">
            <el-select v-model="queryParams.status" placeholder="用户状态" clearable>
              <el-option label="正常" value="0" />
              <el-option label="停用" value="1" />
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" :icon="Search" @click="handleQuery">搜索</el-button>
            <el-button :icon="Refresh" @click="resetQuery">重置</el-button>
          </el-form-item>
        </el-form>
      </el-col>
    </el-row>

    <el-row class="mb-4">
      <el-button type="primary" plain :icon="Plus" @click="handleAdd">新增</el-button>
      <el-button type="danger" plain :icon="Delete" :disabled="!selectedIds.length" @click="handleDelete">删除</el-button>
    </el-row>

    <el-table v-loading="loading" :data="userList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" />
      <el-table-column label="用户编号" prop="userId" width="80" />
      <el-table-column label="用户名称" prop="userName" width="120" />
      <el-table-column label="用户昵称" prop="nickName" width="120" />
      <el-table-column label="部门" prop="dept.deptName" width="120" />
      <el-table-column label="手机号码" prop="phonenumber" width="120" />
      <el-table-column label="状态" width="100">
        <template #default="scope">
          <el-switch v-model="scope.row.status" active-value="0" inactive-value="1" @change="handleStatusChange(scope.row)" />
        </template>
      </el-table-column>
      <el-table-column label="创建时间" prop="createTime" width="160" />
      <el-table-column label="操作" fixed="right" width="180">
        <template #default="scope">
          <el-button link type="primary" :icon="Edit" @click="handleUpdate(scope.row)">修改</el-button>
          <el-button link type="danger" :icon="Delete" @click="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination v-model:current-page="queryParams.pageNum" v-model:page-size="queryParams.pageSize"
      :total="total" :page-sizes="[10, 20, 50, 100]" layout="total, sizes, prev, pager, next, jumper"
      class="mt-4" @size-change="getList" @current-change="getList" />

    <!-- 添加/修改对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="600px" append-to-body>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="80px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="用户昵称" prop="nickName">
              <el-input v-model="form.nickName" placeholder="请输入用户昵称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="归属部门" prop="deptId">
              <el-tree-select v-model="form.deptId" :data="deptOptions" :props="{ value: 'deptId', label: 'deptName', children: 'children' }"
                value-key="deptId" placeholder="请选择归属部门" check-strictly />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="手机号码" prop="phonenumber">
              <el-input v-model="form.phonenumber" placeholder="请输入手机号码" maxlength="11" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="邮箱" prop="email">
              <el-input v-model="form.email" placeholder="请输入邮箱" maxlength="50" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="用户名称" prop="userName">
              <el-input v-model="form.userName" placeholder="请输入用户名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="用户密码" prop="password" v-if="form.userId == undefined">
              <el-input v-model="form.password" placeholder="请输入用户密码" type="password" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="用户性别">
              <el-select v-model="form.sex" placeholder="请选择">
                <el-option label="男" value="0" />
                <el-option label="女" value="1" />
                <el-option label="未知" value="2" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态">
              <el-radio-group v-model="form.status">
                <el-radio label="0">正常</el-radio>
                <el-radio label="1">停用</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="角色">
              <el-select v-model="form.roleIds" multiple placeholder="请选择">
                <el-option v-for="item in roleOptions" :key="item.roleId" :label="item.roleName" :value="item.roleId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="岗位">
              <el-select v-model="form.postIds" multiple placeholder="请选择">
                <el-option v-for="item in postOptions" :key="item.postId" :label="item.postName" :value="item.postId" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="备注">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
        </el-form-item>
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
import { Search, Refresh, Plus, Delete, Edit } from '@element-plus/icons-vue'
import { listUser, getUser, addUser, updateUser, delUser, changeUserStatus } from '@/api/system'
import { optionSelect as listRole } from '@/api/system'
import { listPost } from '@/api/system'
import { deptTreeselect } from '@/api/system'

const loading = ref(false)
const userList = ref<any[]>([])
const total = ref(0)
const selectedIds = ref<number[]>([])
const deptOptions = ref<any[]>([])
const roleOptions = ref<any[]>([])
const postOptions = ref<any[]>([])

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  userName: '',
  phonenumber: '',
  status: ''
})

const dialog = reactive({ visible: false, title: '' })
const form = reactive<any>({})
const formRef = ref()
const rules = {
  userName: [{ required: true, message: '用户名称不能为空', trigger: 'blur' }],
  nickName: [{ required: true, message: '用户昵称不能为空', trigger: 'blur' }],
  password: [{ required: true, message: '用户密码不能为空', trigger: 'blur' }],
  email: [{ type: 'email', message: '请输入正确的邮箱地址', trigger: ['blur', 'change'] }],
  phonenumber: [{ pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }]
}

function getList() {
  loading.value = true
  listUser(queryParams).then((res: any) => {
    userList.value = res.data.records || []
    total.value = res.data.total || 0
    loading.value = false
  }).catch(() => { loading.value = false })
}

function getTreeselect() {
  deptTreeselect().then((res: any) => {
    deptOptions.value = res.data || []
  })
}

function getRoles() {
  listRole().then((res: any) => {
    roleOptions.value = res.data || []
  })
}

function getPosts() {
  listPost({}).then((res: any) => {
    postOptions.value = res.data.records || []
  })
}

function handleQuery() {
  queryParams.pageNum = 1
  getList()
}

function resetQuery() {
  queryParams.userName = ''
  queryParams.phonenumber = ''
  queryParams.status = ''
  handleQuery()
}

function handleSelectionChange(selection: any[]) {
  selectedIds.value = selection.map(item => item.userId)
}

function handleAdd() {
  resetForm()
  dialog.visible = true
  dialog.title = '添加用户'
  getTreeselect()
  getRoles()
  getPosts()
}

function handleUpdate(row: any) {
  resetForm()
  dialog.visible = true
  dialog.title = '修改用户'
  getTreeselect()
  getRoles()
  getPosts()
  getUser(row.userId).then((res: any) => {
    Object.assign(form, res.data.data)
    form.roleIds = res.data.roleIds || []
    form.postIds = res.data.postIds || []
  })
}

function handleDelete(row?: any) {
  const userIds = row ? [row.userId] : selectedIds.value
  if (!userIds.length) return
  ElMessageBox.confirm('是否确认删除用户编号为"' + userIds + '"的数据项？', '系统提示', { type: 'warning' }).then(() => {
    delUser(userIds).then(() => { getList(); ElMessage.success('删除成功') })
  })
}

function handleStatusChange(row: any) {
  const text = row.status === '0' ? '启用' : '停用'
  ElMessageBox.confirm('确认要"' + text + '""' + row.userName + '"用户吗？', '系统提示', { type: 'warning' }).then(() => {
    changeUserStatus({ userId: row.userId, status: row.status }).then(() => ElMessage.success(text + '成功'))
  }).catch(() => { row.status = row.status === '0' ? '1' : '0' })
}

function submitForm() {
  formRef.value.validate((valid: boolean) => {
    if (!valid) return
    if (form.userId) {
      updateUser(form).then(() => { dialog.visible = false; getList(); ElMessage.success('修改成功') })
    } else {
      addUser(form).then(() => { dialog.visible = false; getList(); ElMessage.success('新增成功') })
    }
  })
}

function resetForm() {
  Object.keys(form).forEach(key => delete form[key])
  form.status = '0'
  form.sex = '0'
}

onMounted(() => {
  getList()
})
</script>

<style scoped>
.app-container { padding: 20px; }
</style>
