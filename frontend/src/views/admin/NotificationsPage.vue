<template>
  <AdminLayout>
    <div class="flex items-center justify-between mb-6">
      <div>
        <h1 class="text-2xl font-headings font-bold">Notifications</h1>
        <p class="text-sm" style="color:var(--text-secondary)">Email and in-app notification history</p>
      </div>
      <span class="admin-badge" :class="unreadCount > 0 ? 'badge-pending' : 'badge-published'">{{ unreadCount }} unread</span>
    </div>

    <div class="admin-card overflow-x-auto">
      <table class="admin-table" v-if="notifications.length">
        <thead>
          <tr>
            <th>Type</th>
            <th>Recipient</th>
            <th>Story</th>
            <th>Subject</th>
            <th>Date</th>
            <th>Status</th>
            <th class="text-right">Actions</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="n in notifications" :key="n.id" :class="{ 'bg-blue-50/30': !n.isRead }">
            <td><span class="admin-badge" :class="typeBadge(n.notificationType)">{{ formatType(n.notificationType) }}</span></td>
            <td>
              <div class="text-sm font-semibold">{{ n.recipientName || n.recipientEmail }}</div>
              <div class="text-xs" style="color:var(--text-secondary)">{{ n.recipientEmail }}</div>
            </td>
            <td>
              <div class="text-sm font-medium">{{ n.storyTitle || '—' }}</div>
              <div class="text-xs font-mono" style="color:var(--text-secondary)">{{ n.storyId }}</div>
            </td>
            <td class="max-w-[200px]"><div class="text-sm truncate">{{ n.subject }}</div></td>
            <td class="text-sm whitespace-nowrap">{{ formatDate(n.createdAt) }}</td>
            <td>
              <span v-if="n.emailSent" class="text-xs text-green-600 font-semibold">📧 Sent</span>
              <span v-else class="text-xs text-gray-400">Pending</span>
              <span v-if="n.isRead" class="text-xs text-blue-600 font-semibold ml-2">✓ Read</span>
            </td>
            <td class="text-right">
              <button v-if="!n.isRead" @click="markRead(n)" class="admin-btn admin-btn-outline admin-btn-sm">Mark Read</button>
              <span v-else class="text-xs text-gray-400">Read {{ formatDate(n.readAt) }}</span>
            </td>
          </tr>
        </tbody>
      </table>
      <div v-else class="text-center py-12" style="color:var(--text-secondary)"><div class="text-4xl mb-3">🔔</div>No notifications yet</div>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { adminApi } from '@/api/admin'
import AdminLayout from '@/components/layout/AdminLayout.vue'

const notifications = ref([])
const unreadCount = ref(0)

function typeBadge(t) {
  return {
    APPROVED: 'badge-approved',
    REJECTED: 'badge-rejected',
    REVISION_REQUESTED: 'badge-pending',
    PUBLISHED: 'badge-published'
  }[t] || 'badge-draft'
}

function formatType(t) {
  return t ? t.replace(/_/g, ' ') : t
}

function formatDate(d) {
  if (!d) return ''
  try { return new Date(d).toLocaleDateString('en-US', { year: 'numeric', month: 'short', day: 'numeric', hour: '2-digit', minute: '2-digit' }) } catch { return d }
}

async function fetchData() {
  try {
    const r = await adminApi.getNotifications({ page: 0, size: 50 })
    notifications.value = r.data.content || r.data || []
    if (!Array.isArray(notifications.value)) notifications.value = []
    unreadCount.value = notifications.value.filter(n => !n.isRead).length
  } catch {}
}

async function markRead(n) {
  try {
    await adminApi.markNotificationRead(n.id)
    n.isRead = true
    n.readAt = new Date().toISOString()
    unreadCount.value = notifications.value.filter(n => !n.isRead).length
  } catch { alert('Failed') }
}

onMounted(fetchData)
</script>