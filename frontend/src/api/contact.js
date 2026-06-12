import axios from './axios'

export const contactApi = {
  sendMessage: (data) => axios.post('/public/contact', data),
  subscribeNewsletter: (data) => axios.post('/public/newsletter/subscribe', data),
}
