<template>
  <div
    class="fixed top-0 left-0 right-0 z-50 h-1 bg-transparent"
    role="progressbar"
    :aria-valuenow="Math.round(progress)"
    aria-valuemin="0"
    aria-valuemax="100"
    aria-label="Reading progress"
  >
    <div
      class="h-full bg-gradient-to-r from-[#1E3A8A] to-[#F59E0B] transition-all duration-150 ease-out rounded-r-full"
      :style="{ width: progress + '%' }"
    />
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'

const progress = ref(0)

let ticking = false

function updateProgress() {
  const scrollTop = window.scrollY || document.documentElement.scrollTop
  const docHeight = document.documentElement.scrollHeight - document.documentElement.clientHeight
  if (docHeight <= 0) {
    progress.value = 0
  } else {
    progress.value = Math.min(100, Math.max(0, (scrollTop / docHeight) * 100))
  }
}

function onScroll() {
  if (!ticking) {
    requestAnimationFrame(() => {
      updateProgress()
      ticking = false
    })
    ticking = true
  }
}

onMounted(() => {
  updateProgress()
  window.addEventListener('scroll', onScroll, { passive: true })
})

onUnmounted(() => {
  window.removeEventListener('scroll', onScroll)
})
</script>
