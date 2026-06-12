<template>
  <AdminLayout>
    <div class="flex items-center justify-between mb-6">
      <div>
        <h1 class="text-2xl font-headings font-bold">Published Stories</h1>
        <p class="text-sm" style="color:var(--text-secondary)">Manage all live published content</p>
      </div>
      <router-link to="/admin/stories/create" class="admin-btn admin-btn-primary">+ New Story</router-link>
    </div>

    <!-- Search & Sort -->
    <div class="flex gap-2 mb-6">
      <input v-model="search" class="admin-search flex-1" placeholder="Search published stories..." @input="debouncedSearch" />
      <select v-model="sort" class="admin-select" @change="fetchData">
        <option value="newest">Most Recent</option>
        <option value="popular">Most Viewed</option>
      </select>
    </div>

    <!-- Card Grid -->
    <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-5" v-if="stories.length">
      <div v-for="s in stories" :key="s.id" class="admin-card overflow-hidden group">
        <!-- Cover Image -->
        <div class="relative aspect-[16/9] bg-gray-100 -mx-5 -mt-5 mb-4 overflow-hidden">
          <img v-if="s.featuredImage" :src="s.featuredImage" :alt="s.title" class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-700" />
          <div v-else class="w-full h-full flex items-center justify-center bg-gradient-to-br from-blue-900 to-purple-900 text-4xl">📖</div>
          <!-- Badges -->
          <div class="absolute top-3 left-3 flex gap-1.5">
            <span v-if="s.isFeatured" class="px-2 py-1 bg-[#F59E0B] text-[#1E3A8A] text-xs font-bold rounded-full">⭐ Featured</span>
            <span v-if="s.isSuccessStory" class="px-2 py-1 bg-green-500 text-white text-xs font-bold rounded-full">🌟 Success</span>
            <span v-if="s.pinnedToHomepage" class="px-2 py-1 bg-purple-500 text-white text-xs font-bold rounded-full">📌 Pinned</span>
          </div>
        </div>

        <!-- Content -->
        <h3 class="font-headings font-bold text-gray-900 mb-1 line-clamp-2 group-hover:text-[#1E3A8A] transition-colors">{{ s.title }}</h3>
        <div class="flex items-center gap-2 text-xs text-gray-400 mb-2">
          <span>{{ s.authorName || 'Unknown' }}</span>
          <span>·</span>
          <span>{{ s.authorCountry || '' }}</span>
          <span>·</span>
          <span>{{ formatDate(s.publishedAt) }}</span>
        </div>
        <p class="text-sm text-gray-500 line-clamp-2 mb-3">{{ s.excerpt || 'No excerpt' }}</p>

        <!-- Stats -->
        <div class="flex items-center gap-3 text-xs text-gray-400 mb-3">
          <span>👁 {{ s.viewsCount || 0 }} views</span>
          <span>{{ s.category ? formatCat(s.category) : '' }}</span>
        </div>

        <!-- Actions -->
        <div class="flex gap-1.5 flex-wrap">
          <button @click="previewStory(s)" class="admin-btn admin-btn-outline admin-btn-sm">👁 View</button>
          <router-link :to="`/admin/stories/${s.id}/edit`" class="admin-btn admin-btn-outline admin-btn-sm">✏️ Edit</router-link>
          <button @click="toggleFeatured(s)" class="admin-btn admin-btn-outline admin-btn-sm">{{ s.isFeatured ? '⭐' : '☆' }}</button>
          <button @click="unpublishStory(s)" class="admin-btn admin-btn-outline admin-btn-sm">Unpublish</button>
          <button @click="archiveStory(s)" class="admin-btn admin-btn-outline admin-btn-sm">Archive</button>
        </div>
      </div>
    </div>

    <div v-else class="admin-card text-center py-16" style="color:var(--text-secondary)">
      <div class="text-5xl mb-4">📰</div>
      <h3 class="text-lg font-semibold">No published stories</h3>
      <p class="text-sm">Stories need to be approved then published to appear here</p>
    </div>

    <!-- Preview Modal -->
    <div v-if="preview" class="admin-modal-overlay" @click.self="preview = null">
      <div class="admin-modal max-w-3xl">
        <div class="admin-modal-header">
          <h3 class="text-lg font-headings font-bold">Story Preview</h3>
          <button @click="preview = null" class="admin-btn admin-btn-outline admin-btn-sm">✕</button>
        </div>
        <div class="admin-modal-body">
          <img v-if="preview.featuredImage" :src="preview.featuredImage" class="w-full h-48 object-cover rounded-xl mb-4" />
          <h1 class="text-2xl font-bold mb-1">{{ preview.title }}</h1>
          <div class="flex items-center gap-2 text-sm text-gray-400 mb-4">
            <span>{{ preview.authorName }}</span>
            <span>·</span>
            <span>{{ preview.authorCountry }}</span>
            <span>·</span>
            <span>{{ formatDate(preview.publishedAt) }}</span>
          </div>
          <div class="prose max-w-none" v-html="preview.content"></div>
        </div>
        <div class="admin-modal-footer">
          <router-link :to="`/stories/${preview.slug}`" target="_blank" class="admin-btn admin-btn-primary">View on Site ↗</router-link>
          <router-link :to="`/admin/stories/${preview.id}/edit`" class="admin-btn admin-btn-outline">Edit Story</router-link>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { adminApi } from '@/api/admin'
import AdminLayout from '@/components/layout/AdminLayout.vue'

const stories = ref([])
const search = ref('')
const sort = ref('newest')
const preview = ref(null)
let searchTimer = null

function formatDate(d) { if (!d) return ''; try { return new Date(d).toLocaleDateString('en-US', { month: 'short', day: 'numeric', year: 'numeric' }) } catch { return d } }
function formatCat(c) { if (!c) return ''; return c.replace(/_/g, ' ').replace(/\b\w/g, c => c.toUpperCase()) }
function debouncedSearch() { clearTimeout(searchTimer); searchTimer = setTimeout(fetchData, 300) }

async function fetchData() {
  try {
    const p = { status: 'PUBLISHED', page: 0, size: 50 }
    if (search.value) p.search = search.value
    const r = await adminApi.getStories(p)
    stories.value = r.data.content || r.data || []
    if (!Array.isArray(stories.value)) stories.value = []
  } catch {}
}

function previewStory(s) { preview.value = s }

async function unpublishStory(s) {
  if (!confirm(`Unpublish "${s.title}"? It will no longer be visible on the site.`)) return
  try { await adminApi.unpublishStory(s.id); fetchData() } catch { alert('Failed') }
}

async function toggleFeatured(s) {
  try { const r = await adminApi.featureStory(s.id); s.isFeatured = r.data?.data?.isFeatured ?? !s.isFeatured } catch {}
}

async function archiveStory(s) {
  if (!confirm(`Archive "${s.title}"?`)) return
  try { await adminApi.archiveStory(s.id); fetchData() } catch { alert('Failed') }
}

onMounted(fetchData)
</script>
