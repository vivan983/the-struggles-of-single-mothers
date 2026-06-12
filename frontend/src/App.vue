<template>
  <div :class="{ 'pt-[68px]': !isAdminRoute }">
    <router-view />
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import { useHead } from '@vueuse/head'

const route = useRoute()
const isAdminRoute = computed(() => route.path.startsWith('/admin'))

useHead({
  titleTemplate: '%s - The Struggles of Single Mothers',
  meta: [
    { name: 'description', content: 'Real Stories. Real Strength. Real Hope. A storytelling and podcast platform for single mothers worldwide.' },
    { property: 'og:type', content: 'website' },
    { property: 'og:site_name', content: 'The Struggles of Single Mothers' },
    { name: 'twitter:card', content: 'summary_large_image' },
  ]
})
</script>
