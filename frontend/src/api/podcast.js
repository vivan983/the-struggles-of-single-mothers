import axios from './axios'

export const podcastApi = {
  getEpisodes: (params) => axios.get('/public/podcasts', { params }),
  getEpisodeBySlug: (slug) => axios.get(`/public/podcasts/${slug}`),
  getFeaturedEpisode: () => axios.get('/public/podcasts/featured'),
}
