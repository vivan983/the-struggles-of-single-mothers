<template>
  <div class="youtube-embed relative w-full h-full bg-black">
    <!-- Loading state -->
    <div v-if="loading && !loadError" class="absolute inset-0 flex items-center justify-center bg-black z-10">
      <div class="flex flex-col items-center gap-3">
        <div class="w-12 h-12 border-3 border-white/30 border-t-[#FF0000] rounded-full animate-spin" />
        <span class="text-white/60 text-sm">Loading video...</span>
      </div>
    </div>

    <!-- iframe -->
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
    <div v-if="loadError" class="absolute inset-0 flex items-center justify-center bg-gray-900 p-8 z-10">
      <div class="text-center max-w-md">
        <div class="w-16 h-16 mx-auto mb-4 rounded-2xl bg-red-500/20 flex items-center justify-center">
          <svg class="w-8 h-8 text-red-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-2.5L13.732 4c-.77-.833-1.964-.833-2.732 0L4.082 16.5c-.77.833.192 2.5 1.732 2.5z" />
          </svg>
        </div>
        <h3 class="text-white font-headings font-bold text-lg mb-2">Video Cannot Be Played</h3>
        <p class="text-gray-400 text-sm mb-6 leading-relaxed">{{ errorMessage }}</p>
        <div class="flex flex-col sm:flex-row gap-3 justify-center">
          <button
            @click="retry"
            class="inline-flex items-center justify-center gap-2 px-5 py-2.5 bg-white/10 text-white text-sm font-semibold rounded-xl hover:bg-white/20 transition-all border border-white/20"
          >
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15"/></svg>
            Retry
          </button>
          <a
            v-if="watchUrl"
            :href="watchUrl"
            target="_blank"
            rel="noopener noreferrer"
            class="inline-flex items-center justify-center gap-1.5 px-5 py-2.5 bg-[#FF0000] text-white text-sm font-semibold rounded-xl hover:bg-red-600 transition-all"
          >
            <svg class="w-4 h-4" fill="currentColor" viewBox="0 0 24 24"><path d="M19.615 3.184c-3.604-.246-11.631-.245-15.23 0-3.897.266-4.356 2.62-4.385 8.816.029 6.185.484 8.549 4.385 8.816 3.6.245 11.626.246 15.23 0 3.897-.266 4.356-2.62 4.385-8.816-.029-6.185-.484-8.549-4.385-8.816zm-10.615 12.816v-8l8 3.993-8 4.007z"/></svg>
            Watch on YouTube
          </a>
        </div>
        <p class="text-gray-500 text-xs mt-4">The video may be private, deleted, or not available in your region.</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

const props = defineProps({
  videoId: { type: String, required: true },
  title: { type: String, default: '' },
  embedUrl: { type: String, default: '' },
  autoplay: { type: Boolean, default: false }
})

const emit = defineEmits(['load', 'error'])

const loading = ref(true)
const loadError = ref(false)
const errorMessage = ref('')

const embedSrc = computed(() => {
  if (props.embedUrl) {
    const url = props.embedUrl
    if (props.autoplay && !url.includes('autoplay=1')) {
      return url + (url.includes('?') ? '&' : '?') + 'autoplay=1&origin=' + encodeURIComponent(window.location.origin)
    }
    if (!url.includes('origin=')) {
      return url + (url.includes('?') ? '&' : '?') + 'origin=' + encodeURIComponent(window.location.origin)
    }
    return url
  }
  let url = `https://www.youtube.com/embed/${props.videoId}?origin=${encodeURIComponent(window.location.origin)}`
  if (props.autoplay) url += '&autoplay=1'
  return url
})

const watchUrl = computed(() => {
  return `https://www.youtube.com/watch?v=${props.videoId}`
})

function onLoad() {
  loading.value = false
  loadError.value = false
  emit('load')
}

function onError() {
  loading.value = false
  loadError.value = true
  errorMessage.value = 'This video could not be loaded. It may have been removed, set to private, blocked by your browser\'s content settings, or not available in your region.'
  emit('error')
}

function retry() {
  loadError.value = false
  loading.value = true
}
</script>

<style scoped>
.border-3 {
  border-width: 3px;
}
</style>
