<template>
  <section class="py-12 md:py-16 bg-white" aria-label="Story actions">
    <div class="container-custom max-w-4xl">
      <div class="grid grid-cols-1 sm:grid-cols-3 gap-4">
        <!-- Back to Resources -->
        <router-link
          to="/resources"
          class="footer-action group"
          aria-label="Back to Resources"
        >
          <div class="flex items-center gap-3">
            <div class="w-12 h-12 rounded-xl bg-[#1E3A8A]/10 flex items-center justify-center flex-shrink-0 group-hover:bg-[#1E3A8A]/20 transition-colors">
              <svg class="w-5 h-5 text-[#1E3A8A]" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10 19l-7-7m0 0l7-7m-7 7h18" />
              </svg>
            </div>
            <div>
              <p class="font-semibold text-gray-900 group-hover:text-[#1E3A8A] transition-colors">Back to Resources</p>
              <p class="text-xs text-gray-500">Discover more stories</p>
            </div>
          </div>
        </router-link>

        <!-- Share Your Story -->
        <router-link
          to="/share-your-story"
          class="footer-action group"
          aria-label="Share Your Story"
        >
          <div class="flex items-center gap-3">
            <div class="w-12 h-12 rounded-xl bg-[#F59E0B]/10 flex items-center justify-center flex-shrink-0 group-hover:bg-[#F59E0B]/20 transition-colors">
              <svg class="w-5 h-5 text-[#F59E0B]" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z" />
              </svg>
            </div>
            <div>
              <p class="font-semibold text-gray-900 group-hover:text-[#F59E0B] transition-colors">Share Your Story</p>
              <p class="text-xs text-gray-500">Inspire the community</p>
            </div>
          </div>
        </router-link>

        <!-- Explore Success Stories -->
        <router-link
          to="/success-stories"
          class="footer-action group"
          aria-label="Explore Success Stories"
        >
          <div class="flex items-center gap-3">
            <div class="w-12 h-12 rounded-xl bg-green-500/10 flex items-center justify-center flex-shrink-0 group-hover:bg-green-500/20 transition-colors">
              <svg class="w-5 h-5 text-green-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
            </div>
            <div>
              <p class="font-semibold text-gray-900 group-hover:text-green-600 transition-colors">Explore Success Stories</p>
              <p class="text-xs text-gray-500">Triumphs worth celebrating</p>
            </div>
          </div>
        </router-link>
      </div>
    </div>
  </section>
</template>

<style scoped>
.footer-action {
  @apply p-5 rounded-2xl border border-gray-100 shadow-sm;
  @apply hover:shadow-md hover:border-gray-200 transition-all duration-200;
  @apply focus:outline-none focus-visible:ring-2 focus-visible:ring-[#1E3A8A] focus-visible:ring-offset-2;
}
</style>
