import axios from './axios'

export const adminApi = {
  // Dashboard
  getStats: () => axios.get('/admin/dashboard'),

  // Stories (with soft delete, bulk, etc.)
  getStories: (params) => axios.get('/admin/stories', { params }),
  getStory: (id) => axios.get(`/admin/stories/${id}`),
  createStory: (data) => axios.post('/admin/stories', data),
  updateStory: (id, data) => axios.put(`/admin/stories/${id}`, data),
  deleteStory: (id) => axios.delete(`/admin/stories/${id}`),
  permanentDeleteStory: (id) => axios.delete(`/admin/stories/${id}/permanent`),
  restoreStory: (id) => axios.put(`/admin/stories/${id}/restore`),

  // Story review actions
  approveStory: (id, notes) => axios.put(`/admin/stories/${id}/approve`, null, { params: { notes } }),
  rejectStory: (id, notes) => axios.put(`/admin/stories/${id}/reject`, null, { params: { notes } }),
  publishStory: (id) => axios.put(`/admin/stories/${id}/publish`),
  unpublishStory: (id) => axios.put(`/admin/stories/${id}/unpublish`),
  featureStory: (id) => axios.put(`/admin/stories/${id}/feature`),
  successStory: (id) => axios.put(`/admin/stories/${id}/success-story`),
  pinStory: (id) => axios.put(`/admin/stories/${id}/pin`),
  archiveStory: (id) => axios.put(`/admin/stories/${id}/archive`),
  bulkStoriesAction: (data) => axios.post('/admin/stories/bulk', data),

  // Submissions
  getSubmissions: (params) => axios.get('/admin/submissions', { params }),
  getSubmissionStats: () => axios.get('/admin/submissions/stats'),
  approveSubmission: (id, notes) => axios.put(`/admin/submissions/${id}/approve`, null, { params: { notes } }),
  rejectSubmission: (id, notes) => axios.put(`/admin/submissions/${id}/reject`, null, { params: { notes } }),
  requestChanges: (id, notes) => axios.put(`/admin/submissions/${id}/request-changes`, null, { params: { notes } }),
  archiveSubmission: (id) => axios.put(`/admin/submissions/${id}/archive`),
  restoreSubmission: (id) => axios.put(`/admin/submissions/${id}/restore`),
  softDeleteSubmission: (id) => axios.delete(`/admin/submissions/${id}`),
  permanentDeleteSubmission: (id) => axios.delete(`/admin/submissions/${id}/permanent`),
  bulkSubmissionsAction: (data) => axios.post('/admin/submissions/bulk', data),

  // Images
  getImageInfo: (path) => axios.get('/images/info', { params: { path } }),
  getEntityImages: (entityType, entityId) => axios.get(`/images/entity/${entityType}/${entityId}`),
  uploadImage: (formData) => axios.post('/images/upload', formData, { headers: { 'Content-Type': 'multipart/form-data' } }),
  replaceImage: (formData) => axios.put('/images/replace', formData, { headers: { 'Content-Type': 'multipart/form-data' } }),
  deleteImage: (path) => axios.delete('/images/delete', { params: { path } }),
  downloadImage: (path) => axios.get('/images/download', { params: { path }, responseType: 'blob' }),

  // Media
  uploadMedia: (formData) => axios.post('/admin/media/upload', formData, { headers: { 'Content-Type': 'multipart/form-data' } }),
  getMedia: () => axios.get('/admin/media'),
  deleteMedia: (id) => axios.delete(`/admin/media/${id}`),

  // Podcast
  getPodcasts: (params) => axios.get('/admin/podcasts', { params }),
  createPodcast: (data) => axios.post('/admin/podcasts', data),
  updatePodcast: (id, data) => axios.put(`/admin/podcasts/${id}`, data),
  deletePodcast: (id) => axios.delete(`/admin/podcasts/${id}`),

  // Ads
  getAdStats: () => axios.get('/admin/advertisements/stats'),
  getTopCampaigns: (limit) => axios.get('/admin/advertisements/top', { params: { limit } }),
  getAds: (params) => axios.get('/admin/advertisements', { params }),
  createAd: (data) => axios.post('/admin/advertisements', data),
  updateAd: (id, data) => axios.put(`/admin/advertisements/${id}`, data),
  deleteAd: (id) => axios.delete(`/admin/advertisements/${id}`),
  duplicateAd: (id) => axios.post(`/admin/advertisements/${id}/duplicate`),
  updateAdStatus: (id, status) => axios.put(`/admin/advertisements/${id}/status`, null, { params: { status } }),
  checkAdExpirations: () => axios.post('/admin/advertisements/check-expirations'),

  // Messages
  getMessages: (params) => axios.get('/admin/messages', { params }),
  markMessageRead: (id) => axios.put(`/admin/messages/${id}/read`),
  markMessageReplied: (id) => axios.put(`/admin/messages/${id}/reply`),
  getMessageThread: (id) => axios.get(`/admin/messages/${id}/thread`),
  replyToMessage: (id, data) => axios.post(`/admin/messages/${id}/reply`, data),
  updateMessageStatus: (id, status) => axios.put(`/admin/messages/${id}/status`, null, { params: { status } }),

  // Newsletter
  getNewsletterSubscribers: () => axios.get('/admin/newsletter'),

  // Settings
  getSettings: () => axios.get('/admin/settings'),
  updateSettings: (data) => axios.put('/admin/settings', data),

  // Notifications
  getNotifications: (params) => axios.get('/admin/notifications', { params }),
  markNotificationRead: (id) => axios.put(`/admin/notifications/${id}/mark-read`),
  getUnreadNotificationCount: () => axios.get('/admin/notifications/unread-count'),
  getNotificationsByStory: (storyId) => axios.get(`/admin/notifications/by-story/${storyId}`),

  // Email Templates
  getEmailTemplates: () => axios.get('/admin/email-templates'),
  updateEmailTemplate: (id, data) => axios.put(`/admin/email-templates/${id}`, data),
  updateEmailTemplateByKey: (key, data) => axios.put(`/admin/email-templates/by-key/${key}`, data),

  // Audit Logs
  getAuditLogs: (params) => axios.get('/admin/audit-logs', { params }),

  // Story Versions
  getStoryVersions: (storyId) => axios.get(`/admin/stories/${storyId}/versions`),
  restoreStoryVersion: (storyId, versionId) => axios.post(`/admin/stories/${storyId}/versions/${versionId}/restore`),
}
