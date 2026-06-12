<template>
  <div>
    <PublicHeader />

    <!-- ============================================================ -->
    <!-- HERO                                                         -->
    <!-- ============================================================ -->
    <section class="relative pt-28 pb-20 md:pt-40 md:pb-28 overflow-hidden bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF]" aria-labelledby="hero-heading">
      <div class="absolute inset-0 pointer-events-none overflow-hidden" aria-hidden="true">
        <div class="absolute -top-32 -right-32 w-[500px] h-[500px] rounded-full bg-amber-500/8 blur-3xl animate-float-slow" />
        <div class="absolute -bottom-24 -left-24 w-[400px] h-[400px] rounded-full bg-purple-500/8 blur-3xl animate-float-slower" />
        <div class="absolute inset-0 opacity-[0.04]" style="background-image: radial-gradient(circle, #fff 1px, transparent 1px); background-size: 32px 32px;" />
      </div>

      <div class="container-custom relative z-10 text-center">
        <div class="inline-flex items-center gap-2 px-4 py-1.5 rounded-full bg-white/10 border border-white/15 text-white/90 text-sm font-medium mb-6 animate-fade-in-up backdrop-blur-sm">
          <svg class="w-4 h-4 text-[#F59E0B]" fill="currentColor" viewBox="0 0 24 24"><path d="M12 2l3.09 6.26L22 9.27l-5 4.87 1.18 6.88L12 17.77l-6.18 3.25L7 14.14 2 9.27l6.91-1.01L12 2z"/></svg>
          Celebrating Real Achievement
        </div>

        <h1 id="hero-heading" class="text-4xl sm:text-5xl md:text-6xl font-headings font-bold text-white mb-5 leading-tight animate-fade-in-up animation-delay-200">
          Success <span class="text-[#F59E0B]">Stories</span>
        </h1>
        <p class="text-xl md:text-2xl text-blue-200 max-w-2xl mx-auto leading-relaxed mb-4 animate-fade-in-up animation-delay-300 font-headings font-medium">
          Real journeys. Real resilience. Real success.
        </p>
        <p class="text-base md:text-lg text-blue-200/70 max-w-2xl mx-auto leading-relaxed mb-10 animate-fade-in-up animation-delay-300">
          From struggle to strength — these are the stories of single mothers who turned
          their challenges into triumphs and now inspire others to believe in their own power.
        </p>

        <div class="flex flex-col sm:flex-row justify-center gap-4 animate-fade-in-up animation-delay-400">
          <button class="group inline-flex items-center justify-center gap-2.5 px-8 py-4 bg-gradient-to-r from-[#F59E0B] to-[#FBBF24] text-[#1E3A8A] font-bold text-base rounded-2xl shadow-xl shadow-amber-200/50 hover:shadow-2xl hover:shadow-amber-200/60 hover:from-[#FBBF24] hover:to-[#F59E0B] transition-all duration-300 active:scale-[0.97]" @click="scrollToStories">
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.747 0 3.332.477 4.5 1.253v13C19.832 18.477 18.247 18 16.5 18c-1.746 0-3.332.477-4.5 1.253"/></svg>
            Read Success Stories
          </button>
          <router-link to="/share-your-story" class="inline-flex items-center justify-center gap-2 px-8 py-4 bg-white/10 backdrop-blur-sm text-white font-bold text-base rounded-2xl border border-white/20 hover:bg-white hover:text-[#1E3A8A] transition-all duration-300 active:scale-[0.97]">
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z"/></svg>
            Share Your Story
          </router-link>
        </div>
      </div>

      <div class="absolute bottom-0 left-0 right-0" aria-hidden="true">
        <svg viewBox="0 0 1440 80" fill="none" xmlns="http://www.w3.org/2000/svg" preserveAspectRatio="none" class="w-full h-12 md:h-20">
          <path d="M0 80L60 66.7C120 53.3 240 26.7 360 20C480 13.3 600 26.7 720 33.3C840 40 960 40 1080 33.3C1200 26.7 1320 13.3 1380 6.7L1440 0V80H1380C1320 80 1200 80 1080 80C960 80 840 80 720 80C600 80 480 80 360 80C240 80 120 80 60 80H0Z" fill="#F9FAFB"/>
        </svg>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- FEATURED SUCCESS STORY                                       -->
    <!-- ============================================================ -->
    <section v-if="featuredStory" class="py-16 bg-gray-50" aria-labelledby="featured-heading">
      <div class="container-custom">
        <div class="text-center mb-10">
          <span class="inline-block px-4 py-1.5 rounded-full bg-amber-50 text-[#F59E0B] text-sm font-semibold mb-4">⭐ Featured Success</span>
          <h2 id="featured-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900">Spotlight Story</h2>
        </div>

        <article class="relative rounded-3xl overflow-hidden shadow-2xl group">
          <router-link :to="`/stories/${featuredStory.slug}`" class="block">
            <div class="grid grid-cols-1 lg:grid-cols-5 min-h-[360px]">
              <div class="lg:col-span-3 relative bg-gray-200 min-h-[260px] lg:min-h-0">
                <img v-if="featuredStory.featuredImage" :src="featuredStory.featuredImage" :alt="featuredStory.title" class="absolute inset-0 w-full h-full object-cover group-hover:scale-105 transition-transform duration-700" />
                <div v-else class="absolute inset-0 flex items-center justify-center bg-gradient-to-br from-amber-100 to-yellow-50 text-7xl">🌟</div>
                <span class="absolute top-4 left-4 px-3 py-1.5 bg-[#F59E0B] text-white text-xs font-bold rounded-full shadow-lg">Success Story</span>
              </div>
              <div class="lg:col-span-2 flex flex-col justify-center p-8 md:p-12 bg-white">
                <div class="flex items-center gap-2 mb-4">
                  <span class="px-2.5 py-0.5 bg-blue-50 text-[#1E3A8A] text-xs font-semibold rounded-full">{{ formatCat(featuredStory.category) }}</span>
                  <span class="text-xs text-gray-400">{{ featuredStory.authorCountry }}</span>
                </div>
                <h3 class="text-2xl md:text-3xl font-headings font-bold text-gray-900 mb-3 group-hover:text-[#1E3A8A] transition-colors">{{ featuredStory.title }}</h3>
                <p class="text-gray-600 leading-relaxed mb-6 line-clamp-3">{{ featuredStory.excerpt || featuredStory.content?.substring(0, 200) }}</p>
                <div class="flex items-center gap-3 text-sm text-gray-500 mb-6">
                  <div class="w-8 h-8 rounded-full bg-[#1E3A8A]/10 flex items-center justify-center text-[#1E3A8A] font-bold text-xs">{{ (featuredStory.authorName || 'A')[0] }}</div>
                  <span>{{ featuredStory.authorName || 'Anonymous' }}</span>
                  <span>·</span>
                  <span>{{ featuredStory.readTime || '5 min read' }}</span>
                </div>
                <span class="inline-flex items-center gap-2 text-[#1E3A8A] font-semibold text-sm group-hover:gap-3 transition-all">Read Full Story <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 8l4 4m0 0l-4 4m4-4H3"/></svg></span>
              </div>
            </div>
          </router-link>
        </article>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- CATEGORY FILTERS + STORIES GRID                              -->
    <!-- ============================================================ -->
    <section ref="storiesSection" :class="['py-16', featuredStory ? 'bg-white' : 'bg-gray-50']" aria-labelledby="library-heading">
      <div class="container-custom">
        <div class="text-center mb-10">
          <span class="inline-block px-4 py-1.5 rounded-full bg-blue-50 text-[#1E3A8A] text-sm font-semibold mb-4">Success Library</span>
          <h2 id="library-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">{{ activeFilter ? filterLabel : 'Success Stories' }}</h2>
          <p class="text-gray-500 max-w-xl mx-auto">{{ activeFilter ? `Browsing ${filterLabel.toLowerCase()} stories` : 'Stories of triumph, transformation, and tenacity from mothers worldwide.' }}</p>
        </div>

        <!-- Category Filter Chips -->
        <div class="flex flex-wrap justify-center gap-2.5 mb-10">
          <button v-for="cat in categories" :key="cat.value" @click="activeFilter = activeFilter === cat.value ? '' : cat.value" class="filter-chip" :class="{ 'filter-chip-active': activeFilter === cat.value }">
            <span>{{ cat.icon }}</span> <span>{{ cat.label }}</span>
          </button>
        </div>

        <!-- Loading -->
        <div v-if="loading" class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
          <div v-for="n in 6" :key="n" class="bg-white rounded-2xl border border-gray-100 shadow-md overflow-hidden"><div class="aspect-[4/3] skeleton" /><div class="p-5 space-y-3"><div class="skeleton h-4 w-20 rounded-lg" /><div class="skeleton h-5 w-full rounded-lg" /><div class="skeleton h-4 w-full rounded-lg" /></div></div>
        </div>

        <!-- Empty -->
        <div v-else-if="!filteredStories.length" class="text-center py-16 text-gray-400"><div class="text-6xl mb-4">🌟</div><p class="text-lg font-medium">No success stories in this category yet.</p><p class="text-sm mt-1">Check back soon or share your own success story.</p></div>

        <!-- Stories Grid -->
        <div v-else class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
          <article v-for="story in filteredStories" :key="story.id" class="story-card group">
            <router-link :to="`/stories/${story.slug}`" class="block">
              <div class="relative aspect-[4/3] bg-gray-100 rounded-2xl overflow-hidden mb-4">
                <img v-if="story.featuredImage" :src="story.featuredImage" :alt="story.title" class="absolute inset-0 w-full h-full object-cover group-hover:scale-105 transition-transform duration-700" loading="lazy" />
                <div v-else class="absolute inset-0 flex items-center justify-center bg-gradient-to-br from-amber-50 to-yellow-50 text-4xl">🌟</div>
                <span class="absolute top-3 left-3 px-2.5 py-1 bg-[#F59E0B] text-white text-xs font-bold rounded-full shadow-sm">Success</span>
              </div>
              <div class="flex items-center gap-2 mb-2">
                <span class="px-2.5 py-0.5 bg-blue-50 text-[#1E3A8A] text-xs font-semibold rounded-full">{{ formatCat(story.category) }}</span>
                <span class="text-xs text-gray-400">{{ story.authorCountry }}</span>
              </div>
              <h3 class="text-lg font-headings font-bold text-gray-900 mb-2 group-hover:text-[#1E3A8A] transition-colors line-clamp-2">{{ story.title }}</h3>
              <p class="text-sm text-gray-500 line-clamp-2 mb-4 leading-relaxed">{{ story.excerpt || story.content?.substring(0, 120) }}</p>
              <div class="flex items-center justify-between pt-3 border-t border-gray-100">
                <div class="flex items-center gap-1.5 text-xs text-gray-400">
                  <div class="w-5 h-5 rounded-full bg-[#1E3A8A]/10 flex items-center justify-center text-[#1E3A8A] font-bold text-[10px]">{{ (story.authorName || 'A')[0] }}</div>
                  <span>{{ story.authorName || 'Anonymous' }}</span>
                </div>
                <span class="text-[#1E3A8A] font-semibold text-xs group-hover:underline">Read More →</span>
              </div>
            </router-link>
          </article>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- SUCCESS JOURNEY TIMELINE                                     -->
    <!-- ============================================================ -->
    <section class="py-16 md:py-20 bg-gray-50" aria-labelledby="journey-heading">
      <div class="container-custom max-w-4xl">
        <div class="text-center mb-14">
          <span class="inline-block px-4 py-1.5 rounded-full bg-blue-50 text-[#1E3A8A] text-sm font-semibold mb-4">The Path</span>
          <h2 id="journey-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">The Success Journey</h2>
          <p class="text-gray-500 max-w-xl mx-auto">Every success story follows a path — from challenge to triumph.</p>
        </div>

        <div class="relative">
          <div class="hidden md:block absolute top-1/2 left-8 right-8 h-0.5 bg-gradient-to-r from-red-300 via-[#F59E0B]/50 to-emerald-300 -translate-y-1/2" aria-hidden="true" />
          <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-5">
            <div v-for="(step, i) in journeySteps" :key="i" class="journey-step group text-center">
              <div class="w-14 h-14 rounded-2xl flex items-center justify-center mb-5 mx-auto group-hover:scale-110 transition-transform duration-300 shadow-lg relative z-10" :class="step.bg">
                <span class="text-white font-bold text-xl">{{ i + 1 }}</span>
              </div>
              <h3 class="font-headings font-bold text-gray-900 text-lg mb-2">{{ step.title }}</h3>
              <p class="text-gray-500 text-sm leading-relaxed">{{ step.desc }}</p>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- COMMUNITY IMPACT STATS                                       -->
    <!-- ============================================================ -->
    <section ref="impactSectionEl" class="py-16 md:py-20 bg-white" aria-labelledby="impact-heading">
      <div class="container-custom">
        <div class="text-center mb-12">
          <span class="inline-block px-4 py-1.5 rounded-full bg-blue-50 text-[#1E3A8A] text-sm font-semibold mb-4">Growing Together</span>
          <h2 id="impact-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">Community Impact</h2>
          <p class="text-gray-500 max-w-xl mx-auto">Behind every number is a mother who found the courage to rise.</p>
        </div>

        <div class="grid grid-cols-2 lg:grid-cols-4 gap-5 max-w-4xl mx-auto">
          <div v-for="(stat, i) in impactStats" :key="i" class="impact-stat-card" :class="stat.bg">
            <div class="w-11 h-11 rounded-xl flex items-center justify-center mx-auto mb-4" :class="stat.iconBg">
              <svg class="w-5 h-5" :class="stat.iconColor" fill="none" stroke="currentColor" viewBox="0 0 24 24" v-html="stat.icon" />
            </div>
            <div class="text-3xl md:text-4xl font-bold font-headings mb-1" :class="stat.color">
              <span v-if="countersVisible">{{ animatedCounts[i] }}+</span><span v-else>0+</span>
            </div>
            <div class="text-sm text-gray-500 font-medium">{{ stat.label }}</div>
          </div>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- VIDEO SECTION (YouTube Integration)                          -->
    <!-- ============================================================ -->
    <section v-if="successVideos.length" class="py-16 md:py-20 bg-[#1E3A8A] relative overflow-hidden" aria-labelledby="videos-heading">
      <div class="absolute inset-0 pointer-events-none" aria-hidden="true">
        <div class="absolute top-10 right-10 w-96 h-96 bg-amber-500/10 rounded-full blur-3xl" />
        <div class="absolute bottom-10 left-10 w-96 h-96 bg-purple-500/10 rounded-full blur-3xl" />
      </div>
      <div class="container-custom relative z-10">
        <div class="text-center mb-10">
          <span class="inline-block px-3 py-1 bg-amber-500/20 text-amber-300 text-xs font-semibold rounded-full mb-4">🎬 Video Stories</span>
          <h2 id="videos-heading" class="text-3xl md:text-4xl font-headings font-bold text-white mb-3">Success in Motion</h2>
          <p class="text-blue-200 max-w-xl mx-auto">Watch and listen to success stories from mothers around the world.</p>
        </div>
        <div class="grid grid-cols-1 md:grid-cols-3 gap-5 max-w-4xl mx-auto">
          <a v-for="vid in successVideos.slice(0, 3)" :key="vid.youtubeVideoId" :href="`https://www.youtube.com/watch?v=${vid.youtubeVideoId}`" target="_blank" rel="noopener noreferrer" class="video-card group">
            <div class="relative aspect-video rounded-xl overflow-hidden mb-4 bg-gray-900">
              <img :src="vid.thumbnailUrl || `https://img.youtube.com/vi/${vid.youtubeVideoId}/hqdefault.jpg`" :alt="vid.title" class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-700" loading="lazy" />
              <div class="absolute inset-0 bg-black/0 group-hover:bg-black/30 transition-all flex items-center justify-center">
                <div class="w-12 h-12 bg-[#F59E0B] rounded-full flex items-center justify-center opacity-0 group-hover:opacity-100 transition-all shadow-2xl group-hover:scale-110">
                  <svg class="w-5 h-5 text-[#1E3A8A] ml-0.5" fill="currentColor" viewBox="0 0 24 24"><path d="M8 5v14l11-7z"/></svg>
                </div>
              </div>
            </div>
            <h4 class="text-white font-semibold group-hover:text-[#F59E0B] transition-colors line-clamp-2">{{ vid.title }}</h4>
            <p class="text-blue-200/60 text-xs mt-1">{{ formatDate(vid.publishedAt) }}</p>
          </a>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- INSPIRATIONAL QUOTES CAROUSEL                                 -->
    <!-- ============================================================ -->
    <section class="py-16 md:py-20 bg-gray-50" aria-labelledby="quotes-heading">
      <div class="container-custom max-w-3xl">
        <div class="text-center mb-10">
          <span class="inline-block px-4 py-1.5 rounded-full bg-amber-50 text-[#F59E0B] text-sm font-semibold mb-4">Words of Strength</span>
          <h2 id="quotes-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">Voices of Resilience</h2>
        </div>

        <div class="relative bg-white rounded-3xl p-8 md:p-12 shadow-xl shadow-gray-100/50 border border-gray-100 text-center">
          <div class="text-6xl text-[#F59E0B]/20 font-serif leading-none mb-5">&ldquo;</div>
          <transition name="fade" mode="out-in">
            <div :key="quoteIndex">
              <p class="text-lg md:text-2xl text-gray-600 leading-relaxed mb-8 italic max-w-2xl mx-auto">{{ quotes[quoteIndex].text }}</p>
              <div class="font-headings font-bold text-gray-900 text-lg">— {{ quotes[quoteIndex].author }}</div>
              <div class="text-sm text-gray-400">{{ quotes[quoteIndex].country }}</div>
            </div>
          </transition>
          <div class="flex justify-center gap-2 mt-8">
            <button v-for="(_, i) in quotes" :key="i" @click="quoteIndex = i; resetQuoteTimer()" class="w-2.5 h-2.5 rounded-full transition-all duration-300" :class="i === quoteIndex ? 'bg-[#1E3A8A] w-8' : 'bg-gray-300 hover:bg-gray-400'" :aria-label="`Quote ${i + 1}`" />
          </div>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- FINAL CTA                                                    -->
    <!-- ============================================================ -->
    <section class="relative py-20 md:py-28 overflow-hidden bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF]">
      <div class="absolute inset-0 pointer-events-none" aria-hidden="true"><div class="absolute top-10 right-10 w-80 h-80 bg-amber-500/10 rounded-full blur-3xl" /><div class="absolute bottom-10 left-10 w-80 h-80 bg-purple-500/10 rounded-full blur-3xl" /></div>
      <div class="container-custom relative z-10 text-center max-w-3xl">
        <h2 class="text-3xl md:text-5xl font-headings font-bold text-white mb-5 leading-tight">Your Success Story Could Inspire<br class="hidden sm:block" /> Another Mother Today</h2>
        <p class="text-lg text-blue-200 leading-relaxed mb-10 max-w-2xl mx-auto">Every triumph — big or small — is a light for someone still finding their way. Share yours.</p>
        <div class="flex flex-col sm:flex-row justify-center gap-4">
          <router-link to="/share-your-story" class="group inline-flex items-center justify-center gap-2.5 px-8 py-4 bg-gradient-to-r from-[#F59E0B] to-[#FBBF24] text-[#1E3A8A] font-bold text-base rounded-2xl shadow-xl shadow-amber-200/50 hover:shadow-2xl hover:shadow-amber-200/60 hover:from-[#FBBF24] hover:to-[#F59E0B] transition-all duration-300 active:scale-[0.97]">
            <svg class="w-5 h-5 transition-transform group-hover:rotate-12" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z"/></svg>
            Share Your Story
          </router-link>
          <router-link to="/contact" class="inline-flex items-center justify-center gap-2 px-8 py-4 bg-white/10 backdrop-blur-sm text-white font-bold text-base rounded-2xl border border-white/20 hover:bg-white hover:text-[#1E3A8A] transition-all duration-300 active:scale-[0.97]">Contact Us</router-link>
        </div>
        <p class="text-blue-200/60 text-sm mt-8">Your privacy matters. Share only what you're comfortable with.</p>
      </div>
    </section>

    <PublicFooter />
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted, nextTick } from 'vue'
import { useStoriesStore } from '@/stores/stories'
import axios from '@/api/axios'
import PublicHeader from '@/components/layout/PublicHeader.vue'
import PublicFooter from '@/components/layout/PublicFooter.vue';


const store = useStoriesStore()
const stories = ref([])
const successVideos = ref([])
const loading = ref(true)
const activeFilter = ref('')
const quoteIndex = ref(0)
let quoteTimer = null

// ── Categories ──────────────────────────────────────────────────
const categories = [
  { icon: '📚', label: 'Education Success', value: 'EDUCATION' },
  { icon: '💼', label: 'Career Growth', value: 'CAREER' },
  { icon: '💰', label: 'Financial Independence', value: 'FINANCE' },
  { icon: '👶', label: 'Parenting Success', value: 'PARENTING' },
  { icon: '💚', label: 'Personal Recovery', value: 'HEALTH' },
  { icon: '🤝', label: 'Community Leadership', value: 'LEADERSHIP' }
]

// ── Journey Steps ───────────────────────────────────────────────
const journeySteps = [
  { title: 'Challenges', desc: 'Every success starts with a struggle. These mothers faced obstacles that tested their limits.', bg: 'bg-gradient-to-br from-red-400 to-red-500' },
  { title: 'Turning Point', desc: 'A moment of decision — the choice to fight, to grow, to change their story.', bg: 'bg-gradient-to-br from-[#F59E0B] to-[#FBBF24]' },
  { title: 'Progress', desc: 'Small wins, daily courage, and relentless determination. Step by step, they rebuilt their lives.', bg: 'bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF]' },
  { title: 'Success Outcome', desc: 'Today they inspire others. Their stories are proof that resilience creates real transformation.', bg: 'bg-gradient-to-br from-emerald-500 to-emerald-600' }
]

// ── Impact Stats ────────────────────────────────────────────────
const impactStats = [
  { label: 'Success Stories', value: 245, color: 'text-[#1E3A8A]', bg: 'bg-blue-50/50', iconBg: 'bg-blue-100', iconColor: 'text-[#1E3A8A]', icon: '<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11.049 2.927c.3-.921 1.603-.921 1.902 0l1.519 4.674a1 1 0 00.95.69h4.915c.969 0 1.371 1.24.588 1.81l-3.976 2.888a1 1 0 00-.363 1.118l1.518 4.674c.3.922-.755 1.688-1.538 1.118l-3.976-2.888a1 1 0 00-1.176 0l-3.976 2.888c-.783.57-1.838-.197-1.538-1.118l1.518-4.674a1 1 0 00-.363-1.118l-3.976-2.888c-.784-.57-.38-1.81.588-1.81h4.914a1 1 0 00.951-.69l1.519-4.674z"/>' },
  { label: 'Countries Represented', value: 120, color: 'text-emerald-600', bg: 'bg-emerald-50/50', iconBg: 'bg-emerald-100', iconColor: 'text-emerald-600', icon: '<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3.055 11H5a2 2 0 012 2v1a2 2 0 002 2 2 2 0 012 2v2.945M8 3.935V5.5A2.5 2.5 0 0010.5 8h.5a2 2 0 012 2 2 2 0 104 0 2 2 0 012-2h1.064M15 20.488V18a2 2 0 012-2h3.064M21 12a9 9 0 11-18 0 9 9 0 0118 0z"/>' },
  { label: 'Mothers Inspired', value: 5000, color: 'text-[#F59E0B]', bg: 'bg-amber-50/50', iconBg: 'bg-amber-100', iconColor: 'text-[#F59E0B]', icon: '<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z"/>' },
  { label: 'Total Story Views', value: 10000, color: 'text-purple-600', bg: 'bg-purple-50/50', iconBg: 'bg-purple-100', iconColor: 'text-purple-600', icon: '<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"/><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z"/>' }
]
const animatedCounts = ref([0, 0, 0, 0])
const countersVisible = ref(false)
let impactObserver = null

// ── Quotes ──────────────────────────────────────────────────────
const quotes = [
  { text: 'I didn\'t just survive. I thrived. And if I can do it, so can you.', author: 'Grace U.', country: 'Kenya' },
  { text: 'Being a single mother is not a weakness — it is proof that you are strong enough to carry the weight of love alone.', author: 'Florence M.', country: 'Uganda' },
  { text: 'My success isn\'t measured by wealth. It\'s measured by the smile on my children\'s faces and the peace in my heart.', author: 'Amina D.', country: 'Tanzania' },
  { text: 'I stopped waiting for someone to save me and became my own hero. That changed everything.', author: 'Fatima H.', country: 'South Africa' },
  { text: 'The day I chose myself was the day I began to truly live. Every mother deserves that choice.', author: 'Marie-Claire N.', country: 'Rwanda' }
]

// ── Computed ────────────────────────────────────────────────────
const featuredStory = computed(() => stories.value[0] || null)
const filteredStories = computed(() => {
  if (!activeFilter.value) return stories.value
  return stories.value.filter(s => s.category === activeFilter.value)
})
const filterLabel = computed(() => categories.find(c => c.value === activeFilter.value)?.label || '')

// ── Methods ─────────────────────────────────────────────────────
function formatCat(c) { if (!c) return ''; return c.replace(/_/g, ' ').replace(/\b\w/g, c => c.toUpperCase()) }
function formatDate(d) { if (!d) return ''; try { return new Date(d).toLocaleDateString('en-US', { month: 'short', day: 'numeric', year: 'numeric' }) } catch { return d } }
function scrollToStories() { document.getElementById('library-heading')?.scrollIntoView({ behavior: 'smooth' }) }
function resetQuoteTimer() { clearInterval(quoteTimer); quoteTimer = setInterval(() => { quoteIndex.value = (quoteIndex.value + 1) % quotes.length }, 5000) }

function animateCounters() {
  countersVisible.value = true
  impactStats.forEach((s, i) => { const t = s.value; const d = 2000; const st = 50; const inc = t / st; let c = 0; const tm = setInterval(() => { c += inc; if (c >= t) { animatedCounts.value[i] = t; clearInterval(tm) } else animatedCounts.value[i] = Math.floor(c) }, d / st) })
}

// ── Lifecycle ───────────────────────────────────────────────────
onMounted(async () => {
  try {
    await store.fetchSuccessStories()
    stories.value = store.successStories || []
    // Fetch YouTube videos
    const ytRes = await axios.get('/public/youtube/videos', { params: { page: 0, size: 6 } }).catch(() => ({ data: { content: [] } }))
    successVideos.value = (ytRes.data.content || []).slice(0, 6)
  } catch {} finally { loading.value = false }

  await nextTick()
  const el = document.querySelector('.impact-stat-card')
  if (el) { impactObserver = new IntersectionObserver((e) => { if (e[0].isIntersecting) { animateCounters(); impactObserver.disconnect() } }, { threshold: 0.3 }); impactObserver.observe(el) }

  quoteTimer = setInterval(() => { quoteIndex.value = (quoteIndex.value + 1) % quotes.length }, 5000)
})

onUnmounted(() => { if (impactObserver) impactObserver.disconnect(); clearInterval(quoteTimer) })
</script>

<style scoped>
/* ========== FILTER CHIPS ========== */
.filter-chip { @apply inline-flex items-center gap-1.5 px-4 py-2 text-sm font-medium rounded-full border border-gray-200 bg-white text-gray-600 hover:border-[#1E3A8A]/30 hover:bg-blue-50/30 transition-all cursor-pointer; font-family: inherit; }
.filter-chip-active { @apply border-[#1E3A8A] bg-blue-50/50 text-[#1E3A8A] font-semibold; }

/* ========== STORY CARDS ========== */
.story-card { @apply bg-white rounded-2xl p-4 border border-gray-100 shadow-md hover:shadow-xl hover:-translate-y-1 transition-all duration-500; }

/* ========== JOURNEY STEP ========== */
.journey-step { @apply bg-white rounded-2xl p-6 border border-gray-100 shadow-sm hover:shadow-lg hover:-translate-y-1 transition-all duration-300; }

/* ========== IMPACT STAT ========== */
.impact-stat-card { @apply rounded-2xl p-6 md:p-8 text-center border border-gray-100 hover:shadow-lg hover:-translate-y-1 transition-all duration-300; }

/* ========== VIDEO CARD (dark bg) ========== */
.video-card { @apply block no-underline; }

/* ========== QUOTE FADE ========== */
.fade-enter-active, .fade-leave-active { transition: opacity 0.4s ease; }
.fade-enter-from, .fade-leave-to { opacity: 0; }

/* ========== SKELETON ========== */
.skeleton { @apply bg-gradient-to-r from-gray-100 via-gray-50 to-gray-100 animate-pulse; background-size: 200% 100%; }

*:focus-visible { outline: none; }
</style>
