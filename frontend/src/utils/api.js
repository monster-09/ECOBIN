import axios from 'axios'
import toast from 'react-hot-toast'

// Create an Axios instance with default configuration
export const api = axios.create({
  baseURL: '/api',
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json',
  },
})

// Request interceptor to add auth token
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  (error) => {
    return Promise.reject(error)
  }
)

// Response interceptor to handle common responses
api.interceptors.response.use(
  (response) => {
    // Any status code that lie within the range of 2xx cause this function to trigger
    return response.data
  },
  (error) => {
    // Any status codes that falls outside the range of 2xx cause this function to trigger
    const { response } = error

    if (response) {
      const { status, data } = response

      switch (status) {
        case 401:
          // Unauthorized - token expired or invalid
          localStorage.removeItem('token')
          localStorage.removeItem('refreshToken')
          localStorage.removeItem('user')
          window.location.href = '/login'
          toast.error('Session expired. Please login again.')
          break

        case 403:
          // Forbidden - user doesn't have permission
          toast.error('You do not have permission to access this resource.')
          break

        case 404:
          // Not found
          toast.error('The requested resource was not found.')
          break

        case 422:
          // Validation errors
          const validationErrors = data.errors || data.message || 'Validation failed'
          if (Array.isArray(validationErrors)) {
            validationErrors.forEach((errorMsg) => {
              toast.error(errorMsg)
            })
          } else {
            toast.error(validationErrors)
          }
          break

        case 429:
          // Too many requests
          toast.error('Too many requests. Please try again later.')
          break

        case 500:
          // Internal server error
          toast.error('Server error. Please try again later.')
          break

        default:
          // Other errors
          const errorMessage = data.message || data.error || 'An error occurred'
          toast.error(errorMessage)
      }
    } else if (error.code === 'ECONNABORTED') {
      // Request timeout
      toast.error('Request timeout. Please check your internet connection.')
    } else if (error.message === 'Network Error') {
      // Network error
      toast.error('Network error. Please check your internet connection.')
    } else {
      // Unknown error
      toast.error('An unexpected error occurred.')
    }

    return Promise.reject(error)
  }
)

// API utility functions
export const apiUtils = {
  // GET request
  get: async (url, config = {}) => {
    return await api.get(url, config)
  },

  // POST request
  post: async (url, data = {}, config = {}) => {
    return await api.post(url, data, config)
  },

  // PUT request
  put: async (url, data = {}, config = {}) => {
    return await api.put(url, data, config)
  },

  // DELETE request
  delete: async (url, config = {}) => {
    return await api.delete(url, config)
  },

  // PATCH request
  patch: async (url, data = {}, config = {}) => {
    return await api.patch(url, data, config)
  },

  // File upload
  upload: async (url, formData, config = {}) => {
    const uploadConfig = {
      ...config,
      headers: {
        'Content-Type': 'multipart/form-data',
        ...config.headers,
      },
    }
    return await api.post(url, formData, uploadConfig)
  },

  // Download file
  download: async (url, config = {}) => {
    const downloadConfig = {
      ...config,
      responseType: 'blob',
    }
    const response = await api.get(url, downloadConfig)
    return response
  },
}

export default api