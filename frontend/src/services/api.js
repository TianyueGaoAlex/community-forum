// API服务层 - 封装所有后端API调用
import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

// 创建axios实例
const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// 请求拦截器 - 自动添加token
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

// Auth API
export const authAPI = {
  login: (username, password) =>
    api.post('/auth/login', { username, password }),
  register: (username, password, email) =>
    api.post('/auth/register', { username, password, email }),
  getCurrentUser: () => api.get('/auth/user'),
};

// Post API
export const postAPI = {
  getAllPosts: () => api.get('/posts'),
  getPostById: (id) => api.get(`/posts/${id}`),
  createPost: (title, content) => api.post('/posts', { title, content }),
  updatePost: (id, title, content) => api.put(`/posts/${id}`, { title, content }),
  deletePost: (id) => api.delete(`/posts/${id}`),
  getPostsByUsername: (username) => api.get(`/posts/user/${username}`),
};

// Comment API
export const commentAPI = {
  getCommentsByPostId: (postId) => api.get(`/comments/post/${postId}`),
  createComment: (postId, content) => api.post('/comments', { postId, content }),
  updateComment: (id, content) => api.put(`/comments/${id}`, { content }),
  deleteComment: (id) => api.delete(`/comments/${id}`),
};

export default api;