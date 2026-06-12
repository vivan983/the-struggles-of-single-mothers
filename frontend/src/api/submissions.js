import axios from './axios'

export const submissionsApi = {
  submitStory: (data) => {
    if (data instanceof FormData) {
      return axios.post('/public/submissions', data, {
        headers: { 'Content-Type': 'multipart/form-data' }
      })
    }
    return axios.post('/public/submissions', data)
  },

  trackStory: (storyId) => {
    return axios.get(`/public/submissions/track/${storyId}`)
  },

  getAuthorNotifications: (email, params) => {
    return axios.get(`/public/notifications/${email}`, { params })
  }
}
