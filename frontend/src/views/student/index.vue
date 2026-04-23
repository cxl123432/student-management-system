<template>
  <div class="page-container">
    <div class="page-header">
      <h3>学生信息管理</h3>
      <el-button type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>
        新增学生
      </el-button>
    </div>
    
    <div class="search-bar">
      <el-input
        v-model="searchForm.name"
        placeholder="请输入学生姓名"
        prefix-icon="Search"
        clearable
        style="width: 200px"
      />
      <el-input
        v-model="searchForm.sno"
        placeholder="请输入学号"
        prefix-icon="Document"
        clearable
        style="width: 200px"
      />
      <el-button type="primary" @click="fetchData">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>
    
    <el-table
      :data="tableData"
      v-loading="loading"
      border
      stripe
      style="width: 100%"
    >
      <el-table-column prop="sno" label="学号" width="120" align="center" />
      <el-table-column prop="name" label="姓名" width="100" align="center" />
      <el-table-column prop="gender" label="性别" width="80" align="center" />
      <el-table-column prop="age" label="年龄" width="80" align="center" />
      <el-table-column prop="phone" label="电话" width="140" align="center" />
      <el-table-column prop="clazzName" label="班级" width="140" align="center" />
      <el-table-column label="操作" width="220" align="center" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="handleEdit(row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <div class="pagination-bar">
      <el-pagination
        v-model:current-page="searchForm.pageNum"
        v-model:page-size="searchForm.pageSize"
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
      width="600px"
      @close="handleDialogClose"
    >
      <el-form
        ref="formRef"
        :model="formData"
        :rules="rules"
        label-width="80px"
      >
        <el-form-item label="学号" prop="sno">
          <el-input v-model="formData.sno" placeholder="请输入学号" />
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input v-model="formData.name" placeholder="请输入姓名" />
        </el-form-item>
        <el-form-item label="性别" prop="gender">
          <el-radio-group v-model="formData.gender">
            <el-radio label="男">男</el-radio>
            <el-radio label="女">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="年龄" prop="age">
          <el-input-number v-model="formData.age" :min="1" :max="100" />
        </el-form-item>
        <el-form-item label="电话" prop="phone">
          <el-input v-model="formData.phone" placeholder="请输入联系电话" />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="formData.email" placeholder="请输入邮箱" />
        </el-form-item>
        <el-form-item label="班级" prop="clazzId">
          <el-select v-model="formData.clazzId" placeholder="请选择班级" style="width: 100%">
            <el-option
              v-for="item in clazzList"
              :key="item.id"
              :label="item.name"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="地址" prop="address">
          <el-input v-model="formData.address" type="textarea" :rows="2" placeholder="请输入家庭住址" />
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
import { getStudentList, addStudent, updateStudent, deleteStudent, type Student } from '@/api/student'
import { getClazzList, type Clazz } from '@/api/clazz'

const loading = ref(false)
const submitLoading = ref(false)
const dialogVisible = ref(false)
const dialogTitle = ref('')
const isEdit = ref(false)
const formRef = ref<FormInstance>()
const tableData = ref<Student[]>([])
const clazzList = ref<Clazz[]>([])
const total = ref(0)

const searchForm = reactive({
  pageNum: 1,
  pageSize: 10,
  name: '',
  sno: ''
})

const formData = reactive<Student>({
  sno: '',
  name: '',
  gender: '男',
  age: 18,
  phone: '',
  email: '',
  clazzId: undefined,
  address: ''
})

const localStudentList = ref<Student[]>([
  { id: 1, sno: '2024001001', name: '张三', gender: '男', age: 18, phone: '13800138001', clazzName: '计算机1班' },
  { id: 2, sno: '2024001002', name: '李四', gender: '女', age: 17, phone: '13800138002', clazzName: '计算机1班' },
  { id: 3, sno: '2024001003', name: '王五', gender: '男', age: 18, phone: '13800138003', clazzName: '计算机1班' },
  { id: 4, sno: '2024001004', name: '赵六', gender: '女', age: 19, phone: '13800138004', clazzName: '计算机2班' },
  { id: 5, sno: '2024001005', name: '孙七', gender: '男', age: 18, phone: '13800138005', clazzName: '计算机2班' },
  { id: 6, sno: '2024001006', name: '周八', gender: '女', age: 17, phone: '13800138006', clazzName: '软件1班' },
  { id: 7, sno: '2024001007', name: '吴九', gender: '男', age: 18, phone: '13800138007', clazzName: '软件1班' },
  { id: 8, sno: '2024001008', name: '郑十', gender: '女', age: 19, phone: '13800138008', clazzName: '网络1班' },
])
let nextStudentId = 9

const rules: FormRules = {
  sno: [{ required: true, message: '请输入学号', trigger: 'blur' }],
  name: [{ required: true, message: '请输入姓名', trigger: 'blur' }]
}

const filterStudents = () => {
  let filtered = [...localStudentList.value]
  
  if (searchForm.name) {
    filtered = filtered.filter(s => s.name.includes(searchForm.name))
  }
  if (searchForm.sno) {
    filtered = filtered.filter(s => s.sno.includes(searchForm.sno))
  }
  
  total.value = filtered.length
  const start = (searchForm.pageNum - 1) * searchForm.pageSize
  tableData.value = filtered.slice(start, start + searchForm.pageSize)
}

const fetchData = async () => {
  loading.value = true
  try {
    const res: any = await getStudentList(searchForm)
    tableData.value = res.records
    total.value = res.total
  } catch (error) {
    console.log('使用本地数据')
    filterStudents()
  } finally {
    loading.value = false
  }
}

const fetchClazzList = async () => {
  try {
    const res: any = await getClazzList()
    clazzList.value = res
  } catch (error) {
    console.log('使用Mock班级数据')
    clazzList.value = [
      { id: 1, name: '计算机1班' },
      { id: 2, name: '计算机2班' },
      { id: 3, name: '软件1班' },
      { id: 4, name: '网络1班' },
      { id: 5, name: '大数据1班' },
    ]
  }
}

const handleReset = () => {
  searchForm.name = ''
  searchForm.sno = ''
  searchForm.pageNum = 1
  fetchData()
}

const handleAdd = () => {
  isEdit.value = false
  dialogTitle.value = '新增学生'
  dialogVisible.value = true
}

const handleEdit = (row: Student) => {
  isEdit.value = true
  dialogTitle.value = '编辑学生'
  Object.assign(formData, row)
  const matchedClazz = clazzList.value.find(c => c.name === row.clazzName)
  if (matchedClazz) {
    formData.clazzId = matchedClazz.id
  }
  dialogVisible.value = true
}

const handleDelete = (row: Student) => {
  ElMessageBox.confirm(`确定要删除学生【${row.name}】吗?`, '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await deleteStudent(row.id!)
    } catch (error) {
      console.log('删除本地数据')
      localStudentList.value = localStudentList.value.filter(s => s.id !== row.id)
    }
    ElMessage.success('删除成功')
    fetchData()
  }).catch(() => {})
}

const handleDialogClose = () => {
  formRef.value?.resetFields()
  formData.id = undefined
  formData.sno = ''
  formData.name = ''
  formData.gender = '男'
  formData.age = 18
  formData.phone = ''
  formData.email = ''
  formData.clazzId = undefined
  formData.address = ''
}

const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      submitLoading.value = true
      try {
        if (isEdit.value) {
          await updateStudent(formData)
        } else {
          await addStudent(formData)
        }
        ElMessage.success(isEdit.value ? '修改成功' : '新增成功')
        dialogVisible.value = false
        fetchData()
      } catch (error) {
        const clazzName = clazzList.value.find(c => c.id === formData.clazzId)?.name || '未分配'
        if (isEdit.value) {
          const index = localStudentList.value.findIndex(s => s.id === formData.id)
          if (index > -1) {
            localStudentList.value[index] = { ...formData, clazzName }
          }
        } else {
          localStudentList.value.push({
            ...formData,
            id: nextStudentId++,
            clazzName
          })
        }
        ElMessage.success(isEdit.value ? '修改成功' : '新增成功')
        dialogVisible.value = false
        fetchData()
      } finally {
        submitLoading.value = false
      }
    }
  })
}

onMounted(() => {
  fetchData()
  fetchClazzList()
})
</script>
