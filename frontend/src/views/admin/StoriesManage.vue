<template>
  <AdminLayout>
    <div class="flex items-center justify-between mb-6">
      <div>
        <h1 class="text-2xl font-headings font-bold">Stories</h1>
        <p class="text-sm" style="color:var(--text-secondary)">Manage all stories across every workflow stage</p>
      </div>
      <router-link to="/admin/stories/create" class="admin-btn admin-btn-primary">+ New Story</router-link>
    </div>

    <!-- Stats Row -->
    <div class="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-6 gap-3 mb-6">
      <div class="admin-card text-center py-3 cursor-pointer hover:shadow-md transition-shadow" :class="{ 'ring-2 ring-[#1E3A8A]': filterStatus === 'PENDING_REVIEW' }" @click="toggleFilter('PENDING_REVIEW')">
        <div class="text-xl font-bold font-headings" style="color:#F59E0B">{{ counts.pendingReview }}</div>
        <div class="text-xs font-semibold" style="color:var(--text-secondary)">Pending Review</div>
      </div>
      <div class="admin-card text-center py-3 cursor-pointer hover:shadow-md transition-shadow" :class="{ 'ring-2 ring-[#1E3A8A]': filterStatus === 'APPROVED' }" @click="toggleFilter('APPROVED')">
        <div class="text-xl font-bold font-headings" style="color:#3B82F6">{{ counts.approved }}</div>
        <div class="text-xs font-semibold" style="color:var(--text-secondary)">Approved</div>
      </div>
      <div class="admin-card text-center py-3 cursor-pointer hover:shadow-md transition-shadow" :class="{ 'ring-2 ring-[#1E3A8A]': filterStatus === 'PUBLISHED' }" @click="toggleFilter('PUBLISHED')">
        <div class="text-xl font-bold font-headings" style="color:#10B981">{{ counts.published }}</div>
        <div class="text-xs font-semibold" style="color:var(--text-secondary)">Published</div>
      </div>
      <div class="admin-card text-center py-3 cursor-pointer hover:shadow-md transition-shadow" :class="{ 'ring-2 ring-[#1E3A8A]': filterStatus === 'NEEDS_REVISION' }" @click="toggleFilter('NEEDS_REVISION')">
        <div class="text-xl font-bold font-headings" style="color:#F97316">{{ counts.needsRevision }}</div>
        <div class="text-xs font-semibold" style="color:var(--text-secondary)">Needs Revision</div>
      </div>
      <div class="admin-card text-center py-3 cursor-pointer hover:shadow-md transition-shadow" :class="{ 'ring-2 ring-[#1E3A8A]': filterStatus === 'REJECTED' }" @click="toggleFilter('REJECTED')">
        <div class="text-xl font-bold font-headings" style="color:#EF4444">{{ counts.rejected }}</div>
        <div class="text-xs font-semibold" style="color:var(--text-secondary)">Rejected</div>
      </div>
      <div class="admin-card text-center py-3 cursor-pointer hover:shadow-md transition-shadow" :class="{ 'ring-2 ring-[#1E3A8A]': filterStatus === 'FEATURED' }" @click="toggleFilter('FEATURED')">
        <div class="text-xl font-bold font-headings" style="color:#8B5CF6">{{ counts.featured }}</div>
        <div class="text-xs font-semibold" style="color:var(--text-secondary)">Featured</div>
      </div>
    </div>

    <div class="flex gap-2 mb-6">
      <select v-model="filterStatus" class="admin-select" @change="fetchData">
        <option value="">All Statuses</option>
        <option value="PENDING_REVIEW">Pending Review</option>
        <option value="NEEDS_REVISION">Needs Revision</option>
        <option value="APPROVED">Approved</option>
        <option value="PUBLISHED">Published</option>
        <option value="REJECTED">Rejected</option>
        <option value="ARCHIVED">Archived</option>
      </select>
      <input v-model="search" class="admin-search" placeholder="Search stories..." @input="debouncedSearch" />
    </div>

    <div class="admin-card overflow-x-auto">
      <table class="admin-table" v-if="stories.length">
        <thead>
          <tr>
            <th>Story ID</th>
            <th>Title</th>
            <th>Author</th>
            <th>Category</th>
            <th>Date</th>
            <th>Views</th>
            <th>Status</th>
            <th class="text-right">Actions</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="s in stories" :key="s.id">
            <td><span class="text-xs font-mono font-bold text-[#1E3A8A]">{{ s.storyId || '—' }}</span></td>
            <td class="max-w-[200px]">
              <div class="text-sm font-semibold truncate">{{ s.title }}</div>
              <div class="flex items-center gap-1 mt-0.5">
                <span v-if="s.isFeatured" title="Featured">⭐</span>
                <span v-if="s.isSuccessStory" title="Success Story">🌟</span>
                <span v-if="s.pinnedToHomepage" title="Pinned">📌</span>
              </div>
            </td>
            <td class="text-sm">{{ s.authorName || '—' }}</td>
            <td class="text-sm">{{ formatCat(s.category) }}</td>
            <td class="text-sm whitespace-nowrap">{{ formatDate(s.publishedAt || s.createdAt) }}</td>
            <td class="text-sm">{{ s.viewsCount || 0 }}</td>
            <td><span class="admin-badge" :class="statusBadge(s.status)">{{ formatStatus(s.status) }}</span></td>
            <td class="text-right">
              <div class="flex items-center justify-end gap-1 flex-wrap">
                <router-link :to="`/admin/stories/${s.id}/edit`" class="admin-btn admin-btn-outline admin-btn-sm">Edit</router-link>
                <button v-if="s.status === 'APPROVED'" @click="publishStory(s)" class="admin-btn admin-btn-success admin-btn-sm">Publish</button>
                <button v-if="s.status === 'PUBLISHED'" @click="unpublishStory(s)" class="admin-btn admin-btn-outline admin-btn-sm">Unpublish</button>
                <button @click="toggleFeatured(s)" class="admin-btn admin-btn-outline admin-btn-sm" :title="s.isFeatured ? 'Unfeature' : 'Feature'">{{ s.isFeatured ? '⭐' : '☆' }}</button>
                <button @click="toggleSuccessStory(s)" class="admin-btn admin-btn-outline admin-btn-sm" :title="s.isSuccessStory ? 'Unmark Success' : 'Mark Success'">{{ s.isSuccessStory ? '🌟' : '☆' }}</button>
                <button @click="togglePin(s)" class="admin-btn admin-btn-outline admin-btn-sm" :title="s.pinnedToHomepage ? 'Unpin' : 'Pin to Homepage'">{{ s.pinnedToHomepage ? '📌' : '📍' }}</button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
      <div v-else class="text-center py-12" style="color:var(--text-secondary)"><div class="text-4xl mb-3">📝</div>No stories found</div>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { adminApi } from '@/api/admin'
import AdminLayout from '@/components/layout/AdminLayout.vue'

const stories = ref([])
const filterStatus = ref('')
const search = ref('')
let searchTimer = null

const counts = computed(() => ({
  pendingReview: stories.value.filter(s => s.status === 'PENDING_REVIEW').length,
  needsRevision: stories.value.filter(s => s.status === 'NEEDS_REVISION').length,
  approved: stories.value.filter(s => s.status === 'APPROVED').length,
  published: stories.value.filter(s => s.status === 'PUBLISHED').length,
  rejected: stories.value.filter(s => s.status === 'REJECTED').length,
  featured: stories.value.filter(s => s.isFeatured).length
}))

function toggleFilter(status) {
  filterStatus.value = filterStatus.value === status ? '' : status
  fetchData()
}

function statusBadge(s) {
  return {
    PENDING_REVIEW: 'badge-pending',
    NEEDS_REVISION: 'badge-pending',
    APPROVED: 'badge-approved',
    PUBLISHED: 'badge-published',
    REJECTED: 'badge-rejected',
    ARCHIVED: 'badge-draft'
  }[s] || 'badge-draft'
}

function formatStatus(s) {
  return s ? s.replace(/_/g, ' ').replace(/\b\w/g, c => c.toUpperCase()) : s
}

function formatDate(d) {
  if (!d) return ''
  try { return new Date(d).toLocaleDateString('en-US', { month: 'short', day: 'numeric', year: 'numeric' }) } catch { return d }
}

function formatCat(c) {
  if (!c) return ''
  return c.replace(/_/g, ' ').replace(/\b\w/g, c => c.toUpperCase())
}

function debouncedSearch() { clearTimeout(searchTimer); searchTimer = setTimeout(fetchData, 300) }

async function fetchData() {
  try {
    const p = {}
    if (filterStatus.value) p.status = filterStatus.value
    if (search.value) p.search = search.value
    const r = await adminApi.getStories(p)
    stories.value = r.data.content || r.data || []
    if (!Array.isArray(stories.value)) stories.value = []
  } catch {}
}

async function publishStory(s) {
  try { await adminApi.publishStory(s.id); s.status = 'PUBLISHED'; fetchData() } catch { alert('Failed to publish') }
}

async function unpublishStory(s) {
  try { await adminApi.unpublishStory(s.id); s.status = 'APPROVED'; fetchData() } catch { alert('Failed to unpublish') }
}

async function toggleFeatured(s) {
  try { const r = await adminApi.featureStory(s.id); s.isFeatured = r.data?.data?.isFeatured ?? !s.isFeatured } catch { alert('Failed') }
}

async function toggleSuccessStory(s) {
  try { const r = await adminApi.successStory(s.id); s.isSuccessStory = r.data?.data?.isSuccessStory ?? !s.isSuccessStory } catch { alert('Failed') }
}

async function togglePin(s) {
  try { const r = await adminApi.pinStory(s.id); s.pinnedToHomepage = r.data?.data?.pinnedToHomepage ?? !s.pinnedToHomepage } catch { alert('Failed') }
}

onMounted(fetchData)
</script>