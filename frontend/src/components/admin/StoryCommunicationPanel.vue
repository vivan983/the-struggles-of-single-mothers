<template>
  <div class="bg-white rounded-xl shadow border border-gray-200 overflow-hidden">
    <div class="px-4 py-3 bg-gray-50 border-b border-gray-200">
      <h3 class="font-headings font-bold text-gray-900 text-sm">Communication History</h3>
    </div>
    <div v-if="loading" class="p-4 text-center text-sm text-gray-400">Loading...</div>
    <div v-else-if="!notifications.length" class="p-4 text-center text-sm text-gray-400">No communications yet</div>
    <div v-else class="divide-y divide-gray-100 max-h-96 overflow-y-auto">
      <div v-for="n in notifications" :key="n.id" class="p-3">
        <div class="flex items-center gap-2 mb-1">
          <span class="admin-badge text-xs" :class="typeBadge(n.notificationType)">{{ formatType(n.notificationType) }}</span>
          <span class="text-xs text-gray-400">{{ formatDate(n.createdAt) }}</span>
          <span v-if="n.emailSent" class="text-xs text-green-500">📧</span>
        </div>
        <p class="text-xs text-gray-600 line-clamp-2">{{ n.subject }}</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { adminApi } from '@/api/admin'

const props = defineProps({ storyId: String })
const notifications = ref([])
const loading = ref(true)

function formatDate(d) {
  if (!d) return ''
  try { return new Date(d).toLocaleDateString('en-US', { year: 'numeric', month: 'short', day: 'numeric', hour: '2-digit', minute: '2-digit' }) } catch { return d }
}
function formatType(t) { return t ? t.replace(/_/g, ' ') : t }
function typeBadge(t) {
  return { APPROVED: 'badge-approved', REJECTED: 'badge-rejected', REVISION_REQUESTED: 'badge-pending', PUBLISHED: 'badge-published' }[t] || 'badge-draft'
}

async function fetchNotifications() {
  try {
    const r = await adminApi.getNotificationsByStory(props.storyId)
    notifications.value = r.data?.content || r.data || []
    if (!Array.isArray(notifications.value)) notifications.value = []
  } catch {} finally { loading.value = false }
}

watch(() => props.storyId, fetchNotifications)
onMounted(fetchNotifications)
</script>
