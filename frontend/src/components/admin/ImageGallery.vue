<template>
  <div>
    <!-- Thumbnail Grid -->
    <div class="grid grid-cols-2 sm:grid-cols-3 md:grid-cols-4 gap-3">
      <div v-for="(img, i) in images" :key="i"
        class="relative group rounded-xl overflow-hidden border border-gray-200 bg-gray-100 aspect-square cursor-pointer hover:shadow-lg transition-all"
        @click="openViewer(i)">
        <img :src="img.url" :alt="img.fileName || 'Image ' + (i + 1)" class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-300" loading="lazy" />
        <div class="absolute inset-0 bg-black/0 group-hover:bg-black/20 transition-colors flex items-end">
          <span class="text-xs text-white bg-black/50 px-2 py-1 rounded-tl-lg opacity-0 group-hover:opacity-100 transition-opacity">{{ img.fileName || 'Photo ' + (i + 1) }}</span>
        </div>
      </div>
    </div>

    <!-- Empty State -->
    <div v-if="!images.length" class="text-center py-8 text-gray-400 text-sm">No images available</div>

    <!-- Full-Screen Viewer -->
    <Teleport to="body">
      <div v-if="viewerOpen" class="fixed inset-0 z-[200] bg-black/95 flex flex-col" @keydown="onKeydown" tabindex="0" ref="viewerRef">
        <!-- Top Bar -->
        <div class="flex items-center justify-between px-4 py-3 bg-black/80 text-white">
          <div class="flex items-center gap-4 min-w-0">
            <span class="text-sm font-semibold">{{ currentIndex + 1 }} / {{ images.length }}</span>
            <span class="text-sm text-gray-400 truncate hidden sm:inline">{{ currentImage.fileName || 'Image' }}</span>
          </div>
          <div class="flex items-center gap-2">
            <button @click="zoomOut" class="p-2 rounded-lg hover:bg-white/10 transition-colors" title="Zoom Out">
              <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><circle cx="11" cy="11" r="8"/><path stroke-linecap="round" stroke-linejoin="round" d="M21 21l-4.3-4.3M8 11h6"/></svg>
            </button>
            <button @click="zoomIn" class="p-2 rounded-lg hover:bg-white/10 transition-colors" title="Zoom In">
              <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><circle cx="11" cy="11" r="8"/><path stroke-linecap="round" stroke-linejoin="round" d="M21 21l-4.3-4.3M11 8v6m-3-3h6"/></svg>
            </button>
            <button @click="resetZoom" class="p-2 rounded-lg hover:bg-white/10 transition-colors text-xs font-bold" title="Reset">1:1</button>
            <div class="w-px h-6 bg-white/20 mx-1" />
            <button @click="downloadImage" class="p-2 rounded-lg hover:bg-white/10 transition-colors" title="Download Original HD">
              <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" d="M4 16v1a3 3 0 003 3h10a3 3 0 003-3v-1m-4-4l-4 4m0 0l-4-4m4 4V4"/></svg>
            </button>
            <button @click="copyUrl" class="p-2 rounded-lg hover:bg-white/10 transition-colors" title="Copy Image URL">
              <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" d="M13.828 10.172a4 4 0 00-5.656 0l-4 4a4 4 0 105.656 5.656l1.102-1.101m-.758-4.899a4 4 0 005.656 0l4-4a4 4 0 00-5.656-5.656l-1.1 1.1"/></svg>
            </button>
            <button v-if="allowDelete" @click="deleteCurrent" class="p-2 rounded-lg hover:bg-red-500/30 transition-colors text-red-400" title="Delete Image">
              <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"/></svg>
            </button>
            <div class="w-px h-6 bg-white/20 mx-1" />
            <button @click="closeViewer" class="p-2 rounded-lg hover:bg-white/10 transition-colors" title="Close (Esc)">
              <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"/></svg>
            </button>
          </div>
        </div>

        <!-- Image Area -->
        <div class="flex-1 flex items-center justify-center overflow-hidden relative" @click.self="closeViewer">
          <!-- Prev Arrow -->
          <button v-if="images.length > 1" @click.stop="prevImage"
            class="absolute left-4 z-10 w-12 h-12 rounded-full bg-white/10 hover:bg-white/25 backdrop-blur-sm flex items-center justify-center transition-colors text-white">
            <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 19l-7-7 7-7"/></svg>
          </button>
          <!-- Next Arrow -->
          <button v-if="images.length > 1" @click.stop="nextImage"
            class="absolute right-4 z-10 w-12 h-12 rounded-full bg-white/10 hover:bg-white/25 backdrop-blur-sm flex items-center justify-center transition-colors text-white">
            <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7"/></svg>
          </button>

          <div class="w-full h-full flex items-center justify-center p-8" @mousedown="startDrag" @mousemove="onDrag" @mouseup="endDrag" @wheel.prevent="onWheel">
            <img :src="currentImage.url" :alt="currentImage.fileName || 'Full size preview'"
              class="max-w-full max-h-full select-none transition-transform duration-75"
              :style="{ transform: `scale(${scale}) translate(${translateX}px, ${translateY}px)`, cursor: scale > 1 ? 'grab' : 'default' }"
              ref="mainImage" />
          </div>
        </div>

        <!-- Bottom Metadata Bar -->
        <div class="flex items-center gap-4 px-4 py-2 bg-black/80 text-white text-xs">
          <span v-if="currentImage.fileName"><strong>File:</strong> {{ currentImage.fileName }}</span>
          <span v-if="currentImage.fileSize"><strong>Size:</strong> {{ formatSize(currentImage.fileSize) }}</span>
          <span v-if="currentImage.width && currentImage.height"><strong>Resolution:</strong> {{ currentImage.width }} × {{ currentImage.height }}</span>
          <span v-if="currentImage.uploadDate"><strong>Uploaded:</strong> {{ formatDate(currentImage.uploadDate) }}</span>
        </div>
      </div>
    </Teleport>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted } from 'vue'

const props = defineProps({
  images: { type: Array, default: () => [] },
  allowDelete: { type: Boolean, default: false }
})

const emit = defineEmits(['delete'])

const viewerOpen = ref(false)
const currentIndex = ref(0)
const scale = ref(1)
const translateX = ref(0)
const translateY = ref(0)
const isDragging = ref(false)
const dragStart = ref({ x: 0, y: 0 })
const posStart = ref({ x: 0, y: 0 })
const viewerRef = ref(null)
const mainImage = ref(null)

const currentImage = computed(() => props.images[currentIndex.value] || {})

function openViewer(index) { currentIndex.value = index; scale.value = 1; translateX.value = 0; translateY.value = 0; viewerOpen.value = true; document.body.style.overflow = 'hidden' }
function closeViewer() { viewerOpen.value = false; document.body.style.overflow = '' }
function prevImage() { if (currentIndex.value > 0) { currentIndex.value--; resetZoom() } }
function nextImage() { if (currentIndex.value < props.images.length - 1) { currentIndex.value++; resetZoom() } }
function zoomIn() { scale.value = Math.min(scale.value + 0.5, 5) }
function zoomOut() { scale.value = Math.max(scale.value - 0.5, 0.5) }
function resetZoom() { scale.value = 1; translateX.value = 0; translateY.value = 0 }

function startDrag(e) { if (scale.value <= 1) return; isDragging.value = true; dragStart.value = { x: e.clientX, y: e.clientY }; posStart.value = { x: translateX.value, y: translateY.value } }
function onDrag(e) { if (!isDragging.value) return; translateX.value = posStart.value.x + (e.clientX - dragStart.value.x); translateY.value = posStart.value.y + (e.clientY - dragStart.value.y) }
function endDrag() { isDragging.value = false }

function onWheel(e) {
  const delta = e.deltaY > 0 ? -0.25 : 0.25
  scale.value = Math.max(0.5, Math.min(5, scale.value + delta))
}

function downloadImage() {
  const a = document.createElement('a'); a.href = currentImage.value.url; a.download = currentImage.value.fileName || 'image'; a.click()
}

async function copyUrl() {
  try { await navigator.clipboard.writeText(currentImage.value.url); alert('URL copied!') } catch { prompt('Copy this URL:', currentImage.value.url) }
}

function deleteCurrent() {
  if (confirm('Delete this image?')) { emit('delete', currentIndex.value); if (props.images.length <= 1) closeViewer(); else nextImage() }
}

function onKeydown(e) {
  if (e.key === 'Escape') closeViewer()
  if (e.key === 'ArrowLeft') prevImage()
  if (e.key === 'ArrowRight') nextImage()
  if (e.key === '+') zoomIn()
  if (e.key === '-') zoomOut()
}

function formatSize(bytes) { if (!bytes) return ''; if (bytes < 1024) return bytes + ' B'; if (bytes < 1048576) return (bytes / 1024).toFixed(1) + ' KB'; return (bytes / 1048576).toFixed(1) + ' MB' }
function formatDate(d) { if (!d) return ''; try { return new Date(d).toLocaleDateString('en-US', { year: 'numeric', month: 'short', day: 'numeric' }) } catch { return d } }

onMounted(() => { if (viewerRef.value) viewerRef.value.focus() })
</script>
