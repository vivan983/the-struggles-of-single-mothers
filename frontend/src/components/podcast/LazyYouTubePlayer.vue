<template>
  <div ref="containerRef" class="lazy-player relative w-full h-full">
    <!-- Not yet visible: show thumbnail -->
    <div v-if="!shouldLoad" class="w-full h-full relative cursor-pointer" @click="loadPlayer">
      <img
        v-if="thumbnailSrc"
        :src="thumbnailSrc"
        :alt="title || 'Video thumbnail'"
        class="w-full h-full object-cover"
        loading="lazy"
        @error="thumbFailed = true"
      />
      <div v-else class="w-full h-full flex items-center justify-center bg-gradient-to-br from-gray-800 to-gray-900 text-6xl">
        🎙️
      </div>
      <!-- Play button overlay -->
      <div class="absolute inset-0 bg-black/20 hover:bg-black/40 transition-all flex items-center justify-center group">
        <div class="w-16 h-16 bg-[#FF0000]/90 rounded-full flex items-center justify-center shadow-2xl group-hover:scale-110 group-hover:bg-[#FF0000] transition-all">
          <svg class="w-7 h-7 text-white ml-1" fill="currentColor" viewBox="0 0 24 24"><path d="M8 5v14l11-7z"/></svg>
        </div>
      </div>
      <!-- Duration badge -->
      <span v-if="duration" class="absolute bottom-3 right-3 px-2.5 py-1 bg-black/75 backdrop-blur-sm text-white text-xs font-medium rounded-lg">{{ duration }}</span>
    </div>

    <!-- Visible: load iframe -->
    <div v-else class="w-full h-full relative">
      <div v-if="loading" class="w-full h-full flex items-center justify-center bg-black">
        <div class="flex flex-col items-center gap-3">
          <div class="w-10 h-10 border-3 border-white/30 border-t-white rounded-full animate-spin" />
          <span class="text-white/60 text-sm">Loading player...</span>
        </div>
      </div>
      <iframe
        v-show="!loadError"
        :src="embedSrc"
        class="w-full h-full"
        style="border: none;"
        allowfullscreen
        allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share; fullscreen"
        :title="title || 'YouTube video player'"
        @load="onLoad"
        @error="onError"
        referrerpolicy="strict-origin-when-cross-origin"
      />
      <!-- Error fallback -->
      <div v-if="loadError" class="w-full h-full flex items-center justify-center bg-gray-900 p-6">
        <div class="text-center max-w-sm">
          <div class="w-14 h-14 mx-auto mb-4 rounded-2xl bg-red-500/20 flex items-center justify-center">
            <svg class="w-7 h-7 text-red-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-2.5L13.732 4c-.77-.833-1.964-.833-2.732 0L4.082 16.5c-.77.833.192 2.5 1.732 2.5z" />
            </svg>
          </div>
          <h4 class="text-white font-headings font-bold mb-2">Video Unavailable</h4>
          <p class="text-gray-400 text-sm mb-4">{{ errorMessage }}</p>
          <a
            v-if="watchUrl"
            :href="watchUrl"
            target="_blank"
            rel="noopener noreferrer"
            class="inline-flex items-center gap-1.5 px-5 py-2.5 bg-[#FF0000] text-white text-sm font-semibold rounded-xl hover:bg-red-600 transition-all"
          >
            <svg class="w-4 h-4" fill="currentColor" viewBox="0 0 24 24"><path d="M19.615 3.184c-3.604-.246-11.631-.245-15.23 0-3.897.266-4.356 2.62-4.385 8.816.029 6.185.484 8.549 4.385 8.816 3.6.245 11.626.246 15.23 0 3.897-.266 4.356-2.62 4.385-8.816-.029-6.185-.484-8.549-4.385-8.816zm-10.615 12.816v-8l8 3.993-8 4.007z"/></svg>
            Watch on YouTube
          </a>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted } from 'vue'

const props = defineProps({
  videoId: { type: String, required: true },
  title: { type: String, default: '' },
  thumbnailUrl: { type: String, default: '' },
  embedUrl: { type: String, default: '' },
  autoplay: { type: Boolean, default: false },
  duration: { type: String, default: '' }
})

const emit = defineEmits(['load', 'error'])

const containerRef = ref(null)
const shouldLoad = ref(false)
const loading = ref(true)
const loadError = ref(false)
const errorMessage = ref('This video cannot be played. It may be private, deleted, or unavailable.')
const thumbFailed = ref(false)
let observer = null

const thumbnailSrc = computed(() => {
  if (thumbFailed.value) return ''
  if (props.thumbnailUrl) return props.thumbnailUrl
  if (props.videoId) return `https://img.youtube.com/vi/${props.videoId}/hqdefault.jpg`
  return ''
})

const embedSrc = computed(() => {
  if (props.embedUrl) {
    const url = props.embedUrl
    if (props.autoplay && !url.includes('autoplay=1')) {
      return url + (url.includes('?') ? '&' : '?') + 'autoplay=1'
    }
    return url
  }
  let url = `https://www.youtube.com/embed/${props.videoId}`
  if (props.autoplay) url += '?autoplay=1'
  return url
})

const watchUrl = computed(() => {
  return `https://www.youtube.com/watch?v=${props.videoId}`
})

function loadPlayer() {
  shouldLoad.value = true
  loading.value = true
  loadError.value = false
}

function onLoad() {
  loading.value = false
  loadError.value = false
  emit('load')
}

function onError() {
  loading.value = false
  loadError.value = true
  errorMessage.value = 'This video failed to load. It may have been removed, set to private, or your browser may be blocking YouTube content.'
  emit('error')
}

onMounted(() => {
  // Use Intersection Observer to lazy-load iframe when the player approaches viewport
  if (containerRef.value) {
    observer = new IntersectionObserver(
      (entries) => {
        if (entries[0].isIntersecting) {
          loadPlayer()
          observer.disconnect()
        }
      },
      { rootMargin: '200px', threshold: 0.01 }
    )
    observer.observe(containerRef.value)
  }
})

onUnmounted(() => {
  if (observer) observer.disconnect()
})
</script>

<style scoped>
.border-3 {
  border-width: 3px;
}
</style>
