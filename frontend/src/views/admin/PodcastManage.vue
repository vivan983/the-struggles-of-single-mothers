<template>
  <AdminLayout>
    <div class="flex items-center justify-between mb-6">
      <div><h1 class="text-2xl font-headings font-bold">Podcast</h1><p class="text-sm" style="color:var(--text-secondary)">Videos synced from YouTube — {{ syncStatus }}</p></div>
      <div class="flex gap-2">
        <button @click="syncNow" class="admin-btn admin-btn-outline" :disabled="syncing">{{ syncing ? 'Syncing...' : 'Sync Now' }}</button>
        <span v-if="liveStream" class="admin-badge badge-pending flex items-center gap-1"><span class="w-2 h-2 rounded-full bg-red-500 animate-pulse"/>LIVE</span>
      </div>
    </div>
    <div class="admin-card overflow-x-auto">
      <table class="admin-table" v-if="episodes.length">
        <thead><tr><th>Thumbnail</th><th>Title</th><th>Published</th><th>Duration</th><th>Views</th><th>Source</th><th class="text-right">Actions</th></tr></thead>
        <tbody>
          <tr v-for="ep in episodes" :key="ep.youtubeVideoId || ep.id">
            <td><img v-if="ep.thumbnailUrl" :src="ep.thumbnailUrl" class="w-24 h-auto rounded" :alt="ep.title" /></td>
            <td class="max-w-[250px]"><div class="text-sm font-semibold line-clamp-2">{{ ep.title }}</div></td>
            <td class="text-sm whitespace-nowrap">{{ formatDate(ep.publishedAt) }}</td>
            <td class="text-sm">{{ ep.duration || '—' }}</td>
            <td class="text-sm">{{ ep.viewCount || 0 }}</td>
            <td><span class="text-xs" :class="ep._source === 'rss' ? 'text-emerald-500' : 'text-blue-500'">{{ ep._source || 'db' }}</span></td>
            <td class="text-right">
              <button @click="openYoutube(ep)" class="admin-btn admin-btn-outline admin-btn-sm">Watch</button>
            </td>
          </tr>
        </tbody>
      </table>
      <div v-else class="text-center py-12" style="color:var(--text-secondary)"><div class="text-4xl mb-3">🎙️</div>Loading from YouTube...</div>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from '@/api/axios'
import AdminLayout from '@/components/layout/AdminLayout.vue'

const episodes = ref([]); const liveStream = ref(null); const syncing = ref(false)
const syncStatus = ref('Connected via RSS')

function formatDate(d) { if (!d) return ''; try { return new Date(d).toLocaleDateString('en-US', { month: 'short', day: 'numeric', year: 'numeric' }) } catch { return d } }
function openYoutube(ep) { window.open(`https://www.youtube.com/watch?v=${ep.youtubeVideoId}`, '_blank') }

async function fetchData() {
  try {
    const [vRes, lRes] = await Promise.all([
      axios.get('/public/youtube/videos', { params: { page: 0, size: 50 } }),
      axios.get('/public/youtube/live').catch(() => ({ data: null }))
    ])
    episodes.value = vRes.data.content || []
    liveStream.value = lRes.data
    const src = episodes.value[0]?._source
    syncStatus.value = src === 'rss' ? 'RSS feed (15 min cache)' : 'YouTube API (full sync)'
  } catch { episodes.value = [] }
}
async function syncNow() { syncing.value = true; try { await fetchData() } finally { syncing.value = false } }
onMounted(fetchData)
</script>
