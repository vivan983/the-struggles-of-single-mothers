<template>
  <AdminLayout>
    <div class="flex items-center justify-between mb-6">
      <div><h1 class="text-2xl font-headings font-bold">Audit Logs</h1><p class="text-sm" style="color:var(--text-secondary)">{{ logs.length }} recorded actions</p></div>
      <div class="flex gap-2">
        <select v-model="filterAction" class="admin-select" @change="fetchData"><option value="">All Actions</option><option value="CREATE">Create</option><option value="UPDATE">Update</option><option value="DELETE">Delete</option><option value="APPROVE">Approve</option><option value="REJECT">Reject</option></select>
      </div>
    </div>

    <div class="admin-card overflow-x-auto">
      <table class="admin-table" v-if="logs.length">
        <thead><tr><th>Time</th><th>User</th><th>Action</th><th>Entity</th><th>Entity ID</th><th>Details</th></tr></thead>
        <tbody>
          <tr v-for="log in logs" :key="log.id">
            <td class="text-sm whitespace-nowrap">{{ formatDate(log.createdAt) }}</td>
            <td class="text-sm">{{ log.userId || 'System' }}</td>
            <td><span class="admin-badge" :class="actionBadge(log.action)">{{ log.action }}</span></td>
            <td class="text-sm">{{ log.entityType }}</td>
            <td class="text-sm font-mono">#{{ log.entityId }}</td>
            <td class="text-xs max-w-[200px] truncate" style="color:var(--text-secondary)">
              {{ log.newValues || '—' }}
            </td>
          </tr>
        </tbody>
      </table>
      <div v-else class="text-center py-12" style="color:var(--text-secondary)"><div class="text-4xl mb-3">📜</div>No audit logs recorded yet</div>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { adminApi } from '@/api/admin'
import AdminLayout from '@/components/layout/AdminLayout.vue'

const logs = ref([])
const filterAction = ref('')
const search = ref('')
let searchTimer = null

function formatDate(d) { if (!d) return ''; try { return new Date(d).toLocaleString('en-US', { month: 'short', day: 'numeric', hour: '2-digit', minute: '2-digit' }) } catch { return d } }
function actionBadge(a) { return { CREATE: 'badge-approved', UPDATE: 'badge-published', DELETE: 'badge-rejected', APPROVE: 'badge-approved', REJECT: 'badge-rejected', APPROVE_SUBMISSION: 'badge-approved', REJECT_SUBMISSION: 'badge-rejected', REQUEST_CHANGES: 'badge-pending', PUBLISH_STORY: 'badge-published', FEATURE_STORY: 'badge-approved', PIN_STORY: 'badge-draft' }[a] || 'badge-draft' }

async function fetchData() {
  try {
    const r = await adminApi.getAuditLogs({ page: 0, size: 100 })
    logs.value = r.data.content || r.data || []
  } catch {}
}

onMounted(fetchData)
</script>
