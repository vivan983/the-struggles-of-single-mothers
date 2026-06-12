<template>
  <AdminLayout>
    <div class="flex items-center justify-between mb-6">
      <div><h1 class="text-2xl font-headings font-bold">Newsletter</h1><p class="text-sm" style="color:var(--text-secondary)">{{ subscribers.length }} active subscribers</p></div>
      <div class="flex gap-2">
        <button @click="exportCsv" class="admin-btn admin-btn-outline">Export CSV</button>
        <button @click="showCompose = true" class="admin-btn admin-btn-primary">Compose Campaign</button>
      </div>
    </div>

    <div class="grid grid-cols-1 md:grid-cols-3 gap-5 mb-6">
      <div class="admin-card text-center"><div class="text-3xl font-bold font-headings text-[#1E3A8A]">{{ subscribers.length }}</div><div class="text-xs mt-1" style="color:var(--text-secondary)">Total Subscribers</div></div>
      <div class="admin-card text-center"><div class="text-3xl font-bold font-headings text-[#10B981]">{{ activeCount }}</div><div class="text-xs mt-1" style="color:var(--text-secondary)">Active</div></div>
      <div class="admin-card text-center"><div class="text-3xl font-bold font-headings text-[#F59E0B]">{{ recentCount }}</div><div class="text-xs mt-1" style="color:var(--text-secondary)">New This Month</div></div>
    </div>

    <div class="admin-card overflow-x-auto">
      <table class="admin-table" v-if="subscribers.length">
        <thead><tr><th>Email</th><th>Name</th><th>Preferences</th><th>Subscribed</th><th>Status</th></tr></thead>
        <tbody>
          <tr v-for="s in subscribers" :key="s.id">
            <td class="font-medium text-sm">{{ s.email }}</td>
            <td class="text-sm">{{ s.name || '—' }}</td>
            <td class="text-xs"><span v-if="s.preferences" class="text-xs" style="color:var(--text-secondary)">{{ formatPrefs(s.preferences) }}</span></td>
            <td class="text-sm whitespace-nowrap">{{ formatDate(s.subscribedAt) }}</td>
            <td><span class="admin-badge" :class="s.isActive ? 'badge-approved' : 'badge-draft'">{{ s.isActive ? 'Active' : 'Inactive' }}</span></td>
          </tr>
        </tbody>
      </table>
      <div v-else class="text-center py-12" style="color:var(--text-secondary)"><div class="text-4xl mb-3">📧</div>No subscribers yet</div>
    </div>

    <!-- Compose Modal -->
    <div v-if="showCompose" class="admin-modal-overlay" @click.self="showCompose = false">
      <div class="admin-modal">
        <div class="admin-modal-header"><h3 class="text-lg font-headings font-bold">Compose Newsletter</h3><button @click="showCompose = false" class="admin-btn admin-btn-outline admin-btn-sm">✕</button></div>
        <div class="admin-modal-body space-y-4">
          <div><label class="text-xs font-semibold block mb-1">Subject</label><input v-model="campaign.subject" class="admin-input w-full" placeholder="Newsletter subject..." /></div>
          <div><label class="text-xs font-semibold block mb-1">Content</label><textarea v-model="campaign.content" class="admin-input w-full" rows="6" placeholder="Write your newsletter content..."></textarea></div>
          <p class="text-xs" style="color:var(--text-secondary)">Will be sent to {{ activeCount }} active subscribers.</p>
        </div>
        <div class="admin-modal-footer">
          <button @click="showCompose = false" class="admin-btn admin-btn-outline">Cancel</button>
          <button @click="sendCampaign" class="admin-btn admin-btn-primary" :disabled="!campaign.subject || !campaign.content">Send Campaign</button>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { adminApi } from '@/api/admin'
import AdminLayout from '@/components/layout/AdminLayout.vue'

const subscribers = ref([]); const showCompose = ref(false); const campaign = ref({ subject: '', content: '' })
const activeCount = computed(() => subscribers.value.filter(s => s.isActive).length)
const recentCount = computed(() => subscribers.value.filter(s => { const d = new Date(s.subscribedAt); const m = new Date(); return d.getMonth() === m.getMonth() && d.getFullYear() === m.getFullYear() }).length)

function formatDate(d) { if (!d) return ''; try { return new Date(d).toLocaleDateString('en-US', { month: 'short', day: 'numeric', year: 'numeric' }) } catch { return d } }
function formatPrefs(p) { try { const o = typeof p === 'string' ? JSON.parse(p) : p; return Object.entries(o).filter(([,v]) => v).map(([k]) => k).join(', ') } catch { return '—' } }
function exportCsv() { const h = 'Email,Name,Status,Subscribed'; const r = subscribers.value.map(s => `${s.email},${s.name || ''},${s.isActive ? 'Active' : 'Inactive'},${s.subscribedAt || ''}`).join('\n'); const b = new Blob([h + '\n' + r], { type: 'text/csv' }); const u = URL.createObjectURL(b); const a = document.createElement('a'); a.href = u; a.download = 'ssm-subscribers.csv'; a.click() }
function sendCampaign() { alert(`Campaign "${campaign.value.subject}" queued for ${activeCount.value} subscribers.`); showCompose.value = false; campaign.value = { subject: '', content: '' } }

onMounted(async () => { try { const r = await adminApi.getNewsletterSubscribers(); subscribers.value = r.data.content || r.data || [] } catch {} })
</script>
