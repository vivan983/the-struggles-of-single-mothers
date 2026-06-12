<template>
  <aside class="w-64 bg-gray-900 text-white min-h-screen fixed left-0 top-0 overflow-y-auto">
    <div class="p-6 border-b border-gray-800">
      <router-link to="/admin" class="flex items-center">
        <img src="@/assets/images/logo-white.svg" alt="SSM Admin" class="h-8 w-auto" />
      </router-link>
    </div>
    <nav class="p-4 space-y-1">
      <router-link to="/admin" class="flex items-center space-x-3 px-4 py-3 rounded-lg hover:bg-gray-800 transition-colors" active-class="bg-primary">
        <span>📊</span><span>Dashboard</span>
      </router-link>
      <router-link to="/admin/stories" class="flex items-center space-x-3 px-4 py-3 rounded-lg hover:bg-gray-800 transition-colors" active-class="bg-primary">
        <span>📝</span><span>All Stories</span>
      </router-link>
      <router-link to="/admin/published" class="flex items-center space-x-3 px-4 py-3 rounded-lg hover:bg-gray-800 transition-colors" active-class="bg-primary">
        <span>📰</span><span>Published</span>
      </router-link>
      <router-link to="/admin/submissions" class="flex items-center space-x-3 px-4 py-3 rounded-lg hover:bg-gray-800 transition-colors" active-class="bg-primary">
        <span>📥</span><span>Review Center</span>
      </router-link>
      <router-link to="/admin/notifications" class="flex items-center space-x-3 px-4 py-3 rounded-lg hover:bg-gray-800 transition-colors" active-class="bg-primary">
        <span>🔔</span><span>Notifications</span>
      </router-link>
      <router-link to="/admin/email-templates" class="flex items-center space-x-3 px-4 py-3 rounded-lg hover:bg-gray-800 transition-colors" active-class="bg-primary">
        <span>📧</span><span>Email Templates</span>
      </router-link>
      <router-link to="/admin/podcast" class="flex items-center space-x-3 px-4 py-3 rounded-lg hover:bg-gray-800 transition-colors" active-class="bg-primary">
        <span>🎙️</span><span>Podcast</span>
      </router-link>
      <router-link to="/admin/media" class="flex items-center space-x-3 px-4 py-3 rounded-lg hover:bg-gray-800 transition-colors" active-class="bg-primary">
        <span>🖼️</span><span>Media Library</span>
      </router-link>
      <router-link to="/admin/advertisements" class="flex items-center space-x-3 px-4 py-3 rounded-lg hover:bg-gray-800 transition-colors" active-class="bg-primary">
        <span>📢</span><span>Advertisements</span>
      </router-link>
      <router-link to="/admin/newsletter" class="flex items-center space-x-3 px-4 py-3 rounded-lg hover:bg-gray-800 transition-colors" active-class="bg-primary">
        <span>📧</span><span>Newsletter</span>
      </router-link>
      <router-link to="/admin/messages" class="flex items-center space-x-3 px-4 py-3 rounded-lg hover:bg-gray-800 transition-colors" active-class="bg-primary">
        <span>💬</span><span>Messages</span>
      </router-link>
      <router-link to="/admin/settings" class="flex items-center space-x-3 px-4 py-3 rounded-lg hover:bg-gray-800 transition-colors" active-class="bg-primary">
        <span>⚙️</span><span>Settings</span>
      </router-link>
    </nav>
    <div class="absolute bottom-0 left-0 w-64 p-4 border-t border-gray-800">
      <div class="flex items-center justify-between">
        <span class="text-sm text-gray-400">{{ user?.name || 'Admin' }}</span>
        <button @click="logout" class="text-red-400 hover:text-red-300 text-sm">Logout</button>
      </div>
    </div>
  </aside>
</template>

<script setup>
import { useAuthStore } from '@/stores/auth'
const auth = useAuthStore()
const user = auth.user

function logout() { auth.logout() }
</script>
