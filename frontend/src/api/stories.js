import axios from './axios'

export const storiesApi = {
  getStories: (params) => axios.get('/public/stories', { params }),
  getStoryBySlug: (slug) => axios.get(`/public/stories/${slug}`),
  getFeaturedStories: () => axios.get('/public/stories/featured'),
  getSuccessStories: () => axios.get('/public/success-stories'),
  getAdjacentStories: (slug) => axios.get(`/public/stories/${slug}/adjacent`),
  getRelatedStories: (slug, limit = 6) => axios.get(`/public/stories/${slug}/related`, { params: { limit } }),
}
