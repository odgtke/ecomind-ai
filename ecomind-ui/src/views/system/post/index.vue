<template>
  <div class="app-container">
    <el-form :model="queryParams" :inline="true" class="mb-4">
      <el-form-item label="岗位编码"><el-input v-model="queryParams.postCode" placeholder="岗位编码" clearable /></el-form-item>
      <el-form-item label="岗位名称"><el-input v-model="queryParams.postName" placeholder="岗位名称" clearable /></el-form-item>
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
    <el-table v-loading="loading" :data="postList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" />
      <el-table-column label="岗位编号" prop="postId" width="80" />
      <el-table-column label="岗位编码" prop="postCode" width="120" />
      <el-table-column label="岗位名称" prop="postName" width="140" />
      <el-table-column label="岗位排序" prop="postSort" width="100" />
      <el-table-column label="状态" width="80"><template #default="scope"><el-tag :type="scope.row.status === '0' ? 'success' : 'danger'">{{ scope.row.status === '0' ? '正常' : '停用' }}</el-tag></template></el-table-column>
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
        <el-form-item label="岗位名称" prop="postName"><el-input v-model="form.postName" placeholder="请输入岗位名称" /></el-form-item>
        <el-form-item label="岗位编码" prop="postCode"><el-input v-model="form.postCode" placeholder="请输入编码名称" /></el-form-item>
        <el-form-item label="岗位顺序" prop="postSort"><el-input-number v-model="form.postSort" :min="0" /></el-form-item>
        <el-form-item label="岗位状态"><el-radio-group v-model="form.status"><el-radio label="0">正常</el-radio><el-radio label="1">停用</el-radio></el-radio-group></el-form-item>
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
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search, Refresh, Plus, Delete, Edit } from '@element-plus/icons-vue'
import { listPost, getPost, addPost, updatePost, delPost } from '@/api/system'

const loading = ref(false)
const postList = ref<any[]>([])
const total = ref(0)
const selectedIds = ref<number[]>([])
const queryParams = reactive({ pageNum: 1, pageSize: 10, postCode: '', postName: '', status: '' })
const dialog = reactive({ visible: false, title: '' })
const form = reactive<any>({})
const formRef = ref()
const rules = { postName: [{ required: true, message: '岗位名称不能为空', trigger: 'blur' }], postCode: [{ required: true, message: '岗位编码不能为空', trigger: 'blur' }] }

function getList() {
  loading.value = true
  listPost(queryParams).then((res: any) => { postList.value = res.data.records || []; total.value = res.data.total || 0; loading.value = false }).catch(() => loading.value = false)
}
function handleQuery() { queryParams.pageNum = 1; getList() }
function resetQuery() { queryParams.postCode = ''; queryParams.postName = ''; queryParams.status = ''; handleQuery() }
function handleSelectionChange(selection: any[]) { selectedIds.value = selection.map(i => i.postId) }
function handleAdd() { resetForm(); dialog.visible = true; dialog.title = '添加岗位' }
function handleUpdate(row: any) { resetForm(); dialog.visible = true; dialog.title = '修改岗位'; getPost(row.postId).then((res: any) => { Object.assign(form, res.data) }) }
function handleDelete(row?: any) {
  const postIds = row ? [row.postId] : selectedIds.value
  if (!postIds.length) return
  ElMessageBox.confirm('确认删除岗位编号为"' + postIds + '"的数据？', '提示', { type: 'warning' }).then(() => {
    delPost(postIds).then(() => { getList(); ElMessage.success('删除成功') })
  })
}
function submitForm() {
  formRef.value.validate((valid: boolean) => {
    if (!valid) return
    if (form.postId) {
      updatePost(form).then(() => { dialog.visible = false; getList(); ElMessage.success('修改成功') })
    } else {
      addPost(form).then(() => { dialog.visible = false; getList(); ElMessage.success('新增成功') })
    }
  })
}
function resetForm() { Object.keys(form).forEach(k => delete form[k]); form.status = '0'; form.postSort = 0 }
onMounted(() => getList())
</script>
<style scoped>.app-container { padding: 20px; }</style>
