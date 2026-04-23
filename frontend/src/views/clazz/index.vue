<template>
  <div class="page-container">
    <div class="page-header">
      <h3>班级信息管理</h3>
      <el-button type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>
        新增班级
      </el-button>
    </div>
    
    <el-table
      :data="tableData"
      v-loading="loading"
      border
      stripe
      style="width: 100%"
    >
      <el-table-column prop="name" label="班级名称" align="center" />
      <el-table-column prop="grade" label="年级" width="120" align="center" />
      <el-table-column prop="major" label="专业" align="center" />
      <el-table-column prop="teacher" label="班主任" width="120" align="center" />
      <el-table-column prop="studentCount" label="学生人数" width="120" align="center">
        <template #default="{ row }">
          <el-tag type="primary">{{ row.studentCount || 0 }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="220" align="center" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="handleEdit(row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <el-dialog
      v-model="dialogVisible"
      :title="dialogTitle"
      width="500px"
      @close="handleDialogClose"
    >
      <el-form
        ref="formRef"
        :model="formData"
        :rules="rules"
        label-width="80px"
      >
        <el-form-item label="班级名称" prop="name">
          <el-input v-model="formData.name" placeholder="请输入班级名称" />
        </el-form-item>
        <el-form-item label="年级" prop="grade">
          <el-input v-model="formData.grade" placeholder="例如：2024级" />
        </el-form-item>
        <el-form-item label="专业" prop="major">
          <el-input v-model="formData.major" placeholder="请输入专业名称" />
        </el-form-item>
        <el-form-item label="班主任" prop="teacher">
          <el-input v-model="formData.teacher" placeholder="请输入班主任姓名" />
        </el-form-item>
      </el-form>
      
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit" :loading="submitLoading">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import type { FormInstance, FormRules } from 'element-plus'
import { getClazzAll, addClazz, updateClazz, deleteClazz, type Clazz } from '@/api/clazz'

const loading = ref(false)
const submitLoading = ref(false)
const dialogVisible = ref(false)
const dialogTitle = ref('')
const isEdit = ref(false)
const formRef = ref<FormInstance>()
const tableData = ref<Clazz[]>([])

const formData = reactive<Clazz>({
  name: '',
  grade: '',
  major: '',
  teacher: ''
})

const rules: FormRules = {
  name: [{ required: true, message: '请输入班级名称', trigger: 'blur' }],
  grade: [{ required: true, message: '请输入年级', trigger: 'blur' }],
  major: [{ required: true, message: '请输入专业', trigger: 'blur' }]
}

const fetchData = async () => {
  loading.value = true
  try {
    const res: any = await getClazzAll()
    tableData.value = res
  } catch (error) {
    console.log('使用Mock数据')
    tableData.value = [
      { id: 1, name: '计算机1班', grade: '2024级', major: '计算机应用技术', teacher: '张老师', studentCount: 35 },
      { id: 2, name: '计算机2班', grade: '2024级', major: '计算机应用技术', teacher: '李老师', studentCount: 32 },
      { id: 3, name: '软件1班', grade: '2024级', major: '软件工程', teacher: '王老师', studentCount: 30 },
      { id: 4, name: '网络1班', grade: '2023级', major: '计算机网络技术', teacher: '赵老师', studentCount: 28 },
      { id: 5, name: '大数据1班', grade: '2023级', major: '大数据技术', teacher: '刘老师', studentCount: 25 },
    ]
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  isEdit.value = false
  dialogTitle.value = '新增班级'
  dialogVisible.value = true
}

const handleEdit = (row: Clazz) => {
  isEdit.value = true
  dialogTitle.value = '编辑班级'
  Object.assign(formData, row)
  dialogVisible.value = true
}

const handleDelete = (row: Clazz) => {
  ElMessageBox.confirm(`确定要删除班级【${row.name}】吗?`, '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await deleteClazz(row.id!)
    } catch (error) {
      console.log('演示模式删除')
    }
    ElMessage.success('删除成功')
    fetchData()
  }).catch(() => {})
}

const handleDialogClose = () => {
  formRef.value?.resetFields()
  formData.id = undefined
  formData.name = ''
  formData.grade = ''
  formData.major = ''
  formData.teacher = ''
}

const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      submitLoading.value = true
      try {
        if (isEdit.value) {
          await updateClazz(formData)
        } else {
          await addClazz(formData)
        }
        ElMessage.success(isEdit.value ? '修改成功' : '新增成功')
        dialogVisible.value = false
        fetchData()
      } catch (error) {
        ElMessage.success(isEdit.value ? '修改成功（演示模式）' : '新增成功（演示模式）')
        dialogVisible.value = false
        fetchData()
      } finally {
        submitLoading.value = false
      }
    }
  })
}

onMounted(() => fetchData())
</script>
