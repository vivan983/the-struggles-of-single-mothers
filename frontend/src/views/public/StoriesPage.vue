<template>
  <div>
    <PublicHeader />

    <!-- ============================================================ -->
    <!-- HERO SECTION                                                 -->
    <!-- ============================================================ -->
    <section
      class="relative pt-28 pb-20 md:pt-40 md:pb-28 overflow-hidden bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF]"
      aria-labelledby="hero-heading"
    >
      <div class="absolute inset-0 pointer-events-none overflow-hidden" aria-hidden="true">
        <div class="absolute -top-32 -right-32 w-[500px] h-[500px] rounded-full bg-amber-500/8 blur-3xl animate-float-slow" />
        <div class="absolute -bottom-24 -left-24 w-[400px] h-[400px] rounded-full bg-purple-500/8 blur-3xl animate-float-slower" />
        <div class="absolute inset-0 opacity-[0.04]" style="background-image: radial-gradient(circle, #fff 1px, transparent 1px); background-size: 32px 32px;" />
      </div>

      <div class="container-custom relative z-10 text-center">
        <div class="inline-flex items-center gap-2 px-4 py-1.5 rounded-full bg-white/10 border border-white/15 text-white/90 text-sm font-medium mb-6 animate-fade-in-up backdrop-blur-sm">
          <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.747 0 3.332.477 4.5 1.253v13C19.832 18.477 18.247 18 16.5 18c-1.746 0-3.332.477-4.5 1.253" />
          </svg>
          Real Stories, Real Strength
        </div>

        <h1
          id="hero-heading"
          class="text-4xl sm:text-5xl md:text-6xl font-headings font-bold text-white mb-6 leading-tight animate-fade-in-up animation-delay-200"
        >
          Stories That <span class="text-[#F59E0B]">Inspire</span>
        </h1>
        <p class="text-lg md:text-xl text-blue-200 max-w-2xl mx-auto leading-relaxed mb-10 animate-fade-in-up animation-delay-300">
          Explore authentic journeys from single mothers around the world.
          Every story is a testament to courage, resilience, and the power of sharing your truth.
        </p>

        <!-- Hero CTA Buttons -->
        <div class="flex flex-col sm:flex-row justify-center gap-4 animate-fade-in-up animation-delay-400">
          <button
            class="group inline-flex items-center justify-center gap-2.5 px-8 py-4 bg-gradient-to-r from-[#F59E0B] to-[#FBBF24] text-[#1E3A8A] font-bold text-base rounded-2xl shadow-xl shadow-amber-200/50 hover:shadow-2xl hover:shadow-amber-200/60 hover:from-[#FBBF24] hover:to-[#F59E0B] transition-all duration-300 active:scale-[0.97] focus:outline-none focus-visible:ring-2 focus-visible:ring-[#F59E0B] focus-visible:ring-offset-4"
            @click="scrollToSearch"
          >
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
            </svg>
            Search Stories
          </button>
          <router-link
            to="/share-your-story"
            class="inline-flex items-center justify-center gap-2 px-8 py-4 bg-white/10 backdrop-blur-sm text-white font-bold text-base rounded-2xl border border-white/20 hover:bg-white hover:text-[#1E3A8A] transition-all duration-300 active:scale-[0.97] focus:outline-none focus-visible:ring-2 focus-visible:ring-white focus-visible:ring-offset-4"
          >
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z" />
            </svg>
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
    <!-- SEARCH & FILTER BAR                                          -->
    <!-- ============================================================ -->
    <section ref="searchSection" class="py-6 bg-white border-b border-gray-100 sticky top-[68px] z-30 shadow-sm">
      <div class="container-custom">
        <div class="flex flex-col lg:flex-row gap-4 items-center">
          <!-- Search Input -->
          <div class="relative flex-1 w-full min-w-0">
            <svg class="absolute left-4 top-1/2 -translate-y-1/2 w-5 h-5 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
            </svg>
            <input
              v-model="searchQuery"
              type="text"
              placeholder="Search by title, topic, or keyword..."
              class="w-full pl-12 pr-10 py-3 bg-gray-50 border border-gray-200 rounded-xl focus:border-[#1E3A8A] focus:ring-2 focus:ring-[#1E3A8A]/10 focus:bg-white outline-none transition-all text-gray-700 placeholder:text-gray-400 text-sm"
              @input="onSearchInput"
            />
            <button
              v-if="searchQuery"
              @click="searchQuery = ''; resetAndFetch()"
              class="absolute right-3 top-1/2 -translate-y-1/2 w-7 h-7 bg-gray-300 rounded-full flex items-center justify-center text-white hover:bg-gray-400 transition-colors text-xs"
              aria-label="Clear search"
            >✕</button>
          </div>

          <!-- Filter Dropdowns -->
          <div class="flex flex-wrap gap-2.5 w-full lg:w-auto">
            <!-- Category Filter -->
            <select
              v-model="activeCategory"
              class="filter-select"
              @change="resetAndFetch()"
            >
              <option value="">All Categories</option>
              <option v-for="cat in categories" :key="cat.value" :value="cat.value">{{ cat.icon }} {{ cat.name }}</option>
            </select>

            <!-- Country Filter -->
            <select
              v-model="activeCountry"
              class="filter-select"
              @change="resetAndFetch()"
            >
              <option value="">All Countries</option>
              <option v-for="c in countries" :key="c" :value="c">{{ c }}</option>
            </select>

            <!-- Sort -->
            <select
              v-model="sortBy"
              class="filter-select"
              @change="resetAndFetch()"
            >
              <option value="newest">Most Recent</option>
              <option value="popular">Most Popular</option>
              <option value="featured">Featured Stories</option>
            </select>
          </div>
        </div>

        <!-- Active filters summary -->
        <div v-if="activeCategory || activeCountry || searchQuery" class="flex flex-wrap items-center gap-2 mt-3">
          <span class="text-xs text-gray-400">{{ totalResults }} result{{ totalResults !== 1 ? 's' : '' }}</span>
          <button @click="clearAllFilters" class="text-xs text-[#1E3A8A] font-semibold hover:underline ml-2">Clear all filters</button>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- FEATURED STORY HERO                                          -->
    <!-- ============================================================ -->
    <section v-if="featuredStory && !searchQuery && activeCategory === '' && activeCountry === '' && sortBy === 'newest'" class="py-16 bg-gray-50" aria-labelledby="featured-heading">
      <div class="container-custom">
        <div class="text-center mb-10">
          <span class="inline-block px-4 py-1.5 rounded-full bg-amber-50 text-[#F59E0B] text-sm font-semibold mb-4">⭐ Editor's Pick</span>
          <h2 id="featured-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900">Featured Story</h2>
        </div>

        <article class="relative rounded-3xl overflow-hidden shadow-2xl group">
          <router-link :to="`/stories/${featuredStory.slug}`" class="block">
            <div class="grid grid-cols-1 lg:grid-cols-5 min-h-[360px]">
              <!-- Image -->
              <div class="lg:col-span-3 relative bg-gray-200 min-h-[260px] lg:min-h-0">
                <img
                  v-if="featuredStory.featuredImage"
                  :src="featuredStory.featuredImage"
                  :alt="featuredStory.title"
                  class="absolute inset-0 w-full h-full object-cover group-hover:scale-105 transition-transform duration-700"
                />
                <div v-else class="absolute inset-0 flex items-center justify-center bg-gradient-to-br from-[#1E3A8A]/10 to-purple-100/50 text-7xl">📖</div>
                <div class="absolute inset-0 bg-gradient-to-r from-transparent via-transparent to-[#1E3A8A]/5 lg:hidden" />
              </div>

              <!-- Content -->
              <div class="lg:col-span-2 flex flex-col justify-center p-8 md:p-12 bg-white">
                <span class="inline-block px-3 py-1 bg-blue-50 text-[#1E3A8A] text-xs font-bold rounded-full w-fit mb-4">
                  {{ formatCategory(featuredStory.category) }}
                </span>
                <h3 class="text-2xl md:text-3xl font-headings font-bold text-gray-900 mb-3 group-hover:text-[#1E3A8A] transition-colors">
                  {{ featuredStory.title }}
                </h3>
                <p class="text-gray-600 leading-relaxed mb-6 line-clamp-3">
                  {{ featuredStory.excerpt || featuredStory.content?.substring(0, 200) }}
                </p>
                <div class="flex items-center gap-4 text-sm text-gray-500 mb-6">
                  <span>{{ featuredStory.authorName }}</span>
                  <span>·</span>
                  <span>{{ featuredStory.authorCountry }}</span>
                  <span>·</span>
                  <span>{{ featuredStory.readTime || '5 min read' }}</span>
                </div>
                <div class="flex items-center gap-2 text-[#1E3A8A] font-semibold text-sm group-hover:gap-3 transition-all">
                  Read Full Story
                  <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 8l4 4m0 0l-4 4m4-4H3" />
                  </svg>
                </div>
              </div>
            </div>
          </router-link>
        </article>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- STORIES GRID                                                 -->
    <!-- ============================================================ -->
    <section :class="['py-16', showFeatured ? 'bg-white' : 'bg-gray-50']" aria-labelledby="stories-heading">
      <div class="container-custom">
        <div class="flex flex-col md:flex-row md:items-end justify-between mb-10 gap-4">
          <div>
            <h2 id="stories-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-2">
              {{ sectionTitle }}
            </h2>
            <p class="text-gray-500">
              {{ sectionSubtitle }}
            </p>
          </div>
          <span class="text-sm text-gray-400">{{ totalResults }} {{ totalResults === 1 ? 'story' : 'stories' }}</span>
        </div>

        <!-- Loading Skeleton -->
        <div v-if="loading" class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
          <div v-for="n in 6" :key="n" class="bg-white rounded-2xl border border-gray-100 shadow-md overflow-hidden">
            <div class="aspect-[4/3] skeleton" />
            <div class="p-5 space-y-3">
              <div class="skeleton h-4 w-20 rounded-lg" />
              <div class="skeleton h-5 w-full rounded-lg" />
              <div class="skeleton h-4 w-full rounded-lg" />
              <div class="skeleton h-4 w-3/4 rounded-lg" />
            </div>
          </div>
        </div>

        <!-- Empty State -->
        <div v-else-if="!stories.length" class="text-center py-20 text-gray-400">
          <div class="w-20 h-20 mx-auto mb-6 rounded-full bg-gray-100 flex items-center justify-center text-4xl">
            {{ searchQuery || activeCategory || activeCountry ? '🔍' : '📝' }}
          </div>
          <p class="text-lg font-medium text-gray-600">
            {{ searchQuery || activeCategory || activeCountry ? 'No stories found' : 'No stories found' }}
          </p>
          <p class="text-sm mt-1 mb-6">
            {{ searchQuery || activeCategory || activeCountry ? 'Try adjusting your search or filters' : 'Try adjusting your search or filters' }}
          </p>
          <button
            v-if="searchQuery || activeCategory || activeCountry"
            @click="clearAllFilters"
            class="btn-primary text-sm"
          >
            Clear All Filters
          </button>
          <router-link v-else to="/share-your-story" class="btn-primary text-sm inline-block">
            Share Your Story
          </router-link>
        </div>

        <!-- Story Cards Grid -->
        <div v-else class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
          <article v-for="story in stories" :key="story.id" class="story-card group">
            <router-link :to="`/stories/${story.slug}`" class="block">
              <!-- Image -->
              <div class="relative aspect-[4/3] bg-gray-100 rounded-2xl overflow-hidden mb-4">
                <img
                  v-if="story.featuredImage"
                  :src="story.featuredImage"
                  :alt="story.title"
                  class="absolute inset-0 w-full h-full object-cover group-hover:scale-105 transition-transform duration-700"
                  loading="lazy"
                />
                <div v-else class="absolute inset-0 flex items-center justify-center bg-gradient-to-br from-blue-50 to-purple-50 text-4xl">📖</div>
                <!-- Category badge -->
                <span class="absolute top-3 left-3 px-2.5 py-1 bg-white/90 backdrop-blur-sm text-xs font-semibold text-[#1E3A8A] rounded-full shadow-sm">
                  {{ formatCategory(story.category) }}
                </span>
                <!-- Reading time -->
                <span class="absolute bottom-3 right-3 px-2.5 py-1 bg-black/60 backdrop-blur-sm text-white text-xs rounded-lg">
                  {{ story.readTime || '5 min read' }}
                </span>
                <!-- Views -->
                <span class="absolute top-3 right-3 px-2.5 py-1 bg-black/40 backdrop-blur-sm text-white text-xs rounded-full flex items-center gap-1">
                  <svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"/><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z"/></svg>
                  {{ story.viewsCount || 0 }}
                </span>
              </div>

              <!-- Content -->
              <h3 class="text-lg font-headings font-bold text-gray-900 mb-2 group-hover:text-[#1E3A8A] transition-colors line-clamp-2">
                {{ story.title }}
              </h3>
              <p class="text-sm text-gray-500 line-clamp-2 mb-4 leading-relaxed">
                {{ story.excerpt || story.content?.substring(0, 120) }}
              </p>

              <!-- Meta footer -->
              <div class="flex items-center justify-between text-xs text-gray-400 pt-3 border-t border-gray-100">
                <div class="flex items-center gap-1.5">
                  <div class="w-5 h-5 rounded-full bg-[#1E3A8A]/10 flex items-center justify-center text-[#1E3A8A] font-bold text-[10px]">
                    {{ (story.authorName || 'A')[0].toUpperCase() }}
                  </div>
                  <span>{{ story.authorName || 'Anonymous' }}</span>
                  <span v-if="story.authorCountry">· {{ story.authorCountry }}</span>
                </div>
                <span>{{ formatDate(story.publishedAt) }}</span>
              </div>
            </router-link>
          </article>
        </div>

        <!-- Pagination -->
        <div class="flex items-center justify-center gap-4 mt-12">
          <button
            v-if="currentPage > 0"
            @click="prevPage"
            class="px-6 py-3 bg-white border border-gray-200 text-gray-700 font-semibold rounded-xl hover:border-[#1E3A8A] hover:text-[#1E3A8A] transition-all flex items-center gap-2"
          >
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 19l-7-7 7-7"/></svg>
            Previous
          </button>

          <span v-if="totalPages > 1" class="text-sm text-gray-500">
            Page {{ currentPage + 1 }} of {{ totalPages }}
          </span>

          <button
            v-if="currentPage < totalPages - 1"
            @click="nextPage"
            class="px-6 py-3 bg-white border border-gray-200 text-gray-700 font-semibold rounded-xl hover:border-[#1E3A8A] hover:text-[#1E3A8A] transition-all flex items-center gap-2"
          >
            Next
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7"/></svg>
          </button>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- TRENDING STORIES                                             -->
    <!-- ============================================================ -->
    <section v-if="trendingStories.length && !searchQuery && !activeCategory && !activeCountry" class="py-16 md:py-20 bg-gray-50" aria-labelledby="trending-heading">
      <div class="container-custom">
        <div class="flex items-center gap-3 mb-10">
          <div class="w-10 h-10 rounded-xl bg-red-100 flex items-center justify-center">
            <svg class="w-5 h-5 text-red-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 7h8m0 0v8m0-8l-8 8-4-4-6 6" />
            </svg>
          </div>
          <h2 id="trending-heading" class="text-2xl md:text-3xl font-headings font-bold text-gray-900">Trending Stories</h2>
        </div>

        <div class="grid grid-cols-1 md:grid-cols-3 gap-5">
          <article v-for="(story, i) in trendingStories.slice(0, 3)" :key="story.id" class="trending-card group">
            <router-link :to="`/stories/${story.slug}`" class="block p-5">
              <div class="flex items-start gap-4">
                <div class="text-3xl font-bold font-headings" :class="['text-gray-200', i === 0 && 'text-[#F59E0B]', i === 1 && 'text-gray-300', i === 2 && 'text-amber-200'].filter(Boolean).join(' ')">
                  {{ String(i + 1).padStart(2, '0') }}
                </div>
                <div class="min-w-0">
                  <h3 class="font-headings font-bold text-gray-900 mb-1.5 group-hover:text-[#1E3A8A] transition-colors line-clamp-2">
                    {{ story.title }}
                  </h3>
                  <p class="text-sm text-gray-500 line-clamp-2 mb-3 leading-relaxed">
                    {{ story.excerpt || story.content?.substring(0, 100) }}
                  </p>
                  <div class="flex items-center gap-3 text-xs text-gray-400">
                    <span>{{ story.authorName || 'Anonymous' }}</span>
                    <span>·</span>
                    <span class="flex items-center gap-1">
                      <svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"/><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z"/></svg>
                      {{ story.viewsCount || 0 }}
                    </span>
                  </div>
                </div>
              </div>
            </router-link>
          </article>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- COMMUNITY IMPACT STATS (Animated)                             -->
    <!-- ============================================================ -->
    <section ref="impactSection" class="py-16 md:py-20 bg-white" aria-labelledby="impact-heading">
      <div class="container-custom">
        <div class="text-center mb-12">
          <span class="inline-block px-4 py-1.5 rounded-full bg-blue-50 text-[#1E3A8A] text-sm font-semibold mb-4">
            Community Impact
          </span>
          <h2 id="impact-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">
            Growing Together
          </h2>
          <p class="text-gray-500 max-w-xl mx-auto">
            Behind every number is a mother who found the courage to share her story.
          </p>
        </div>

        <div class="grid grid-cols-2 md:grid-cols-4 gap-5 max-w-4xl mx-auto">
          <div
            v-for="(stat, i) in impactStats"
            :key="i"
            class="impact-stat-card"
          >
            <div class="text-3xl md:text-4xl font-bold font-headings mb-1" :class="stat.color">
              <span v-if="countersVisible">{{ animatedCounts[i] }}+</span>
              <span v-else>0+</span>
            </div>
            <div class="text-sm text-gray-500 font-medium">{{ stat.label }}</div>
          </div>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- NEWSLETTER SECTION                                           -->
    <!-- ============================================================ -->
    <section class="py-16 md:py-20 bg-gray-50">
      <div class="container-custom max-w-3xl">
        <div class="bg-white rounded-3xl p-8 md:p-12 shadow-xl shadow-gray-200/50 border border-gray-100 text-center">
          <div class="w-16 h-16 mx-auto mb-5 rounded-2xl bg-blue-100 flex items-center justify-center">
            <svg class="w-8 h-8 text-[#1E3A8A]" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z" />
            </svg>
          </div>
          <h2 class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">Stay Inspired</h2>
          <p class="text-gray-500 mb-8 max-w-md mx-auto">
            Get new stories, podcast updates, and community highlights delivered to your inbox. No spam — just inspiration.
          </p>
          <form @submit.prevent="subscribeNewsletter" class="flex flex-col sm:flex-row gap-3 max-w-md mx-auto">
            <input
              v-model="newsletterEmail"
              type="email"
              required
              placeholder="your@email.com"
              class="flex-1 px-5 py-3.5 rounded-xl border-2 border-gray-200 focus:border-[#1E3A8A] focus:ring-4 focus:ring-blue-50 outline-none transition-all text-gray-700"
              :disabled="newsletterSubscribed"
            />
            <button
              type="submit"
              class="px-6 py-3.5 bg-gradient-to-r from-[#1E3A8A] to-[#1E40AF] text-white font-semibold rounded-xl hover:from-[#1E40AF] hover:to-[#1E3A8A] transition-all shadow-lg shadow-blue-200/50 active:scale-[0.97] disabled:opacity-60 disabled:cursor-not-allowed"
              :disabled="newsletterSubscribed"
            >
              {{ newsletterSubscribed ? '✓ Subscribed' : 'Subscribe' }}
            </button>
          </form>
          <p v-if="newsletterError" class="text-red-500 text-sm mt-3">{{ newsletterError }}</p>
          <div class="flex items-center justify-center gap-4 mt-6 text-xs text-gray-400">
            <span>✨ New stories</span><span>·</span>
            <span>🎙️ Podcast updates</span><span>·</span>
            <span>💌 Community events</span>
          </div>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- SHARE YOUR STORY CTA                                         -->
    <!-- ============================================================ -->
    <section class="relative py-20 md:py-28 overflow-hidden bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF]">
      <div class="absolute inset-0 pointer-events-none" aria-hidden="true">
        <div class="absolute top-10 right-10 w-80 h-80 bg-amber-500/10 rounded-full blur-3xl" />
        <div class="absolute bottom-10 left-10 w-80 h-80 bg-purple-500/10 rounded-full blur-3xl" />
      </div>
      <div class="container-custom relative z-10 text-center max-w-3xl">
        <h2 class="text-3xl md:text-5xl font-headings font-bold text-white mb-5 leading-tight">
          Your Story Could Inspire<br class="hidden sm:block" /> Another Mother Today
        </h2>
        <p class="text-lg text-blue-200 leading-relaxed mb-10 max-w-2xl mx-auto">
          Every journey matters. Share your experience and light the path for another mother walking the same road.
        </p>
        <div class="flex flex-col sm:flex-row justify-center gap-4">
          <router-link
            to="/share-your-story"
            class="group inline-flex items-center justify-center gap-2.5 px-8 py-4 bg-gradient-to-r from-[#F59E0B] to-[#FBBF24] text-[#1E3A8A] font-bold text-base rounded-2xl shadow-xl shadow-amber-200/50 hover:shadow-2xl hover:shadow-amber-200/60 hover:from-[#FBBF24] hover:to-[#F59E0B] transition-all duration-300 active:scale-[0.97]"
          >
            <svg class="w-5 h-5 transition-transform group-hover:rotate-12" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z"/></svg>
            Share Your Story
          </router-link>
          <router-link
            to="/contact"
            class="inline-flex items-center justify-center gap-2 px-8 py-4 bg-white/10 backdrop-blur-sm text-white font-bold text-base rounded-2xl border border-white/20 hover:bg-white hover:text-[#1E3A8A] transition-all duration-300 active:scale-[0.97]"
          >
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"/></svg>
            Contact Us
          </router-link>
        </div>
        <p class="text-blue-200/60 text-sm mt-8">Your privacy matters. Share only what you're comfortable with.</p>
      </div>
    </section>

    <PublicFooter />
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted, nextTick } from 'vue'
import { useRoute } from 'vue-router'
import { useStoriesStore } from '@/stores/stories'
import { contactApi } from '@/api/contact'
import PublicHeader from '@/components/layout/PublicHeader.vue'
import PublicFooter from '@/components/layout/PublicFooter.vue'

const route = useRoute()
const store = useStoriesStore()
const searchSection = ref(null)

// ── Data ────────────────────────────────────────────────────────
const stories = ref([])
const featuredStory = ref(null)
const trendingStories = ref([])
const searchQuery = ref('')
const activeCategory = ref('')
const activeCountry = ref('')
const sortBy = ref('newest')
const currentPage = ref(0)
const totalPages = ref(0)
const totalResults = ref(0)
const loading = ref(false)
const PAGE_SIZE = 9
let searchTimer = null

// ── Newsletter ──────────────────────────────────────────────────
const newsletterEmail = ref('')
const newsletterSubscribed = ref(false)
const newsletterError = ref('')

// ── Impact Stats ────────────────────────────────────────────────
const impactStats = [
  { label: 'Stories Shared', value: 1200, color: 'text-[#1E3A8A]' },
  { label: 'Podcast Episodes', value: 55, color: 'text-[#F59E0B]' },
  { label: 'Countries Reached', value: 120, color: 'text-emerald-600' },
  { label: 'Mothers Inspired', value: 5000, color: 'text-purple-600' }
]
const animatedCounts = ref([0, 0, 0, 0])
const countersVisible = ref(false)
let impactObserver = null

// ── Filters Data ────────────────────────────────────────────────
const categories = [
  { icon: '🌟', name: 'Success Stories', value: 'SUCCESS_STORY' },
  { icon: '💪', name: 'Struggle & Overcoming', value: 'STRUGGLE' },
  { icon: '✨', name: 'Inspiration', value: 'INSPIRATION' },
  { icon: '👶', name: 'Parenting', value: 'PARENTING' },
  { icon: '💼', name: 'Career & Independence', value: 'CAREER' },
  { icon: '📚', name: 'Education & Growth', value: 'EDUCATION' },
  { icon: '💰', name: 'Financial Journey', value: 'FINANCE' },
  { icon: '💚', name: 'Health & Wellness', value: 'HEALTH' },
  { icon: '📖', name: 'Personal Story', value: 'PERSONAL_STORY' },
  { icon: '📋', name: 'Other', value: 'OTHER' }
]

// Common countries for the filter dropdown
const countries = [
  'Kenya', 'Nigeria', 'South Africa', 'Ghana', 'Uganda', 'Tanzania', 'Rwanda',
  'United States', 'United Kingdom', 'Canada', 'India', 'Philippines', 'Australia',
  'Zimbabwe', 'Malawi', 'Zambia', 'Botswana', 'Namibia', 'Cameroon'
]

// ── Computed ────────────────────────────────────────────────────
const showFeatured = computed(() => featuredStory.value && !searchQuery.value && activeCategory.value === '' && activeCountry.value === '' && sortBy.value === 'newest')

const sectionTitle = computed(() => {
  if (searchQuery.value) return `Results for "${searchQuery.value}"`
  if (activeCategory.value) return categories.find(c => c.value === activeCategory.value)?.name || 'Stories'
  if (activeCountry.value) return `Stories from ${activeCountry.value}`
  if (sortBy.value === 'popular') return 'Most Popular Stories'
  if (sortBy.value === 'featured') return 'Featured Stories'
  return 'All Stories'
})

const sectionSubtitle = computed(() => {
  if (searchQuery.value) return `Found ${totalResults.value} matching stories`
  if (activeCategory.value) return 'Browse stories in this category'
  if (activeCountry.value) return `Voices from ${activeCountry.value}`
  if (sortBy.value === 'popular') return 'Stories our readers love most'
  if (sortBy.value === 'featured') return 'Editor-curated stories that shine'
  return 'Discover authentic journeys from mothers worldwide'
})

// ── Methods ─────────────────────────────────────────────────────
function formatDate(d) {
  if (!d) return ''
  try { return new Date(d).toLocaleDateString('en-US', { year: 'numeric', month: 'short', day: 'numeric' }) }
  catch { return d }
}

function formatCategory(cat) {
  if (!cat) return 'Story'
  return cat.replace(/_/g, ' ').replace(/\b\w/g, c => c.toUpperCase())
}

function scrollToSearch() {
  searchSection.value?.scrollIntoView({ behavior: 'smooth', block: 'start' })
}

function onSearchInput() {
  clearTimeout(searchTimer)
  searchTimer = setTimeout(() => resetAndFetch(), 300)
}

function resetAndFetch() {
  currentPage.value = 0
  fetchStories()
}

function clearAllFilters() {
  searchQuery.value = ''
  activeCategory.value = ''
  activeCountry.value = ''
  sortBy.value = 'newest'
  resetAndFetch()
}

function prevPage() {
  if (currentPage.value > 0) {
    currentPage.value--
    fetchStories(true)
    window.scrollTo({ top: searchSection.value?.offsetTop || 0, behavior: 'smooth' })
  }
}

function nextPage() {
  if (currentPage.value < totalPages.value - 1) {
    currentPage.value++
    fetchStories(true)
    window.scrollTo({ top: searchSection.value?.offsetTop || 0, behavior: 'smooth' })
  }
}

async function fetchStories(silent = false) {
  if (!silent) loading.value = true
  try {
    const params = {
      page: currentPage.value,
      size: PAGE_SIZE,
      ...(searchQuery.value && { search: searchQuery.value }),
      ...(activeCategory.value && { category: activeCategory.value }),
      ...(activeCountry.value && { country: activeCountry.value }),
      ...(sortBy.value !== 'newest' && { sort: sortBy.value })
    }
    await store.fetchStories(params)
    stories.value = store.stories || []
    totalPages.value = store.pagination?.totalPages || 0
    totalResults.value = store.pagination?.totalElements || 0
  } catch {
    stories.value = []
  } finally {
    loading.value = false
  }
}

async function fetchFeatured() {
  try {
    await store.fetchFeaturedStories()
    const all = store.featuredStories || []
    featuredStory.value = all[0] || null
    trendingStories.value = [...all].sort((a, b) => (b.viewsCount || 0) - (a.viewsCount || 0)).slice(0, 3)
  } catch {}
}

async function subscribeNewsletter() {
  newsletterError.value = ''
  try {
    await contactApi.subscribeNewsletter({ email: newsletterEmail.value })
    newsletterSubscribed.value = true
  } catch {
    newsletterError.value = 'Something went wrong. Please try again.'
  }
}

// ── Animated Counters ───────────────────────────────────────────
function animateCounters() {
  countersVisible.value = true
  impactStats.forEach((stat, i) => {
    const target = stat.value
    const duration = 2000
    const steps = 50
    const increment = target / steps
    let current = 0
    const timer = setInterval(() => {
      current += increment
      if (current >= target) { animatedCounts.value[i] = target; clearInterval(timer) }
      else animatedCounts.value[i] = Math.floor(current)
    }, duration / steps)
  })
}

// ── Scroll Position Save/Restore ────────────────────────────────
function saveScrollPosition() {
  const routeName = route.name
  if (routeName) {
    sessionStorage.setItem(`ssm_scroll_${routeName}`, window.scrollY.toString())
  }
}

// ── Lifecycle ───────────────────────────────────────────────────
onMounted(async () => {
  await Promise.all([fetchStories(), fetchFeatured()])
  await nextTick()
  const el = document.querySelector('.impact-stat-card')
  if (el) {
    impactObserver = new IntersectionObserver((entries) => {
      if (entries[0].isIntersecting) { animateCounters(); impactObserver.disconnect() }
    }, { threshold: 0.3 })
    impactObserver.observe(el)
  }
})

onUnmounted(() => {
  saveScrollPosition()
  if (impactObserver) impactObserver.disconnect()
})
</script>

<style scoped>
/* ========== FILTER SELECTS ========== */
.filter-select {
  @apply px-4 py-2.5 text-sm font-medium bg-gray-50 border border-gray-200 rounded-xl;
  @apply text-gray-700 focus:border-[#1E3A8A] focus:ring-2 focus:ring-[#1E3A8A]/10 focus:bg-white;
  @apply outline-none transition-all cursor-pointer appearance-none;
  background-image: url('data:image/svg+xml,%3Csvg xmlns=%27http://www.w3.org/2000/svg%27 fill=%27none%27 stroke=%27%239CA3AF%27 viewBox=%270 0 24 24%27%3E%3Cpath stroke-linecap=%27round%27 stroke-linejoin=%27round%27 stroke-width=%272%27 d=%27M19 9l-7 7-7-7%27/%3E%3C/svg%3E');
  background-position: right 10px center;
  background-size: 16px;
  background-repeat: no-repeat;
  padding-right: 32px;
}

/* ========== SKELETON LOADING ========== */
.skeleton {
  @apply bg-gradient-to-r from-gray-100 via-gray-50 to-gray-100 animate-pulse;
  background-size: 200% 100%;
}

/* ========== STORY CARD ========== */
.story-card {
  @apply bg-white rounded-2xl p-4 border border-gray-100 shadow-md;
  @apply hover:shadow-xl hover:-translate-y-1 transition-all duration-500;
}

/* ========== TRENDING CARD ========== */
.trending-card {
  @apply bg-white rounded-2xl border border-gray-100 shadow-md;
  @apply hover:shadow-lg hover:-translate-y-1 transition-all duration-300;
}

/* ========== IMPACT STAT CARD ========== */
.impact-stat-card {
  @apply bg-white rounded-2xl p-6 text-center border border-gray-100 shadow-sm;
  @apply hover:shadow-md hover:-translate-y-1 transition-all duration-300;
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
