import { defineStore } from 'pinia'
import { ref } from 'vue'
import { storiesApi } from '@/api/stories'

export const useStoriesStore = defineStore('stories', () => {
  const stories = ref([])
  const currentStory = ref(null)
  const featuredStories = ref([])
  const successStories = ref([])
  const loading = ref(false)
  const pagination = ref({ page: 0, totalPages: 0, totalElements: 0 })

  async function fetchStories(params = {}) {
    loading.value = true
    try {
      const response = await storiesApi.getStories(params)
      stories.value = response.data.content
      pagination.value = {
        page: response.data.page,
        totalPages: response.data.totalPages,
        totalElements: response.data.totalElements
      }
    } finally {
      loading.value = false
    }
  }

  async function fetchStoryBySlug(slug) {
    loading.value = true
    try {
      const response = await storiesApi.getStoryBySlug(slug)
      currentStory.value = response.data
      return response.data
    } finally {
      loading.value = false
    }
  }

  async function fetchFeaturedStories() {
    const response = await storiesApi.getFeaturedStories()
    featuredStories.value = response.data
  }

  async function fetchSuccessStories() {
    const response = await storiesApi.getSuccessStories()
    successStories.value = response.data
  }

  return { stories, currentStory, featuredStories, successStories, loading, pagination,
    fetchStories, fetchStoryBySlug, fetchFeaturedStories, fetchSuccessStories }
})
