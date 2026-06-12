<template>
  <nav aria-label="Breadcrumb" class="breadcrumb-nav">
    <ol
      class="flex flex-wrap items-center gap-1.5 text-sm"
      itemscope
      itemtype="https://schema.org/BreadcrumbList"
    >
      <li
        class="flex items-center gap-1.5"
        itemprop="itemListElement"
        itemscope
        itemtype="https://schema.org/ListItem"
      >
        <router-link
          to="/"
          class="breadcrumb-link"
          itemprop="item"
        >
          <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 12l2-2m0 0l7-7 7 7M5 10v10a1 1 0 001 1h3m10-11l2 2m-2-2v10a1 1 0 01-1 1h-3m-6 0a1 1 0 001-1v-4a1 1 0 011-1h2a1 1 0 011 1v4a1 1 0 001 1m-6 0h6" />
          </svg>
          <span class="hidden sm:inline" itemprop="name">Home</span>
        </router-link>
        <meta itemprop="position" content="1" />
      </li>

      <li aria-hidden="true" class="text-gray-300">
        <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7" />
        </svg>
      </li>

      <li
        class="flex items-center gap-1.5"
        itemprop="itemListElement"
        itemscope
        itemtype="https://schema.org/ListItem"
      >
        <router-link
          to="/resources"
          class="breadcrumb-link"
          itemprop="item"
        >
          <span itemprop="name">Resources</span>
        </router-link>
        <meta itemprop="position" content="2" />
      </li>

      <li aria-hidden="true" class="text-gray-300">
        <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7" />
        </svg>
      </li>

      <li
        class="text-gray-500 truncate max-w-[200px] sm:max-w-xs"
        itemprop="itemListElement"
        itemscope
        itemtype="https://schema.org/ListItem"
      >
        <span class="font-semibold text-[#1E3A8A]" itemprop="name">{{ title }}</span>
        <meta itemprop="position" content="3" />
      </li>
    </ol>
  </nav>
</template>

<script setup>
defineProps({
  title: { type: String, required: true }
})
</script>

<style scoped>
.breadcrumb-nav {
  @apply px-4 sm:px-6 lg:px-8 py-3 bg-gray-50/80 backdrop-blur-sm border-b border-gray-100;
}

.breadcrumb-link {
  @apply inline-flex items-center gap-1 text-gray-500 hover:text-[#1E3A8A] transition-colors duration-200;
  @apply focus:outline-none focus-visible:ring-2 focus-visible:ring-[#1E3A8A] focus-visible:ring-offset-2 rounded;
}
</style>
