<template>
  <div class="interview">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>💼 面试题库</span>
          <el-button type="primary" @click="showAddDialog">添加题目</el-button>
        </div>
      </template>

      <el-form :inline="true" :model="searchForm" style="margin-bottom: 20px">
        <el-form-item label="搜索">
          <el-input v-model="searchForm.keyword" placeholder="搜索题目" clearable />
        </el-form-item>
        <el-form-item label="分类">
          <el-select v-model="searchForm.category" placeholder="选择分类" clearable>
            <el-option label="全部" value="" />
            <el-option label="Java基础" value="Java基础" />
            <el-option label="Spring" value="Spring" />
            <el-option label="数据库" value="数据库" />
            <el-option label="并发编程" value="并发编程" />
            <el-option label="JVM" value="JVM" />
            <el-option label="设计模式" value="设计模式" />
            <el-option label="其他" value="其他" />
          </el-select>
        </el-form-item>
        <el-form-item label="难度">
          <el-select v-model="searchForm.difficulty" placeholder="选择难度" clearable>
            <el-option label="全部" value="" />
            <el-option label="简单" value="简单" />
            <el-option label="中等" value="中等" />
            <el-option label="困难" value="困难" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="searchInterview">搜索</el-button>
          <el-button @click="resetSearch">重置</el-button>
        </el-form-item>
      </el-form>

      <el-row :gutter="20">
        <el-col :span="24" v-for="item in interviewList" :key="item.id" style="margin-bottom: 15px">
          <el-card shadow="hover">
            <div class="interview-item">
              <div class="interview-header">
                <h3>{{ item.question }}</h3>
                <div class="interview-tags">
                  <el-tag v-if="item.difficulty === '简单'" size="small" type="success">{{ item.difficulty }}</el-tag>
                  <el-tag v-else-if="item.difficulty === '中等'" size="small" type="warning">{{ item.difficulty }}</el-tag>
                  <el-tag v-else size="small" type="danger">{{ item.difficulty }}</el-tag>
                  <el-tag size="small" type="info" style="margin-left: 5px">{{ item.category }}</el-tag>
                  <el-tag v-if="item.companyName" size="small" style="margin-left: 5px">{{ item.companyName }}</el-tag>
                </div>
              </div>
              <div class="interview-answer" v-if="item.showAnswer">
                <el-divider />
                <h4>参考答案：</h4>
                <p style="white-space: pre-wrap; line-height: 1.8">{{ item.answer }}</p>
              </div>
              <div class="interview-actions">
                <el-button size="small" @click="toggleAnswer(item)">
                  {{ item.showAnswer ? '隐藏答案' : '查看答案' }}
                </el-button>
                <el-button size="small" type="primary" @click="getAiAnswer(item)">
                  AI解析
                </el-button>
                <el-button size="small" type="danger" @click="deleteInterview(item.id)">
                  删除
                </el-button>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>

      <el-pagination
        v-model:current-page="currentPage"
        v-model:page-size="pageSize"
        :page-sizes="[5, 10, 20, 50]"
        :total="totalElements"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="handleSizeChange"
        @current-change="handlePageChange"
        style="margin-top: 20px; justify-content: center"
      />
    </el-card>

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑题目' : '添加题目'" width="600px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="题目">
          <el-input v-model="form.question" type="textarea" :rows="3" placeholder="请输入题目" />
        </el-form-item>
        <el-form-item label="分类">
          <el-select v-model="form.category" placeholder="请选择分类">
            <el-option label="Java基础" value="Java基础" />
            <el-option label="Spring" value="Spring" />
            <el-option label="数据库" value="数据库" />
            <el-option label="并发编程" value="并发编程" />
            <el-option label="JVM" value="JVM" />
            <el-option label="设计模式" value="设计模式" />
            <el-option label="其他" value="其他" />
          </el-select>
        </el-form-item>
        <el-form-item label="难度">
          <el-select v-model="form.difficulty" placeholder="请选择难度">
            <el-option label="简单" value="简单" />
            <el-option label="中等" value="中等" />
            <el-option label="困难" value="困难" />
          </el-select>
        </el-form-item>
        <el-form-item label="公司">
          <el-input v-model="form.companyName" placeholder="相关公司（可选）" />
        </el-form-item>
        <el-form-item label="标签">
          <el-input v-model="form.tags" placeholder="多个标签用逗号分隔" />
        </el-form-item>
        <el-form-item label="答案">
          <el-input v-model="form.answer" type="textarea" :rows="6" placeholder="请输入答案" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveInterview">保存</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="aiDialogVisible" title="AI解析" width="700px">
      <div v-loading="aiLoading">
        <div v-if="aiAnswer" style="white-space: pre-wrap; line-height: 1.8">{{ aiAnswer }}</div>
        <div v-else>正在获取AI解析...</div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { interviewApi, aiApi } from '../api'

const interviewList = ref([])
const currentPage = ref(1)
const pageSize = ref(10)
const totalElements = ref(0)
const totalPages = ref(0)
const searchForm = ref({
  keyword: '',
  category: '',
  difficulty: ''
})
const dialogVisible = ref(false)
const aiDialogVisible = ref(false)
const isEdit = ref(false)
const aiLoading = ref(false)
const aiAnswer = ref('')
const form = ref({
  id: null,
  question: '',
  category: '',
  difficulty: '',
  companyName: '',
  tags: '',
  answer: ''
})

const loadInterview = async () => {
  try {
    const res = await interviewApi.getPaged(currentPage.value - 1, pageSize.value)
    interviewList.value = res.content.map(item => ({ ...item, showAnswer: false }))
    totalElements.value = res.totalElements
    totalPages.value = res.totalPages
  } catch (error) {
    ElMessage.error('加载失败')
  }
}

const searchInterview = async () => {
  try {
    let res
    const page = currentPage.value - 1
    const size = pageSize.value
    
    if (searchForm.value.keyword) {
      res = await interviewApi.searchPaged(searchForm.value.keyword, page, size)
    } else if (searchForm.value.category) {
      res = await interviewApi.getByCategoryPaged(searchForm.value.category, page, size)
    } else if (searchForm.value.difficulty) {
      res = await interviewApi.getByDifficultyPaged(searchForm.value.difficulty, page, size)
    } else {
      res = await interviewApi.getPaged(page, size)
    }
    interviewList.value = res.content.map(item => ({ ...item, showAnswer: false }))
    totalElements.value = res.totalElements
    totalPages.value = res.totalPages
  } catch (error) {
    ElMessage.error('搜索失败')
  }
}

const resetSearch = () => {
  searchForm.value = { keyword: '', category: '', difficulty: '' }
  currentPage.value = 1
  loadInterview()
}

const handlePageChange = (page) => {
  currentPage.value = page
  if (searchForm.value.keyword || searchForm.value.category || searchForm.value.difficulty) {
    searchInterview()
  } else {
    loadInterview()
  }
}

const handleSizeChange = (size) => {
  pageSize.value = size
  currentPage.value = 1
  if (searchForm.value.keyword || searchForm.value.category || searchForm.value.difficulty) {
    searchInterview()
  } else {
    loadInterview()
  }
}

const showAddDialog = () => {
  isEdit.value = false
  form.value = { id: null, question: '', category: '', difficulty: '', companyName: '', tags: '', answer: '' }
  dialogVisible.value = true
}

const saveInterview = async () => {
  try {
    if (isEdit.value) {
      await interviewApi.update(form.value.id, form.value)
      ElMessage.success('更新成功')
    } else {
      await interviewApi.create(form.value)
      ElMessage.success('添加成功')
    }
    dialogVisible.value = false
    if (searchForm.value.keyword || searchForm.value.category || searchForm.value.difficulty) {
      searchInterview()
    } else {
      loadInterview()
    }
  } catch (error) {
    ElMessage.error('保存失败')
  }
}

const deleteInterview = async (id) => {
  try {
    await ElMessageBox.confirm('确定要删除吗？', '提示')
    await interviewApi.delete(id)
    ElMessage.success('删除成功')
    if (searchForm.value.keyword || searchForm.value.category || searchForm.value.difficulty) {
      searchInterview()
    } else {
      loadInterview()
    }
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}

const toggleAnswer = (item) => {
  item.showAnswer = !item.showAnswer
}

const getAiAnswer = async (item) => {
  aiDialogVisible.value = true
  aiAnswer.value = ''
  aiLoading.value = true
  try {
    const res = await aiApi.generateAnswer(item.question)
    aiAnswer.value = res
  } catch (error) {
    ElMessage.error('获取AI解析失败')
  } finally {
    aiLoading.value = false
  }
}

onMounted(() => {
  loadInterview()
})
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.interview-item {
  padding: 10px 0;
}

.interview-header {
  margin-bottom: 10px;
}

.interview-header h3 {
  margin: 0 0 10px 0;
  color: #303133;
}

.interview-answer {
  background: #f5f7fa;
  padding: 15px;
  border-radius: 4px;
  margin-bottom: 10px;
}

.interview-answer h4 {
  margin: 0 0 10px 0;
  color: #409eff;
}

.interview-actions {
  text-align: right;
}
</style>