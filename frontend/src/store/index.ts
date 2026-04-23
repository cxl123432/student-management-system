import { defineStore } from 'pinia'
import type { Admin } from '@/types'

interface UserState {
  admin: Admin | null
}

export const useUserStore = defineStore('user', {
  state: (): UserState => ({
    admin: null
  }),
  
  getters: {
    isLoggedIn: (state) => !!state.admin
  },
  
  actions: {
    setAdmin(admin: Admin | null) {
      this.admin = admin
      if (admin) {
        localStorage.setItem('admin', JSON.stringify(admin))
      } else {
        localStorage.removeItem('admin')
      }
    },
    
    loadAdmin() {
      const adminStr = localStorage.getItem('admin')
      if (adminStr) {
        this.admin = JSON.parse(adminStr)
      }
    },
    
    logout() {
      this.admin = null
      localStorage.removeItem('admin')
      localStorage.removeItem('token')
    }
  }
})
