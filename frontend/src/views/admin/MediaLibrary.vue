<template>
  <AdminLayout>
    <div class="flex items-center justify-between mb-6">
      <div>
        <h1 class="text-2xl font-headings font-bold">Media Library</h1>
        <p class="text-sm" style="color:var(--text-secondary)">{{ media.length }} files · Professional image management</p>
      </div>
      <button @click="$refs.uploadInput.click()" class="admin-btn admin-btn-primary">+ Upload Files</button>
      <input ref="uploadInput" type="file" multiple accept="image/*" class="hidden" @change="handleUpload" />
    </div>

    <div class="admin-card" v-if="media.length">
      <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-4">
        <div v-for="file in media" :key="file.id" class="group bg-white rounded-xl border border-gray-200 overflow-hidden hover:shadow-lg transition-all">
          <!-- Image Preview -->
          <div class="relative aspect-video bg-gray-100 cursor-pointer" @click="previewImage(file)">
            <img v-if="isImage(file)" :src="file.filePath" :alt="file.originalFileName" class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500" loading="lazy" />
            <div v-else class="w-full h-full flex items-center justify-center text-4xl">📄</div>
            <div class="absolute inset-0 bg-black/0 group-hover:bg-black/20 transition-colors flex items-center justify-center">
              <div class="w-12 h-12 rounded-full bg-white/80 backdrop-blur-sm flex items-center justify-center opacity-0 group-hover:opacity-100 transition-all shadow-lg">
                <svg class="w-5 h-5 text-gray-700" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0zM10 7v3m0 0v3m0-3h3m-3 0H7"/></svg>
              </div>
            </div>
          </div>

          <!-- Metadata -->
          <div class="p-3 space-y-1.5">
            <p class="text-xs font-semibold text-gray-900 truncate" :title="file.originalFileName">{{ file.originalFileName }}</p>
            <div class="flex items-center gap-2 text-xs text-gray-400">
              <span>{{ formatSize(file.fileSize) }}</span>
              <span v-if="file.width && file.height">· {{ file.width }}×{{ file.height }}</span>
            </div>
            <div class="text-xs text-gray-400">{{ formatDate(file.createdAt) }}</div>
          </div>

          <!-- Action Buttons -->
          <div class="px-3 pb-3 flex gap-1.5">
            <button @click="previewImage(file)" class="flex-1 px-2 py-1.5 text-xs font-semibold bg-gray-100 hover:bg-gray-200 rounded-lg transition-colors" title="View full size">🔍 View</button>
            <button @click="downloadFile(file)" class="px-2 py-1.5 text-xs font-semibold bg-blue-50 hover:bg-blue-100 text-blue-700 rounded-lg transition-colors" title="Download original HD">⬇ HD</button>
            <button @click="copyUrl(file)" class="px-2 py-1.5 text-xs font-semibold bg-green-50 hover:bg-green-100 text-green-700 rounded-lg transition-colors" title="Copy URL">📋</button>
            <button @click="deleteFile(file)" class="px-2 py-1.5 text-xs font-semibold bg-red-50 hover:bg-red-100 text-red-600 rounded-lg transition-colors" title="Delete">🗑</button>
          </div>
        </div>
      </div>
    </div>

    <div v-else class="admin-card text-center py-16" style="color:var(--text-secondary)">
      <div class="text-5xl mb-4">🖼️</div>
      <h3 class="text-lg font-semibold text-gray-900 mb-1">No media uploaded yet</h3>
      <p class="text-sm">Upload images to use in stories and across the platform</p>
    </div>

    <!-- Full-Screen Preview -->
    <div v-if="previewing" class="fixed inset-0 z-[200] bg-black/95 flex flex-col">
      <div class="flex items-center justify-between px-4 py-3 bg-black/80 text-white">
        <span class="text-sm font-semibold truncate">{{ previewing.originalFileName }}</span>
        <div class="flex items-center gap-2">
          <button @click="downloadFile(previewing)" class="px-3 py-1.5 bg-white/10 hover:bg-white/20 rounded-lg text-sm transition-colors">⬇ Download HD</button>
          <button @click="copyUrl(previewing)" class="px-3 py-1.5 bg-white/10 hover:bg-white/20 rounded-lg text-sm transition-colors">📋 Copy URL</button>
          <button @click="previewing = null" class="p-2 rounded-lg hover:bg-white/10 text-xl">✕</button>
        </div>
      </div>
      <div class="flex-1 flex items-center justify-center p-4">
        <img :src="previewing.filePath" :alt="previewing.originalFileName" class="max-w-full max-h-full object-contain" />
      </div>
      <div class="flex items-center gap-4 px-4 py-2 bg-black/80 text-xs text-white">
        <span>File: <strong>{{ previewing.originalFileName }}</strong></span>
        <span>Size: <strong>{{ formatSize(previewing.fileSize) }}</strong></span>
        <span v-if="previewing.width">Resolution: <strong>{{ previewing.width }}×{{ previewing.height }}</strong></span>
        <span>Uploaded: <strong>{{ formatDate(previewing.createdAt) }}</strong></span>
      </div>
    </div>

    <div v-if="uploading" class="mt-4 admin-card text-center py-4">
      <span class="animate-spin inline-block mr-2">⏳</span> Uploading files...
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { adminApi } from '@/api/admin'
import AdminLayout from '@/components/layout/AdminLayout.vue'

const media = ref([])
const uploading = ref(false)
const previewing = ref(null)

function isImage(f) { return f.mimeType?.startsWith('image/') || f.fileType === 'image' }
function formatSize(bytes) { if (!bytes) return ''; if (bytes < 1024) return bytes + ' B'; if (bytes < 1048576) return (bytes / 1024).toFixed(1) + ' KB'; return (bytes / 1048576).toFixed(2) + ' MB' }
function formatDate(d) { if (!d) return ''; try { return new Date(d).toLocaleDateString('en-US', { year: 'numeric', month: 'short', day: 'numeric' }) } catch { return d } }
function previewImage(f) { previewing.value = f }

function copyUrl(f) {
  const url = window.location.origin + '/api/v1' + f.filePath
  navigator.clipboard.writeText(url).then(() => {
    alert('URL copied to clipboard!')
  }).catch(() => {
    prompt('Copy this URL:', url)
  })
}

function downloadFile(f) {
  const url = f.filePath.startsWith('/') ? f.filePath : '/' + f.filePath
  const a = document.createElement('a')
  a.href = url
  a.download = f.originalFileName || 'download'
  a.target = '_blank'
  a.click()
}

async function fetchData() {
  try { const r = await adminApi.getMedia(); media.value = r.data.content || r.data || [] } catch {}
}

async function handleUpload(e) {
  const files = e.target.files; if (!files?.length) return
  uploading.value = true
  try {
    for (const f of files) { const fd = new FormData(); fd.append('file', f); await adminApi.uploadMedia(fd) }
    await fetchData()
  } catch { alert('Upload failed. Please try again.') }
  finally { uploading.value = false; e.target.value = '' }
}

async function deleteFile(f) {
  if (!confirm(`Permanently delete "${f.originalFileName}"?`)) return
  try { await adminApi.deleteMedia(f.id); if (previewing.value?.id === f.id) previewing.value = null; await fetchData() }
  catch { alert('Delete failed') }
}

onMounted(fetchData)
</script>
