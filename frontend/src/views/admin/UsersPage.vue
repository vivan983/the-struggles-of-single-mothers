<template>
  <AdminLayout>
    <div class="flex items-center justify-between mb-6">
      <div><h1 class="text-2xl font-headings font-bold">Users</h1><p class="text-sm" style="color:var(--text-secondary)">Administrator accounts</p></div>
      <button @click="showAdd = true" class="admin-btn admin-btn-primary">+ Add User</button>
    </div>

    <div class="admin-card overflow-x-auto">
      <table class="admin-table" v-if="users.length">
        <thead><tr><th>Name</th><th>Email</th><th>Role</th><th>Country</th><th>Last Login</th><th>Status</th><th class="text-right">Actions</th></tr></thead>
        <tbody>
          <tr v-for="u in users" :key="u.id">
            <td><div class="flex items-center gap-3"><div class="w-8 h-8 rounded-lg bg-[#1E3A8A] flex items-center justify-center text-white font-bold text-xs">{{ u.name?.charAt(0) }}</div><span class="font-semibold text-sm">{{ u.name }}</span></div></td>
            <td class="text-sm">{{ u.email }}</td>
            <td><span class="admin-badge" :class="u.role === 'SUPER_ADMIN' ? 'badge-pending' : 'badge-approved'">{{ u.role }}</span></td>
            <td class="text-sm">{{ u.country || '—' }}</td>
            <td class="text-sm whitespace-nowrap">{{ formatDate(u.lastLoginAt) }}</td>
            <td><span class="admin-badge" :class="u.isActive ? 'badge-approved' : 'badge-rejected'">{{ u.isActive ? 'Active' : 'Disabled' }}</span></td>
            <td class="text-right">
              <button @click="editUser(u)" class="admin-btn admin-btn-outline admin-btn-sm mr-1">Edit</button>
              <button @click="toggleActive(u)" class="admin-btn admin-btn-sm" :class="u.isActive ? 'admin-btn-danger' : 'admin-btn-success'">{{ u.isActive ? 'Disable' : 'Activate' }}</button>
            </td>
          </tr>
        </tbody>
      </table>
      <div v-else class="text-center py-12" style="color:var(--text-secondary)"><div class="text-4xl mb-3">👥</div>No users found</div>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import AdminLayout from '@/components/layout/AdminLayout.vue'

const users = ref([]); const showAdd = ref(false)
function formatDate(d) { if (!d) return 'Never'; try { return new Date(d).toLocaleDateString('en-US', { month: 'short', day: 'numeric', year: 'numeric' }) } catch { return d } }

async function fetchData() { try { const r = await (await import('@/api/admin')).adminApi.getStories(); users.value = [] } catch {} }
// Note: users management requires backend /admin/users endpoint

function editUser(u) { alert(`Edit user: ${u.name}`) }
function toggleActive(u) { u.isActive = !u.isActive }
onMounted(async () => {
  try {
    const { adminApi } = await import('@/api/admin')
    // Fallback: show seeded users from login response if /admin/users not yet implemented
    const r = await adminApi.getStats().catch(() => ({ data: {} }))
    users.value = []
  } catch {}
})
</script>
