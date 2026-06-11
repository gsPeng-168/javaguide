<template>
  <div class="ai-assistant">
    <el-row :gutter="20">
      <el-col :span="8">
        <el-card>
          <template #header>
            <span>功能选择</span>
          </template>
          <el-menu :default-active="activeTab" @select="handleTabSelect">
            <el-menu-item index="chat">
              <el-icon><ChatDotRound /></el-icon>
              <span>智能对话</span>
            </el-menu-item>
            <el-menu-item index="explain">
              <el-icon><Reading /></el-icon>
              <span>知识讲解</span>
            </el-menu-item>
            <el-menu-item index="mock">
              <el-icon><DocumentCopy /></el-icon>
              <span>模拟面试</span>
            </el-menu-item>
          </el-menu>
        </el-card>
      </el-col>

      <el-col :span="16">
        <el-card class="chat-card">
          <template #header>
            <span>{{ tabTitle }}</span>
          </template>

          <div v-if="activeTab === 'chat'" class="chat-container">
            <div class="chat-messages" ref="chatMessagesRef">
              <div v-for="(msg, index) in chatMessages" :key="index" :class="['message', msg.role]">
                <div class="message-avatar">{{ msg.role === 'user' ? '👤' : '🤖' }}</div>
                <div class="message-content">
                  <div class="message-text" style="white-space: pre-wrap">{{ msg.content }}</div>
                </div>
              </div>
            </div>
            <div class="chat-input">
              <el-input
                v-model="chatInput"
                type="textarea"
                :rows="3"
                placeholder="输入你的问题..."
                @keydown.enter.ctrl="sendChat"
              />
              <el-button type="primary" style="margin-top: 10px" @click="sendChat" :loading="chatLoading">
                发送 (Ctrl+Enter)
              </el-button>
            </div>
          </div>

          <div v-else-if="activeTab === 'explain'" class="explain-container">
            <el-form :model="explainForm" label-width="80px">
              <el-form-item label="主题">
                <el-input v-model="explainForm.topic" placeholder="输入想了解的知识主题" />
              </el-form-item>
              <el-form-item>
                <el-button type="primary" @click="getExplanation" :loading="explainLoading">
                  开始讲解
                </el-button>
              </el-form-item>
            </el-form>
            <div v-if="explanation" class="result-box">
              <h4>讲解内容：</h4>
              <div style="white-space: pre-wrap; line-height: 1.8">{{ explanation }}</div>
            </div>
          </div>

          <div v-else-if="activeTab === 'mock'" class="mock-container">
            <el-form :model="mockForm" label-width="80px">
              <el-form-item label="分类">
                <el-select v-model="mockForm.category" placeholder="请选择分类">
                  <el-option label="Java基础" value="Java基础" />
                  <el-option label="Spring" value="Spring" />
                  <el-option label="数据库" value="数据库" />
                </el-select>
              </el-form-item>
              <el-form-item label="难度">
                <el-select v-model="mockForm.difficulty" placeholder="请选择难度">
                  <el-option label="简单" value="简单" />
                  <el-option label="中等" value="中等" />
                  <el-option label="困难" value="困难" />
                </el-select>
              </el-form-item>
              <el-form-item>
                <el-button type="primary" @click="startMock" :loading="mockLoading">
                  开始面试
                </el-button>
              </el-form-item>
            </el-form>
            <div v-if="mockResult" class="result-box">
              <h4>模拟面试题目：</h4>
              <div style="white-space: pre-wrap; line-height: 1.8">{{ mockResult }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, nextTick } from 'vue'
import { ElMessage } from 'element-plus'
import { aiApi } from '../api'

const activeTab = ref('chat')
const tabTitle = ref('智能对话')
const chatMessages = ref([])
const chatInput = ref('')
const chatLoading = ref(false)
const chatMessagesRef = ref(null)

const explainForm = ref({ topic: '' })
const explainLoading = ref(false)
const explanation = ref('')

const mockForm = ref({ category: '', difficulty: '' })
const mockLoading = ref(false)
const mockResult = ref('')

const tabTitles = {
  chat: '智能对话',
  explain: '知识讲解',
  mock: '模拟面试'
}

const handleTabSelect = (tab) => {
  activeTab.value = tab
  tabTitle.value = tabTitles[tab]
}

const sendChat = async () => {
  if (!chatInput.value.trim()) return

  const userMessage = { role: 'user', content: chatInput.value }
  chatMessages.value.push(userMessage)
  const input = chatInput.value
  chatInput.value = ''

  await scrollToBottom()

  chatLoading.value = true
  try {
    const res = await aiApi.chat(input)
    chatMessages.value.push({ role: 'assistant', content: res })
  } catch (error) {
    ElMessage.error('发送失败')
  } finally {
    chatLoading.value = false
    await scrollToBottom()
  }
}

const scrollToBottom = async () => {
  await nextTick()
  if (chatMessagesRef.value) {
    chatMessagesRef.value.scrollTop = chatMessagesRef.value.scrollHeight
  }
}

const getExplanation = async () => {
  if (!explainForm.value.topic.trim()) {
    ElMessage.warning('请输入主题')
    return
  }
  explainLoading.value = true
  try {
    const res = await aiApi.explainKnowledge(explainForm.value.topic)
    explanation.value = res
  } catch (error) {
    ElMessage.error('获取讲解失败')
  } finally {
    explainLoading.value = false
  }
}

const startMock = async () => {
  if (!mockForm.value.category || !mockForm.value.difficulty) {
    ElMessage.warning('请选择分类和难度')
    return
  }
  mockLoading.value = true
  try {
    const res = await aiApi.mockInterview(mockForm.value.category, mockForm.value.difficulty)
    mockResult.value = res
  } catch (error) {
    ElMessage.error('获取面试题失败')
  } finally {
    mockLoading.value = false
  }
}
</script>

<style scoped>
.chat-container {
  height: 600px;
  display: flex;
  flex-direction: column;
}

.chat-messages {
  flex: 1;
  overflow-y: auto;
  padding: 20px;
  background: #f5f7fa;
  border-radius: 4px;
  margin-bottom: 15px;
}

.message {
  display: flex;
  margin-bottom: 15px;
}

.message.user {
  flex-direction: row-reverse;
}

.message-avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  background: #409eff;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 20px;
  flex-shrink: 0;
}

.message.user .message-avatar {
  background: #67c23a;
}

.message-content {
  max-width: 70%;
  margin: 0 10px;
}

.message-text {
  background: white;
  padding: 12px 16px;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

.message.user .message-text {
  background: #ecf5ff;
}

.chat-input {
  padding: 10px 0;
}

.result-box {
  background: #f5f7fa;
  padding: 20px;
  border-radius: 4px;
  margin-top: 20px;
}

.result-box h4 {
  margin: 0 0 15px 0;
  color: #409eff;
}
</style>
