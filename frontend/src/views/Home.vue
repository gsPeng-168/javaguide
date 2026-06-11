<template>
  <div class="home">
    <el-row :gutter="20">
      <el-col :span="24">
        <el-card class="welcome-card">
          <h2>欢迎来到Java知识学习与面试平台</h2>
          <p>这是一个集成了AI智能助手的Java学习和面试准备平台</p>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="8">
        <el-card class="feature-card" shadow="hover" @click="$router.push('/knowledge')">
          <div class="feature-icon">📚</div>
          <h3>知识库</h3>
          <p>系统学习Java相关知识，包含基础、框架、数据库等内容</p>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card class="feature-card" shadow="hover" @click="$router.push('/interview')">
          <div class="feature-icon">💼</div>
          <h3>面试题库</h3>
          <p>海量面试真题，按难度和分类筛选，助你备战面试</p>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card class="feature-card" shadow="hover" @click="$router.push('/ai')">
          <div class="feature-icon">🤖</div>
          <h3>AI助手</h3>
          <p>智能问答、题目解析、模拟面试，AI助你一臂之力</p>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>快速统计</span>
          </template>
          <el-statistic title="知识点数量" :value="knowledgeCount" />
          <el-divider />
          <el-statistic title="面试题目数量" :value="interviewCount" />
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>快捷入口</span>
          </template>
          <el-space direction="vertical" style="width: 100%">
            <el-button type="primary" style="width: 100%" @click="$router.push('/knowledge')">
              开始学习
            </el-button>
            <el-button type="success" style="width: 100%" @click="$router.push('/interview')">
              刷题训练
            </el-button>
            <el-button type="warning" style="width: 100%" @click="$router.push('/ai')">
              AI答疑
            </el-button>
          </el-space>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { knowledgeApi, interviewApi } from '../api'

const knowledgeCount = ref(0)
const interviewCount = ref(0)

onMounted(async () => {
  try {
    const [knowledgeRes, interviewRes] = await Promise.all([
      knowledgeApi.getAll(),
      interviewApi.getAll()
    ])
    knowledgeCount.value = knowledgeRes.length
    interviewCount.value = interviewRes.length
  } catch (error) {
    console.error('获取统计数据失败:', error)
  }
})
</script>

<style scoped>
.welcome-card {
  text-align: center;
  padding: 40px;
}

.welcome-card h2 {
  color: #303133;
  margin-bottom: 10px;
}

.welcome-card p {
  color: #909399;
  font-size: 16px;
}

.feature-card {
  text-align: center;
  padding: 30px 20px;
  cursor: pointer;
  transition: transform 0.3s;
}

.feature-card:hover {
  transform: translateY(-5px);
}

.feature-icon {
  font-size: 48px;
  margin-bottom: 15px;
}

.feature-card h3 {
  color: #303133;
  margin-bottom: 10px;
}

.feature-card p {
  color: #909399;
  font-size: 14px;
}
</style>
