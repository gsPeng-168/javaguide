<template>
  <div class="knowledge">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>📚 知识库</span>
          <el-button type="primary" @click="showAddDialog">添加知识点</el-button>
        </div>
      </template>

      <el-form :inline="true" :model="searchForm" style="margin-bottom: 20px">
        <el-form-item label="搜索">
          <el-input v-model="searchForm.keyword" placeholder="搜索知识点" clearable @keyup.enter="searchKnowledge" />
        </el-form-item>
        <el-form-item label="分类">
          <el-select v-model="searchForm.category" placeholder="选择分类" clearable>
            <el-option label="全部" value="" />
            <el-option label="Java基础" value="Java基础" />
            <el-option label="Spring" value="Spring" />
            <el-option label="数据库" value="数据库" />
            <el-option label="并发编程" value="并发编程" />
            <el-option label="设计模式" value="设计模式" />
            <el-option label="JVM" value="JVM" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="searchKnowledge">搜索</el-button>
          <el-button @click="resetSearch">重置</el-button>
        </el-form-item>
      </el-form>

      <el-row :gutter="20">
        <el-col :span="24" v-for="item in knowledgeList" :key="item.id" style="margin-bottom: 15px">
          <el-card shadow="hover">
            <div class="knowledge-item">
              <div class="knowledge-header">
                <h3>{{ item.title }}</h3>
                <div class="knowledge-tags">
                  <el-tag size="small" type="info">{{ item.category }}</el-tag>
                  <el-tag v-for="tag in item.tags?.split(',')" :key="tag" size="small" style="margin-left: 5px">
                    {{ tag }}
                  </el-tag>
                </div>
              </div>
              <p class="knowledge-content">{{ item.content }}</p>
              <div class="knowledge-actions">
                <el-button size="small" @click="viewDetail(item)">查看详情</el-button>
                <el-button size="small" type="danger" @click="deleteKnowledge(item.id)">删除</el-button>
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

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑知识点' : '添加知识点'" width="600px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="标题">
          <el-input v-model="form.title" placeholder="请输入标题" />
        </el-form-item>
        <el-form-item label="分类">
          <el-select v-model="form.category" placeholder="请选择分类">
            <el-option label="Java基础" value="Java基础" />
            <el-option label="Spring" value="Spring" />
            <el-option label="数据库" value="数据库" />
            <el-option label="并发编程" value="并发编程" />
            <el-option label="设计模式" value="设计模式" />
            <el-option label="JVM" value="JVM" />
          </el-select>
        </el-form-item>
        <el-form-item label="标签">
          <el-input v-model="form.tags" placeholder="多个标签用逗号分隔" />
        </el-form-item>
        <el-form-item label="内容">
          <el-input v-model="form.content" type="textarea" :rows="8" placeholder="请输入内容" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveKnowledge">保存</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="detailVisible" title="知识点详情" width="700px">
      <div v-if="currentKnowledge">
        <h2>{{ currentKnowledge.title }}</h2>
        <div style="margin: 10px 0">
          <el-tag type="info">{{ currentKnowledge.category }}</el-tag>
          <el-tag v-for="tag in currentKnowledge.tags?.split(',')" :key="tag" style="margin-left: 5px">
            {{ tag }}
          </el-tag>
        </div>
        <div style="white-space: pre-wrap; line-height: 1.8">{{ currentKnowledge.content }}</div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { knowledgeApi } from '../api'

const knowledgeList = ref([])
const currentPage = ref(1)
const pageSize = ref(10)
const totalElements = ref(0)
const totalPages = ref(0)
const searchForm = ref({
  keyword: '',
  category: ''
})
const dialogVisible = ref(false)
const detailVisible = ref(false)
const isEdit = ref(false)
const currentKnowledge = ref(null)
const form = ref({
  id: null,
  title: '',
  category: '',
  tags: '',
  content: ''
})

const loadKnowledge = async () => {
  try {
    const res = await knowledgeApi.getPaged(currentPage.value - 1, pageSize.value)
    knowledgeList.value = res.content
    totalElements.value = res.totalElements
    totalPages.value = res.totalPages
  } catch (error) {
    ElMessage.error('加载失败')
  }
}

const searchKnowledge = async () => {
  try {
    let res
    const page = currentPage.value - 1
    const size = pageSize.value
    
    if (searchForm.value.keyword) {
      res = await knowledgeApi.searchPaged(searchForm.value.keyword, page, size)
    } else if (searchForm.value.category) {
      res = await knowledgeApi.getByCategoryPaged(searchForm.value.category, page, size)
    } else {
      res = await knowledgeApi.getPaged(page, size)
    }
    knowledgeList.value = res.content
    totalElements.value = res.totalElements
    totalPages.value = res.totalPages
  } catch (error) {
    ElMessage.error('搜索失败')
  }
}

const resetSearch = () => {
  searchForm.value = { keyword: '', category: '' }
  currentPage.value = 1
  loadKnowledge()
}

const handlePageChange = (page) => {
  currentPage.value = page
  if (searchForm.value.keyword || searchForm.value.category) {
    searchKnowledge()
  } else {
    loadKnowledge()
  }
}

const handleSizeChange = (size) => {
  pageSize.value = size
  currentPage.value = 1
  if (searchForm.value.keyword || searchForm.value.category) {
    searchKnowledge()
  } else {
    loadKnowledge()
  }
}

const showAddDialog = () => {
  isEdit.value = false
  form.value = { id: null, title: '', category: '', tags: '', content: '' }
  dialogVisible.value = true
}

const saveKnowledge = async () => {
  try {
    if (isEdit.value) {
      await knowledgeApi.update(form.value.id, form.value)
      ElMessage.success('更新成功')
    } else {
      await knowledgeApi.create(form.value)
      ElMessage.success('添加成功')
    }
    dialogVisible.value = false
    if (searchForm.value.keyword || searchForm.value.category) {
      searchKnowledge()
    } else {
      loadKnowledge()
    }
  } catch (error) {
    ElMessage.error('保存失败')
  }
}

const deleteKnowledge = async (id) => {
  try {
    await ElMessageBox.confirm('确定要删除吗？', '提示')
    await knowledgeApi.delete(id)
    ElMessage.success('删除成功')
    if (searchForm.value.keyword || searchForm.value.category) {
      searchKnowledge()
    } else {
      loadKnowledge()
    }
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}

const viewDetail = (item) => {
  currentKnowledge.value = item
  detailVisible.value = true
}

onMounted(() => {
  loadKnowledge()
})
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.knowledge-item {
  padding: 10px 0;
}

.knowledge-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}

.knowledge-header h3 {
  margin: 0;
  color: #303133;
}

.knowledge-content {
  color: #606266;
  line-height: 1.6;
  margin-bottom: 10px;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.knowledge-actions {
  text-align: right;
}
</style>