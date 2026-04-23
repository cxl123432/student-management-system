<template>
  <div class="page-container">
    <div class="page-header">
      <h3>学生成绩管理</h3>
      <el-button type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>
        录入成绩
      </el-button>
    </div>
    
    <el-table
      :data="tableData"
      v-loading="loading"
      border
      stripe
      style="width: 100%"
    >
      <el-table-column prop="studentName" label="学生姓名" width="120" align="center" />
      <el-table-column prop="courseName" label="课程名称" align="center" />
      <el-table-column label="分数" width="120" align="center">
        <template #default="{ row }">
          <el-tag :type="row.score >= 90 ? 'success' : row.score >= 60 ? 'warning' : 'danger'">
            {{ row.score }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="220" align="center" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="handleEdit(row)">修改</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <div class="pagination-bar">
      <el-pagination
        v-model:current-page="pageNum"
        v-model:page-size="pageSize"
        :page-sizes="[10, 20, 50]"
        :total="total"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="fetchData"
        @current-change="fetchData"
      />
    </div>
    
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
        <el-form-item label="学生" prop="studentId">
          <el-input v-model="formData.studentId" type="number" placeholder="请输入学生ID" />
        </el-form-item>
        <el-form-item label="课程" prop="courseId">
          <el-input v-model="formData.courseId" type="number" placeholder="请输入课程ID" />
        </el-form-item>
        <el-form-item label="分数" prop="score">
          <el-slider v-model="formData.score" :min="0" :max="100" show-input />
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
import { getScoreList, addScore, updateScore, deleteScore, type Score } from '@/api/score'

const loading = ref(false)
const submitLoading = ref(false)
const dialogVisible = ref(false)
const dialogTitle = ref('')
const isEdit = ref(false)
const formRef = ref<FormInstance>()
const tableData = ref<Score[]>([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)

const formData = reactive<Score>({
  studentId: 0,
  courseId: 0,
  score: 0
})

const rules: FormRules = {
  studentId: [{ required: true, message: '请输入学生ID', trigger: 'blur' }],
  courseId: [{ required: true, message: '请输入课程ID', trigger: 'blur' }],
  score: [{ required: true, message: '请输入分数', trigger: 'blur' }]
}

const fetchData = async () => {
  loading.value = true
  try {
    const res: any = await getScoreList({ pageNum: pageNum.value, pageSize: pageSize.value })
    tableData.value = res.records
    total.value = res.total
  } catch (error) {
    console.log('使用Mock数据')
    tableData.value = [
      { id: 1, studentId: 1, studentName: '张三', courseId: 1, courseName: 'Java程序设计', score: 85.5 },
      { id: 2, studentId: 1, studentName: '张三', courseId: 2, courseName: 'Python基础', score: 92.0 },
      { id: 3, studentId: 2, studentName: '李四', courseId: 1, courseName: 'Java程序设计', score: 95.0 },
      { id: 4, studentId: 2, studentName: '李四', courseId: 2, courseName: 'Python基础', score: 88.5 },
      { id: 5, studentId: 3, studentName: '王五', courseId: 1, courseName: 'Java程序设计', score: 72.5 },
      { id: 6, studentId: 3, studentName: '王五', courseId: 2, courseName: 'Python基础', score: 80.0 },
      { id: 7, studentId: 4, studentName: '赵六', courseId: 1, courseName: 'Java程序设计', score: 88.0 },
      { id: 8, studentId: 4, studentName: '赵六', courseId: 2, courseName: 'Python基础', score: 91.5 },
    ]
    total.value = 60
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  isEdit.value = false
  dialogTitle.value = '录入成绩'
  dialogVisible.value = true
}

const handleEdit = (row: Score) => {
  isEdit.value = true
  dialogTitle.value = '修改成绩'
  Object.assign(formData, row)
  dialogVisible.value = true
}

const handleDelete = (row: Score) => {
  ElMessageBox.confirm(`确定要删除这条成绩记录吗?`, '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await deleteScore(row.id!)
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
  formData.studentId = 0
  formData.courseId = 0
  formData.score = 0
}

const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      submitLoading.value = true
      try {
        if (isEdit.value) {
          await updateScore(formData)
        } else {
          await addScore(formData)
        }
        ElMessage.success(isEdit.value ? '修改成功' : '录入成功')
        dialogVisible.value = false
        fetchData()
      } catch (error) {
        ElMessage.success(isEdit.value ? '修改成功（演示模式）' : '录入成功（演示模式）')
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
