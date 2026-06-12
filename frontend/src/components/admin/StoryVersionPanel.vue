<template>
  <div class="bg-white rounded-xl shadow border border-gray-200 overflow-hidden">
    <div class="px-4 py-3 bg-gray-50 border-b border-gray-200">
      <h3 class="font-headings font-bold text-gray-900 text-sm">Version History</h3>
    </div>
    <div v-if="loading" class="p-4 text-center text-sm text-gray-400">Loading versions...</div>
    <div v-else-if="!versions.length" class="p-4 text-center text-sm text-gray-400">No versions yet</div>
    <div v-else class="divide-y divide-gray-100 max-h-96 overflow-y-auto">
      <div v-for="v in versions" :key="v.id" class="p-3 hover:bg-gray-50 cursor-pointer transition-colors" @click="previewVersion(v)">
        <div class="flex items-center justify-between mb-1">
          <span class="text-xs font-bold font-mono text-[#1E3A8A]">v{{ v.versionNumber }}</span>
          <span class="text-xs text-gray-400">{{ formatDate(v.modifiedAt) }}</span>
        </div>
        <p class="text-xs text-gray-500 truncate">{{ v.title }}</p>
      </div>
    </div>
    <!-- Preview Modal -->
    <div v-if="previewing" class="admin-modal-overlay" @click.self="previewing = null">
      <div class="admin-modal max-w-3xl">
        <div class="admin-modal-header">
          <div><h3 class="text-lg font-headings font-bold">Version {{ previewing.versionNumber }}</h3><p class="text-xs text-gray-400">{{ formatDate(previewing.modifiedAt) }}</p></div>
          <button @click="previewing = null" class="admin-btn admin-btn-outline admin-btn-sm">✕</button>
        </div>
        <div class="admin-modal-body">
          <h2 class="text-xl font-bold mb-4">{{ previewing.title }}</h2>
          <div class="prose prose-sm max-w-none border rounded-lg p-4 bg-gray-50 max-h-96 overflow-y-auto" v-html="previewing.content"></div>
        </div>
        <div class="admin-modal-footer">
          <button @click="restoreVersion(previewing)" class="admin-btn admin-btn-primary" :disabled="restoring">
            {{ restoring ? 'Restoring...' : 'Restore This Version' }}
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { adminApi } from '@/api/admin'

const props = defineProps({ storyId: String })
const versions = ref([])
const loading = ref(true)
const previewing = ref(null)
const restoring = ref(false)

function formatDate(d) {
  if (!d) return ''
  try { return new Date(d).toLocaleDateString('en-US', { year: 'numeric', month: 'short', day: 'numeric', hour: '2-digit', minute: '2-digit' }) } catch { return d }
}

async function fetchVersions() {
  try {
    const r = await adminApi.getStoryVersions(props.storyId)
    versions.value = r.data?.content || r.data || []
  } catch {} finally { loading.value = false }
}

function previewVersion(v) { previewing.value = v }

async function restoreVersion(v) {
  if (!confirm(`Restore story to version ${v.versionNumber}? This creates a new version snapshot first.`)) return
  restoring.value = true
  try {
    await adminApi.restoreStoryVersion(props.storyId, v.id)
    previewing.value = null
    alert('Story restored. The page will reload to show restored content.')
    window.location.reload()
  } catch { alert('Failed to restore version') }
  finally { restoring.value = false }
}

onMounted(fetchVersions)
</script>
