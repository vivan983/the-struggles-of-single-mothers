<template>
  <button
    class="floating-back-btn"
    :class="{ 'opacity-100 translate-y-0': visible, 'opacity-0 translate-y-4 pointer-events-none': !visible }"
    aria-label="Back to Resources"
    @click="goBack"
  >
    <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2.5" d="M10 19l-7-7m0 0l7-7m-7 7h18" />
    </svg>
    <span class="text-sm font-semibold">Back</span>
  </button>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const visible = ref(false)

let lastScrollY = 0
let ticking = false

function onScroll() {
  if (!ticking) {
    requestAnimationFrame(() => {
      const currentScrollY = window.scrollY
      // Show when scrolling down past 300px, hide when at the very top
      visible.value = currentScrollY > 300
      lastScrollY = currentScrollY
      ticking = false
    })
    ticking = true
  }
}

function goBack() {
  // Save current reading position for this story
  const slug = window.location.pathname.split('/stories/')[1]
  if (slug) {
    try {
      const positions = JSON.parse(localStorage.getItem('ssm_reading_positions') || '{}')
      positions[slug] = window.scrollY
      localStorage.setItem('ssm_reading_positions', JSON.stringify(positions))
    } catch { /* ignore */ }
  }
  router.push('/resources')
}

onMounted(() => {
  window.addEventListener('scroll', onScroll, { passive: true })
  // Check initial scroll position
  if (window.scrollY > 300) visible.value = true
})

onUnmounted(() => {
  window.removeEventListener('scroll', onScroll)
})
</script>

<style scoped>
.floating-back-btn {
  @apply fixed bottom-6 right-6 z-40 lg:hidden;
  @apply flex items-center gap-2 px-5 py-3;
  @apply bg-[#1E3A8A] text-white rounded-full shadow-xl shadow-blue-300/40;
  @apply transition-all duration-300 ease-out;
  @apply hover:shadow-2xl hover:scale-105 active:scale-95;
  @apply focus:outline-none focus-visible:ring-4 focus-visible:ring-blue-300 focus-visible:ring-offset-2;
  /* Large touch target: min 48px */
  min-height: 48px;
  min-width: 48px;
}
</style>
