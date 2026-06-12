<template>
  <AdminLayout>
    <!-- Stats Grid -->
    <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4 mb-8">
      <div v-for="card in statCards" :key="card.label" class="admin-card" :style="{ borderLeft: `4px solid ${card.color}` }">
        <div class="flex items-center justify-between mb-3">
          <span class="text-xs font-semibold uppercase tracking-wider" style="color:var(--text-secondary)">{{ card.label }}</span>
          <div class="w-9 h-9 rounded-lg flex items-center justify-center" :style="{ background: card.color + '20', color: card.color }">
            <span class="text-lg">{{ card.icon }}</span>
          </div>
        </div>
        <div class="text-3xl font-bold font-headings mb-1">{{ card.value }}</div>
        <div class="text-xs" style="color:var(--text-secondary)">{{ card.sub }}</div>
      </div>
    </div>

    <div class="grid grid-cols-1 lg:grid-cols-3 gap-6">
      <!-- Quick Actions -->
      <div class="admin-card">
        <h2 class="text-lg font-headings font-bold mb-4">Quick Actions</h2>
        <div class="space-y-2">
          <router-link v-for="act in quickActions" :key="act.to" :to="act.to" class="flex items-center gap-3 p-3 rounded-lg no-underline hover:bg-gray-50 dark:hover:bg-gray-800/50 transition-colors">
            <div class="w-9 h-9 rounded-lg flex items-center justify-center text-lg" :style="{ background: act.bg }">{{ act.icon }}</div>
            <div><div class="text-sm font-semibold">{{ act.label }}</div><div class="text-xs" style="color:var(--text-secondary)">{{ act.desc }}</div></div>
            <span v-if="act.badge" class="ml-auto text-xs font-bold px-2 py-0.5 rounded-full" :style="{ background: act.badgeColor || '#FEF3C7', color: act.badgeText || '#92400E' }">{{ act.badge }}</span>
          </router-link>
        </div>
      </div>

      <!-- Pending Reviews -->
      <div class="admin-card">
        <div class="flex items-center justify-between mb-4">
          <h2 class="text-lg font-headings font-bold">Pending Reviews</h2>
          <span class="badge-pending admin-badge">{{ pending.length }}</span>
        </div>
        <div v-if="pending.length" class="space-y-3">
          <div v-for="s in pending.slice(0, 5)" :key="s.id" class="flex items-center justify-between p-3 rounded-lg border" style="border-color:var(--border)">
            <div class="min-w-0">
              <div class="text-sm font-semibold truncate">{{ s.storyTitle || s.fullName }}</div>
              <div class="text-xs" style="color:var(--text-secondary)">
                {{ s.storyId ? s.storyId + ' · ' : '' }}{{ s.country || '' }} · {{ formatDate(s.createdAt) }}
              </div>
            </div>
            <router-link to="/admin/submissions" class="admin-btn admin-btn-primary admin-btn-sm">Review</router-link>
          </div>
        </div>
        <div v-else class="text-center py-8" style="color:var(--text-secondary)"><div class="text-4xl mb-2">🎉</div>No pending reviews — great job!</div>
      </div>

      <!-- Recent Activity -->
      <div class="admin-card">
        <h2 class="text-lg font-headings font-bold mb-4">Recent Activity</h2>
        <div class="space-y-3">
          <div v-for="(item, i) in recentActivity" :key="i" class="flex items-start gap-3 pb-3 border-b" style="border-color:var(--border)">
            <div class="w-2 h-2 rounded-full mt-2 flex-shrink-0" :style="{ background: item.color }" />
            <div>
              <div class="text-sm">{{ item.text }}</div>
              <div class="text-xs" style="color:var(--text-secondary)">{{ item.time }}</div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { adminApi } from '@/api/admin'
import AdminLayout from '@/components/layout/AdminLayout.vue'

const stats = ref({})
const pending = ref([])

const statCards = ref([
  { label: 'Pending Review', value: 0, color: '#F59E0B', icon: '⏳', sub: 'Awaiting approval' },
  { label: 'Approved', value: 0, color: '#3B82F6', icon: '✅', sub: 'Ready to publish' },
  { label: 'Published', value: 0, color: '#10B981', icon: '📰', sub: 'Live on site' },
  { label: 'Featured Stories', value: 0, color: '#8B5CF6', icon: '⭐', sub: 'Highlighted stories' },
  { label: 'Needs Revision', value: 0, color: '#F97316', icon: '✏️', sub: 'Awaiting author changes' },
  { label: 'Rejected', value: 0, color: '#EF4444', icon: '🚫', sub: 'Not accepted' },
  { label: 'Podcast Episodes', value: 0, color: '#1E3A8A', icon: '🎙️', sub: 'YouTube synced' },
  { label: 'Newsletter Subs', value: 0, color: '#059669', icon: '📧', sub: 'Active subscribers' }
])

const quickActions = [
  { to: '/admin/submissions', icon: '📥', label: 'Story Review Center', desc: 'Review incoming story submissions', bg: '#FEF3C7', badge: null, badgeColor: '#FEF3C7', badgeText: '#92400E' },
  { to: '/admin/stories/create', icon: '✍️', label: 'Create Story', desc: 'Write and publish new content', bg: '#DBEAFE' },
  { to: '/admin/podcast', icon: '🎙️', label: 'Manage Podcast', desc: 'Episodes and categories', bg: '#EDE9FE' },
  { to: '/admin/messages', icon: '💬', label: 'View Messages', desc: 'Contact form inquiries', bg: '#D1FAE5' },
  { to: '/admin/email-templates', icon: '📧', label: 'Email Templates', desc: 'Notification templates', bg: '#FCE7F3' }
]

const recentActivity = ref([
  { text: 'System running — dashboard active', time: 'Now', color: '#10B981' },
  { text: 'YouTube RSS sync ready', time: 'Auto', color: '#1E3A8A' },
  { text: 'Database connected', time: 'Active', color: '#8B5CF6' },
  { text: 'JWT auth configured (HS384)', time: 'Secure', color: '#F59E0B' }
])

function formatDate(d) {
  if (!d) return ''
  try { return new Date(d).toLocaleDateString('en-US', { month: 'short', day: 'numeric' }) } catch { return d }
}

onMounted(async () => {
  try {
    const r = await adminApi.getStats()
    const s = r.data.data || r.data || {}
    stats.value = s
    statCards.value[0].value = s.pendingReviewStories || s.pendingSubmissions || 0
    statCards.value[1].value = s.approvedStories || 0
    statCards.value[2].value = s.publishedStories || 0
    statCards.value[3].value = s.featuredStories || 0
    statCards.value[4].value = s.needsRevisionStories || s.needsRevisionSubmissions || 0
    statCards.value[5].value = s.rejectedStories || s.rejectedSubmissions || 0
    statCards.value[6].value = s.totalPodcastEpisodes || 0
    statCards.value[7].value = s.activeNewsletterSubscribers || 0

    // Set badge on review center if there are pending items
    const pendingCount = statCards.value[0].value
    if (pendingCount > 0) {
      quickActions[0].badge = pendingCount
    }
  } catch {}

  try {
    const subRes = await adminApi.getSubmissions({ page: 0, size: 5, status: 'PENDING_REVIEW' })
    pending.value = subRes.data.content || subRes.data || []
    if (!Array.isArray(pending.value)) pending.value = []
  } catch {}
})
</script>