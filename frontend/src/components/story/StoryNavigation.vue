<template>
  <nav v-if="hasNavigation" class="story-nav" aria-label="Story navigation">
    <div class="container-custom max-w-4xl">
      <div class="flex flex-col sm:flex-row gap-4 sm:gap-0 sm:justify-between">
        <!-- Previous Story -->
        <router-link
          v-if="previous"
          :to="`/stories/${previous.slug}`"
          class="nav-link group"
          @click="scrollToTop"
        >
          <div class="flex items-center gap-3">
            <div class="flex-shrink-0 w-10 h-10 rounded-xl bg-[#1E3A8A]/10 flex items-center justify-center group-hover:bg-[#1E3A8A]/20 transition-colors">
              <svg class="w-5 h-5 text-[#1E3A8A]" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 19l-7-7 7-7" />
              </svg>
            </div>
            <div class="min-w-0">
              <p class="text-xs font-semibold text-[#1E3A8A] uppercase tracking-wide">Previous Story</p>
              <p class="text-sm font-medium text-gray-900 line-clamp-1 group-hover:text-[#1E3A8A] transition-colors">
                {{ previous.title }}
              </p>
            </div>
          </div>
        </router-link>

        <div v-else class="hidden sm:block" />

        <!-- Next Story -->
        <router-link
          v-if="next"
          :to="`/stories/${next.slug}`"
          class="nav-link group sm:text-right"
          @click="scrollToTop"
        >
          <div class="flex items-center gap-3 sm:flex-row-reverse">
            <div class="flex-shrink-0 w-10 h-10 rounded-xl bg-[#1E3A8A]/10 flex items-center justify-center group-hover:bg-[#1E3A8A]/20 transition-colors">
              <svg class="w-5 h-5 text-[#1E3A8A]" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7" />
              </svg>
            </div>
            <div class="min-w-0">
              <p class="text-xs font-semibold text-[#1E3A8A] uppercase tracking-wide">Next Story</p>
              <p class="text-sm font-medium text-gray-900 line-clamp-1 group-hover:text-[#1E3A8A] transition-colors">
                {{ next.title }}
              </p>
            </div>
          </div>
        </router-link>
      </div>
    </div>
  </nav>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  previous: { type: Object, default: null },
  next: { type: Object, default: null }
})

const hasNavigation = computed(() => props.previous || props.next)

function scrollToTop() {
  window.scrollTo({ top: 0, behavior: 'smooth' })
}
</script>

<style scoped>
.story-nav {
  @apply py-6 bg-white border-t border-gray-100;
}

.nav-link {
  @apply flex-1 p-4 rounded-2xl hover:bg-gray-50 transition-all duration-200;
  @apply focus:outline-none focus-visible:ring-2 focus-visible:ring-[#1E3A8A] focus-visible:ring-offset-2;
}
</style>
