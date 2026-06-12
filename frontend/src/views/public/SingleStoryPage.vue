<template>
  <div>
    <PublicHeader />

    <!-- ============================================================ -->
    <!-- READING PROGRESS BAR                                          -->
    <!-- ============================================================ -->
    <ReadingProgressBar />

    <!-- ============================================================ -->
    <!-- LOADING                                                      -->
    <!-- ============================================================ -->
    <div v-if="loading" class="flex justify-center items-center min-h-[60vh]">
      <div class="text-center">
        <div class="w-12 h-12 rounded-full border-2 border-[#1E3A8A] border-t-transparent animate-spin mx-auto mb-4" />
        <p class="text-gray-400 text-sm">Loading story...</p>
      </div>
    </div>

    <!-- ============================================================ -->
    <!-- STORY NOT FOUND                                              -->
    <!-- ============================================================ -->
    <div v-else-if="!story" class="flex items-center justify-center min-h-[60vh] bg-gray-50">
      <div class="text-center max-w-md px-4">
        <div class="text-6xl mb-4">📖</div>
        <h2 class="text-2xl font-headings font-bold text-gray-900 mb-2">Story Not Found</h2>
        <p class="text-gray-500 mb-8">This story may have been removed or the link may be incorrect.</p>
        <router-link to="/resources" class="btn-primary text-sm">
          Back to Resources
        </router-link>
      </div>
    </div>

    <!-- ============================================================ -->
    <!-- STORY CONTENT                                                -->
    <!-- ============================================================ -->
    <template v-else>
      <!-- Breadcrumbs -->
      <Breadcrumbs :title="story.title" />

      <!-- Back to Resources (Desktop) -->
      <div class="container-custom max-w-4xl py-4">
        <router-link
          to="/resources"
          class="inline-flex items-center gap-2 px-4 py-2 text-sm font-medium text-[#1E3A8A] hover:text-[#1E40AF] bg-[#1E3A8A]/5 hover:bg-[#1E3A8A]/10 rounded-xl transition-all duration-200 group"
          @click="saveReadingPosition"
        >
          <svg class="w-4 h-4 transition-transform group-hover:-translate-x-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10 19l-7-7m0 0l7-7m-7 7h18" />
          </svg>
          Back to Resources
        </router-link>
      </div>

      <!-- Featured Image Hero -->
      <section class="relative w-full bg-gray-100" :class="story.featuredImage ? 'h-[40vh] md:h-[55vh]' : 'h-32 md:h-48 bg-gradient-to-br from-[#1E3A8A]/5 to-purple-100/30'">
        <img
          v-if="story.featuredImage"
          :src="story.featuredImage"
          :alt="story.title"
          class="w-full h-full object-cover"
        />
        <div v-if="story.featuredImage" class="absolute inset-0 bg-gradient-to-t from-black/60 via-black/10 to-transparent" aria-hidden="true" />
        <div v-else class="absolute inset-0 flex items-center justify-center text-6xl md:text-7xl">📖</div>
      </section>

      <!-- Story Body -->
      <article class="relative bg-white" itemscope itemtype="https://schema.org/Article">
        <!-- Hidden SEO metadata -->
        <meta itemprop="headline" :content="story.title" />
        <meta itemprop="description" :content="story.excerpt || stripHtml(story.content)?.substring(0, 160)" />
        <meta itemprop="datePublished" :content="story.publishedAt" />
        <meta v-if="story.featuredImage" itemprop="image" :content="story.featuredImage" />
        <span itemprop="author" itemscope itemtype="https://schema.org/Person">
          <meta itemprop="name" :content="story.authorName || 'Anonymous'" />
        </span>
        <meta itemprop="articleSection" :content="formatCategory(story.category)" />

        <div class="container-custom max-w-4xl">
          <!-- Meta bar -->
          <div :class="['flex flex-wrap items-center gap-3 mb-6', story.featuredImage ? '-mt-10 relative z-10' : 'mt-8']">
            <span class="px-3 py-1.5 bg-white/90 backdrop-blur-sm text-[#1E3A8A] text-xs font-bold rounded-full shadow-sm" :class="story.featuredImage ? '' : 'bg-blue-50'">
              {{ formatCategory(story.category) }}
            </span>
            <span class="text-sm text-gray-500 flex items-center gap-1.5" :class="story.featuredImage ? 'text-white/90' : ''">
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z"/></svg>
              {{ story.readTime || readingTime }}
            </span>
            <span class="text-sm text-gray-500" :class="story.featuredImage ? 'text-white/90' : ''">
              {{ formatDate(story.publishedAt) }}
            </span>
            <span class="text-sm text-gray-500 flex items-center gap-1" :class="story.featuredImage ? 'text-white/90' : ''">
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"/><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z"/></svg>
              {{ story.viewsCount || 0 }} views
            </span>
          </div>

          <!-- Title -->
          <h1 class="text-3xl md:text-4xl lg:text-5xl font-headings font-bold text-gray-900 mb-6 leading-tight" itemprop="headline">
            {{ story.title }}
          </h1>

          <!-- Author card -->
          <div class="flex items-center gap-4 p-5 bg-gray-50 rounded-2xl mb-10">
            <div class="w-14 h-14 rounded-full bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF] flex items-center justify-center text-white font-bold text-xl flex-shrink-0 shadow-lg shadow-blue-200/40">
              {{ (story.authorName || 'A')[0].toUpperCase() }}
            </div>
            <div>
              <p class="font-headings font-bold text-gray-900 text-lg">
                {{ story.authorName || 'Anonymous' }}
              </p>
              <p class="text-sm text-gray-500">
                {{ story.authorCountry || 'Global Community' }}
                <span v-if="story.publishedAt"> · Published {{ formatDate(story.publishedAt) }}</span>
              </p>
            </div>

            <!-- Share buttons (desktop) -->
            <div class="hidden sm:flex items-center gap-2 ml-auto">
              <button
                v-for="btn in shareButtons"
                :key="btn.label"
                :aria-label="btn.label"
                class="w-10 h-10 rounded-xl flex items-center justify-center transition-all duration-200 hover:scale-110 focus:outline-none focus-visible:ring-2 focus-visible:ring-offset-2"
                :class="btn.bgClass"
                @click="share(btn.platform)"
              >
                <svg class="w-5 h-5 text-white" fill="currentColor" viewBox="0 0 24 24" v-html="btn.icon" />
              </button>
            </div>
          </div>

          <!-- Story Content -->
          <div class="prose prose-lg max-w-none mb-12 text-gray-700 leading-relaxed" itemprop="articleBody">
            <div v-if="story.content" v-html="story.content" />
            <p v-else class="text-gray-400 italic">No content available for this story.</p>
          </div>

          <!-- Image Gallery -->
          <div v-if="story.images?.length" class="mb-12">
            <h3 class="text-xl font-headings font-bold text-gray-900 mb-5 flex items-center gap-2">
              <svg class="w-5 h-5 text-[#1E3A8A]" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z"/></svg>
              Photo Gallery
            </h3>
            <div class="grid grid-cols-2 md:grid-cols-3 gap-4">
              <div
                v-for="(img, i) in story.images"
                :key="img.id || i"
                class="relative aspect-square rounded-xl overflow-hidden bg-gray-100 group cursor-pointer"
                @click="openLightbox(i)"
              >
                <img
                  :src="img.imageUrl"
                  :alt="img.altText || `Gallery image ${i + 1}`"
                  class="w-full h-full object-cover group-hover:scale-110 transition-transform duration-500"
                  loading="lazy"
                />
                <div class="absolute inset-0 bg-black/0 group-hover:bg-black/20 transition-colors flex items-center justify-center">
                  <svg class="w-8 h-8 text-white opacity-0 group-hover:opacity-100 transition-opacity" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0zM10 7v3m0 0v3m0-3h3m-3 0H7"/></svg>
                </div>
              </div>
            </div>
          </div>

          <!-- Share Bar (bottom) -->
          <div class="border-t border-gray-200 pt-8 mb-8">
            <h3 class="text-lg font-headings font-semibold text-gray-900 mb-4">Share This Story</h3>
            <div class="flex flex-wrap gap-3">
              <button
                v-for="btn in shareButtons"
                :key="btn.label"
                class="share-btn"
                :class="btn.bgClass"
                @click="share(btn.platform)"
              >
                <svg class="w-4 h-4" fill="currentColor" viewBox="0 0 24 24" v-html="btn.icon" />
                <span>{{ btn.label }}</span>
              </button>
            </div>
          </div>
        </div>
      </article>

      <!-- Story Navigation (Previous/Next) -->
      <StoryNavigation :previous="adjacentStories?.previous" :next="adjacentStories?.next" />

      <!-- Story Footer Actions -->
      <StoryFooterActions />

      <!-- Related Stories (You May Also Like) -->
      <RelatedStories :stories="relatedStories" />

      <!-- CTA Banner -->
      <section class="relative py-16 md:py-20 overflow-hidden bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF]">
        <div class="absolute inset-0 pointer-events-none" aria-hidden="true">
          <div class="absolute top-10 right-10 w-80 h-80 bg-amber-500/10 rounded-full blur-3xl" />
        </div>
        <div class="container-custom relative z-10 text-center max-w-2xl">
          <h2 class="text-2xl md:text-4xl font-headings font-bold text-white mb-4">Inspired by This Story?</h2>
          <p class="text-blue-200 mb-8">Your journey could be the hope someone needs. Share your story today.</p>
          <router-link
            to="/share-your-story"
            class="group inline-flex items-center justify-center gap-2.5 px-8 py-4 bg-gradient-to-r from-[#F59E0B] to-[#FBBF24] text-[#1E3A8A] font-bold text-base rounded-2xl shadow-xl shadow-amber-200/50 hover:shadow-2xl hover:shadow-amber-200/60 hover:from-[#FBBF24] hover:to-[#F59E0B] transition-all duration-300 active:scale-[0.97]"
          >
            <svg class="w-5 h-5 transition-transform group-hover:rotate-12" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z"/></svg>
            Share Your Story
          </router-link>
        </div>
      </section>
    </template>

    <!-- ============================================================ -->
    <!-- FLOATING MOBILE BACK BUTTON                                   -->
    <!-- ============================================================ -->
    <FloatingBackButton v-if="story" />

    <!-- ============================================================ -->
    <!-- LIGHTBOX (image gallery overlay)                             -->
    <!-- ============================================================ -->
    <Teleport to="body">
      <transition
        enter-active-class="transition-all duration-300 ease-out"
        enter-from-class="opacity-0"
        enter-to-class="opacity-100"
        leave-active-class="transition-all duration-200 ease-in"
        leave-from-class="opacity-100"
        leave-to-class="opacity-0"
      >
        <div
          v-if="lightboxOpen"
          class="fixed inset-0 z-[100] bg-black/90 flex items-center justify-center p-4"
          @click="closeLightbox"
          @keydown.escape="closeLightbox"
          role="dialog"
          aria-modal="true"
          aria-label="Image gallery lightbox"
        >
          <button
            class="absolute top-4 right-4 w-12 h-12 rounded-full bg-white/10 backdrop-blur-sm flex items-center justify-center text-white hover:bg-white/20 transition-colors focus:outline-none focus-visible:ring-2 focus-visible:ring-white z-10"
            @click="closeLightbox"
            aria-label="Close gallery"
          >
            <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"/></svg>
          </button>

          <button
            v-if="story.images?.length > 1"
            class="absolute left-4 top-1/2 -translate-y-1/2 w-12 h-12 rounded-full bg-white/10 backdrop-blur-sm flex items-center justify-center text-white hover:bg-white/20 transition-colors focus:outline-none focus-visible:ring-2 focus-visible:ring-white z-10"
            @click.stop="prevImage"
            aria-label="Previous image"
          >
            <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 19l-7-7 7-7"/></svg>
          </button>

          <img
            v-if="story.images?.[lightboxIndex]"
            :src="story.images[lightboxIndex].imageUrl"
            :alt="story.images[lightboxIndex].altText || `Gallery image ${lightboxIndex + 1}`"
            class="max-w-full max-h-[85vh] object-contain rounded-lg shadow-2xl"
            @click.stop
          />

          <button
            v-if="story.images?.length > 1"
            class="absolute right-4 top-1/2 -translate-y-1/2 w-12 h-12 rounded-full bg-white/10 backdrop-blur-sm flex items-center justify-center text-white hover:bg-white/20 transition-colors focus:outline-none focus-visible:ring-2 focus-visible:ring-white z-10"
            @click.stop="nextImage"
            aria-label="Next image"
          >
            <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7"/></svg>
          </button>

          <div v-if="story.images?.length > 1" class="absolute bottom-6 left-1/2 -translate-x-1/2 px-4 py-2 rounded-full bg-white/10 backdrop-blur-sm text-white text-sm font-medium">
            {{ lightboxIndex + 1 }} / {{ story.images.length }}
          </div>
        </div>
      </transition>
    </Teleport>

    <PublicFooter />
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted } from 'vue'
import { useRoute } from 'vue-router'
import { useStoriesStore } from '@/stores/stories'
import { storiesApi } from '@/api/stories'
import PublicHeader from '@/components/layout/PublicHeader.vue'
import PublicFooter from '@/components/layout/PublicFooter.vue'
import Breadcrumbs from '@/components/story/Breadcrumbs.vue'
import ReadingProgressBar from '@/components/story/ReadingProgressBar.vue'
import FloatingBackButton from '@/components/story/FloatingBackButton.vue'
import StoryNavigation from '@/components/story/StoryNavigation.vue'
import RelatedStories from '@/components/story/RelatedStories.vue'
import StoryFooterActions from '@/components/story/StoryFooterActions.vue'

const route = useRoute()
const store = useStoriesStore()
const story = ref(null)
const relatedStories = ref([])
const adjacentStories = ref(null)
const loading = ref(true)

// ── Lightbox State ──────────────────────────────────────────────
const lightboxOpen = ref(false)
const lightboxIndex = ref(0)

// ── Share URL ───────────────────────────────────────────────────
const shareUrl = computed(() => encodeURIComponent(window.location.href))

const shareButtons = [
  {
    label: 'WhatsApp',
    platform: 'whatsapp',
    bgClass: 'bg-[#25D366] hover:bg-[#22C35E]',
    icon: '<path d="M17.472 14.382c-.297-.149-1.758-.867-2.03-.967-.273-.099-.471-.148-.67.15-.197.297-.767.966-.94 1.164-.173.199-.347.223-.644.075-.297-.15-1.255-.463-2.39-1.475-.883-.788-1.48-1.761-1.653-2.059-.173-.297-.018-.458.13-.606.134-.133.298-.347.446-.52.149-.174.198-.298.298-.497.099-.198.05-.371-.025-.52-.075-.149-.669-1.612-.916-2.207-.242-.579-.487-.5-.669-.51-.173-.008-.371-.01-.57-.01-.198 0-.52.074-.792.372-.272.297-1.04 1.016-1.04 2.479 0 1.462 1.065 2.875 1.213 3.074.149.198 2.096 3.2 5.077 4.487.709.306 1.262.489 1.694.625.712.227 1.36.195 1.871.118.571-.085 1.758-.719 2.006-1.413.248-.694.248-1.289.173-1.413-.074-.124-.272-.198-.57-.347"/>'
  },
  {
    label: 'Facebook',
    platform: 'facebook',
    bgClass: 'bg-[#1877F2] hover:bg-[#166FE5]',
    icon: '<path d="M24 12.073c0-6.627-5.373-12-12-12s-12 5.373-12 12c0 5.99 4.388 10.954 10.125 11.854v-8.385H7.078v-3.47h3.047V9.43c0-3.007 1.792-4.669 4.533-4.669 1.312 0 2.686.235 2.686.235v2.953H15.83c-1.491 0-1.956.925-1.956 1.874v2.25h3.328l-.532 3.47h-2.796v8.385C19.612 23.027 24 18.062 24 12.073z"/>'
  },
  {
    label: 'X (Twitter)',
    platform: 'twitter',
    bgClass: 'bg-black hover:bg-gray-800',
    icon: '<path d="M18.244 2.25h3.308l-7.227 8.26 8.502 11.24H16.17l-5.214-6.817L4.99 21.75H1.68l7.73-8.835L1.254 2.25H8.08l4.713 6.231zm-1.161 17.52h1.833L7.084 4.126H5.117z"/>'
  },
  {
    label: 'Copy Link',
    platform: 'copy',
    bgClass: 'bg-gray-600 hover:bg-gray-700',
    icon: '<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13.828 10.172a4 4 0 00-5.656 0l-4 4a4 4 0 105.656 5.656l1.102-1.101m-.758-4.899a4 4 0 005.656 0l4-4a4 4 0 00-5.656-5.656l-1.1 1.1"/>'
  }
]

// ── Reading Time ─────────────────────────────────────────────────
const readingTime = computed(() => {
  const text = story.value?.content || ''
  const words = text.replace(/<[^>]*>/g, '').split(/\s+/).filter(Boolean).length
  const min = Math.max(1, Math.ceil(words / 200))
  return `${min} min read`
})

// ── Methods ─────────────────────────────────────────────────────
function formatDate(d) {
  if (!d) return ''
  try { return new Date(d).toLocaleDateString('en-US', { year: 'numeric', month: 'long', day: 'numeric' }) }
  catch { return d }
}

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

function share(platform) {
  const url = window.location.href
  const title = story.value?.title || ''

  const urls = {
    facebook: `https://www.facebook.com/sharer/sharer.php?u=${encodeURIComponent(url)}`,
    twitter: `https://twitter.com/intent/tweet?url=${encodeURIComponent(url)}&text=${encodeURIComponent(title)}`,
    whatsapp: `https://wa.me/?text=${encodeURIComponent(title + ' ' + url)}`
  }

  if (platform === 'copy') {
    navigator.clipboard.writeText(url).then(() => {
      const el = document.activeElement
      alert('Link copied to clipboard!')
    }).catch(() => {
      prompt('Copy this link:', url)
    })
    return
  }

  window.open(urls[platform], '_blank', 'noopener,noreferrer,width=600,height=400')
}

// ── Lightbox ────────────────────────────────────────────────────
function openLightbox(index) {
  lightboxIndex.value = index
  lightboxOpen.value = true
  document.body.style.overflow = 'hidden'
}

function closeLightbox() {
  lightboxOpen.value = false
  document.body.style.overflow = ''
}

function prevImage() {
  const len = story.value?.images?.length || 0
  lightboxIndex.value = (lightboxIndex.value - 1 + len) % len
}

function nextImage() {
  const len = story.value?.images?.length || 0
  lightboxIndex.value = (lightboxIndex.value + 1) % len
}

// ── Reading Position ────────────────────────────────────────────
function saveReadingPosition() {
  const slug = route.params.slug
  if (!slug) return
  try {
    const positions = JSON.parse(localStorage.getItem('ssm_reading_positions') || '{}')
    positions[slug] = window.scrollY
    localStorage.setItem('ssm_reading_positions', JSON.stringify(positions))
  } catch { /* ignore */ }
}

function restoreReadingPosition() {
  const slug = route.params.slug
  if (!slug) return
  try {
    const positions = JSON.parse(localStorage.getItem('ssm_reading_positions') || '{}')
    if (positions[slug] && positions[slug] > 50) {
      // Small delay to ensure content is rendered
      setTimeout(() => {
        window.scrollTo({ top: positions[slug], behavior: 'smooth' })
      }, 300)
    }
  } catch { /* ignore */ }
}

// ── Keyboard navigation ─────────────────────────────────────────
function onKeyDown(e) {
  // Arrow keys for lightbox
  if (lightboxOpen.value) {
    if (e.key === 'ArrowLeft') prevImage()
    if (e.key === 'ArrowRight') nextImage()
    if (e.key === 'Escape') closeLightbox()
  }
}

// ── Lifecycle ───────────────────────────────────────────────────
onMounted(async () => {
  window.addEventListener('keydown', onKeyDown)

  try {
    const slug = route.params.slug
    story.value = await store.fetchStoryBySlug(slug)

    if (story.value) {
      // Restore reading position if returning to this story
      restoreReadingPosition()

      // Fetch adjacent stories (previous/next)
      try {
        const adj = await storiesApi.getAdjacentStories(slug)
        adjacentStories.value = adj.data
      } catch { /* non-critical */ }

      // Fetch related stories
      try {
        const rel = await storiesApi.getRelatedStories(slug, 6)
        relatedStories.value = (rel.data || [])
          .filter(s => s.slug !== slug)
          .slice(0, 6)
      } catch {
        // Fallback: fetch by category
        if (story.value?.category) {
          try {
            const r = await storiesApi.getStories({
              page: 0,
              size: 6,
              category: story.value.category
            })
            relatedStories.value = (r.data.content || [])
              .filter(s => s.slug !== slug)
              .slice(0, 6)
          } catch { /* non-critical */ }
        }
      }
    }
  } catch {
    story.value = null
  } finally {
    loading.value = false
  }
})

onUnmounted(() => {
  window.removeEventListener('keydown', onKeyDown)
  // Save position on unmount
  saveReadingPosition()
})
</script>

<style scoped>
/* ========== PROSE CONTENT STYLING ========== */
.prose :deep(p) {
  @apply mb-5 leading-relaxed;
}
.prose :deep(h2) {
  @apply text-2xl font-headings font-bold text-gray-900 mt-10 mb-4;
}
.prose :deep(h3) {
  @apply text-xl font-headings font-bold text-gray-900 mt-8 mb-3;
}
.prose :deep(blockquote) {
  @apply border-l-4 border-[#F59E0B] pl-5 italic text-gray-600 my-6;
}
.prose :deep(ul), .prose :deep(ol) {
  @apply my-4 pl-6;
}
.prose :deep(li) {
  @apply mb-2;
}
.prose :deep(a) {
  @apply text-[#1E3A8A] underline hover:text-[#1E40AF];
}
.prose :deep(strong) {
  @apply font-bold text-gray-900;
}
.prose :deep(img) {
  @apply rounded-xl my-6;
}

/* ========== SHARE BUTTONS ========== */
.share-btn {
  @apply inline-flex items-center gap-2 px-4 py-2.5 rounded-xl text-white text-sm font-semibold;
  @apply transition-all duration-200 hover:scale-105 active:scale-[0.97];
  @apply focus:outline-none focus-visible:ring-2 focus-visible:ring-offset-2;
  min-height: 44px;
}

/* ========== BUTTON RESET ========== */
.btn-primary {
  @apply inline-flex items-center justify-center gap-2 px-6 py-3;
  @apply bg-gradient-to-r from-[#F59E0B] to-[#FBBF24] text-[#1E3A8A] font-bold;
  @apply rounded-xl shadow-lg shadow-amber-200/50;
  @apply hover:shadow-xl hover:from-[#FBBF24] hover:to-[#F59E0B];
  @apply transition-all duration-300 active:scale-[0.97];
}

/* ========== ACCESSIBILITY ========== */
*:focus-visible {
  outline: none;
}
</style>
