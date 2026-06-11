import { defineStore } from 'pinia'
import { ref } from 'vue'
import { knowledgeApi } from '../api'

export const useKnowledgeStore = defineStore('knowledge', () => {
  const knowledgeList = ref([])
  const currentPage = ref(1)
  const pageSize = ref(10)
  const totalElements = ref(0)
  const totalPages = ref(0)
  const searchKeyword = ref('')
  const searchCategory = ref('')
  const loading = ref(false)

  const loadKnowledge = async () => {
    loading.value = true
    try {
      const res = await knowledgeApi.getPaged(currentPage.value - 1, pageSize.value)
      knowledgeList.value = res.content
      totalElements.value = res.totalElements
      totalPages.value = res.totalPages
    } catch (error) {
      throw error
    } finally {
      loading.value = false
    }
  }

  const searchKnowledge = async () => {
    loading.value = true
    try {
      let res
      const page = currentPage.value - 1
      const size = pageSize.value
      
      if (searchKeyword.value) {
        res = await knowledgeApi.searchPaged(searchKeyword.value, page, size)
      } else if (searchCategory.value) {
        res = await knowledgeApi.getByCategoryPaged(searchCategory.value, page, size)
      } else {
        res = await knowledgeApi.getPaged(page, size)
      }
      knowledgeList.value = res.content
      totalElements.value = res.totalElements
      totalPages.value = res.totalPages
    } catch (error) {
      throw error
    } finally {
      loading.value = false
    }
  }

  const setPage = (page) => {
    currentPage.value = page
  }

  const setPageSize = (size) => {
    pageSize.value = size
    currentPage.value = 1
  }

  const setSearchKeyword = (keyword) => {
    searchKeyword.value = keyword
  }

  const setSearchCategory = (category) => {
    searchCategory.value = category
  }

  const resetSearch = () => {
    searchKeyword.value = ''
    searchCategory.value = ''
    currentPage.value = 1
  }

  return {
    knowledgeList,
    currentPage,
    pageSize,
    totalElements,
    totalPages,
    searchKeyword,
    searchCategory,
    loading,
    loadKnowledge,
    searchKnowledge,
    setPage,
    setPageSize,
    setSearchKeyword,
    setSearchCategory,
    resetSearch
  }
})