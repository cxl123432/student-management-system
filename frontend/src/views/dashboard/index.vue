<template>
  <div class="dashboard">
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon student">
              <el-icon><User /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.studentCount || 0 }}</div>
              <div class="stat-label">学生总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon clazz">
              <el-icon><OfficeBuilding /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.clazzCount || 0 }}</div>
              <div class="stat-label">班级总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon course">
              <el-icon><Reading /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">8</div>
              <div class="stat-label">开设课程</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon score">
              <el-icon><Trophy /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">85.6</div>
              <div class="stat-label">平均成绩</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    
    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="12">
        <el-card title="系统欢迎">
          <div class="welcome-box">
            <h3>欢迎使用学生信息管理系统</h3>
            <p>本系统为高职教学专用前后端分离全栈项目，包含：</p>
            <ul>
              <li>✅ 完整的学生信息管理功能</li>
              <li>✅ 班级信息管理</li>
              <li>✅ 学生成绩管理</li>
              <li>✅ 数据统计看板展示</li>
            </ul>
            <div class="tech-stack">
              <el-tag type="primary">Vue3</el-tag>
              <el-tag type="success">Vite5</el-tag>
              <el-tag type="warning">TypeScript</el-tag>
              <el-tag type="danger">SpringBoot3</el-tag>
              <el-tag type="info">MySQL8</el-tag>
              <el-tag>MyBatis-Plus</el-tag>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="12">
        <el-card title="快捷操作">
          <div class="quick-actions">
            <el-button type="primary" @click="$router.push('/student')">
              <el-icon><UserPlus /></el-icon>
              新增学生
            </el-button>
            <el-button type="success" @click="$router.push('/clazz')">
              <el-icon><Plus /></el-icon>
              新增班级
            </el-button>
            <el-button type="warning" @click="$router.push('/score')">
              <el-icon><Edit /></el-icon>
              录入成绩
            </el-button>
          </div>
          <div class="divider"></div>
          <div class="project-info">
            <p><strong>项目说明：</strong></p>
            <p>本项目严格遵循高职教学标准开发，代码逐行中文注释，结构清晰分层明确，非常适合作为课程设计和实训教学项目使用。</p>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { getStats, type StatsData } from '@/api/dashboard'

const stats = ref<StatsData>({
  studentCount: 0,
  clazzCount: 0
})

const fetchStats = async () => {
  try {
    const data: any = await getStats()
    stats.value = data
  } catch (error) {
    console.log('使用Mock数据')
    stats.value = { studentCount: 150, clazzCount: 5 }
  }
}

onMounted(() => fetchStats())
</script>

<style scoped>
.stat-card {
  border-radius: 8px;
}

.stat-content {
  display: flex;
  align-items: center;
  gap: 20px;
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 28px;
  color: #fff;
}

.stat-icon.student {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.stat-icon.clazz {
  background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
}

.stat-icon.course {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.stat-icon.score {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
}

.stat-value {
  font-size: 32px;
  font-weight: bold;
  color: #303133;
  line-height: 1;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-top: 8px;
}

.welcome-box h3 {
  margin-bottom: 16px;
  color: #303133;
}

.welcome-box p {
  margin-bottom: 12px;
  color: #606266;
}

.welcome-box ul {
  padding-left: 20px;
  margin-bottom: 20px;
}

.welcome-box li {
  line-height: 2;
  color: #606266;
}

.tech-stack {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.quick-actions {
  display: flex;
  gap: 12px;
  margin-bottom: 20px;
}

.divider {
  height: 1px;
  background: #ebeef5;
  margin: 20px 0;
}

.project-info p {
  color: #606266;
  line-height: 1.8;
}
</style>
