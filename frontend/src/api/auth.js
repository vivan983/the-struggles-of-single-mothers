import axios from './axios'

export const authApi = {
  login: (email, password) => axios.post('/auth/login', { email, password }),
  register: (data) => axios.post('/auth/register', data),
  refreshToken: (refreshToken) => axios.post('/auth/refresh', { refreshToken }),
}
