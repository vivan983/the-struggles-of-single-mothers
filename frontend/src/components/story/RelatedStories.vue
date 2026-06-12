<template>
  <section v-if="stories.length" class="py-16 md:py-20 bg-gray-50" aria-labelledby="related-heading">
    <div class="container-custom">
      <div class="text-center mb-10">
        <p class="text-[#F59E0B] font-semibold text-sm uppercase tracking-wider mb-2">Discover More</p>
        <h2 id="related-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">
          You May Also Like
        </h2>
        <p class="text-gray-500 max-w-lg mx-auto">
          Explore more inspiring journeys from single mothers around the world.
        </p>
      </div>

      <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-6 max-w-6xl mx-auto">
        <article
          v-for="s in stories"
          :key="s.id"
          class="related-card group bg-white rounded-2xl overflow-hidden border border-gray-100 shadow-md hover:shadow-xl hover:-translate-y-1 transition-all duration-300"
        >
          <!-- Story Image -->
          <div class="relative h-48 overflow-hidden bg-gray-100">
            <img
              v-if="s.featuredImage"
              :src="s.featuredImage"
              :alt="s.title"
              class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500"
              loading="lazy"
            />
            <div v-else class="w-full h-full flex items-center justify-center text-4xl bg-gradient-to-br from-[#1E3A8A]/5 to-purple-100/30">
              📖
            </div>
            <!-- Category badge -->
            <span class="absolute top-3 left-3 px-2.5 py-1 bg-white/90 backdrop-blur-sm text-[#1E3A8A] text-xs font-bold rounded-full shadow-sm">
              {{ formatCategory(s.category) }}
            </span>
          </div>

          <!-- Content -->
          <div class="p-5">
            <h3 class="font-headings font-bold text-gray-900 mb-2 line-clamp-2 group-hover:text-[#1E3A8A] transition-colors">
              {{ s.title }}
            </h3>
            <p class="text-sm text-gray-500 line-clamp-2 mb-4 leading-relaxed">
              {{ s.excerpt || stripHtml(s.content)?.substring(0, 120) || 'Read this inspiring story...' }}
            </p>

            <div class="flex items-center justify-between">
              <span class="text-xs text-gray-400">
                {{ s.authorName || 'Anonymous' }}
                <span v-if="s.authorCountry"> · {{ s.authorCountry }}</span>
              </span>
              <router-link
                :to="`/stories/${s.slug}`"
                class="inline-flex items-center gap-1.5 text-sm font-semibold text-[#1E3A8A] hover:text-[#F59E0B] transition-colors group/btn"
              >
                Read More
                <svg class="w-4 h-4 transition-transform group-hover/btn:translate-x-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 8l4 4m0 0l-4 4m4-4H3" />
                </svg>
              </router-link>
            </div>
          </div>
        </article>
      </div>
    </div>
  </section>
</template>

<script setup>
defineProps({
  stories: { type: Array, default: () => [] }
})

function formatCategory(cat) {
  if (!cat) return 'Story'
  return cat.replace(/_/g, ' ').replace(/\b\w/g, c => c.toUpperCase())
}

function stripHtml(html) {
  if (!html) return ''
  const tmp = document.createElement('div')
  tmp.innerHTML = html
  return tmp.textContent || tmp.innerText || ''
}
</script>
