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

      <div class="container-custom relative z-10">
        <div class="grid grid-cols-1 lg:grid-cols-2 gap-12 lg:gap-16 items-center">
          <!-- Left: Content -->
          <div class="text-white">
            <div class="inline-flex items-center gap-2 px-4 py-1.5 rounded-full bg-white/10 border border-white/15 text-white/90 text-sm font-medium mb-6 animate-fade-in-up backdrop-blur-sm">
              <span class="w-2 h-2 rounded-full bg-red-400 animate-pulse" aria-hidden="true" />
              <span>New episodes weekly</span>
            </div>

            <h1
              id="hero-heading"
              class="text-4xl sm:text-5xl md:text-6xl font-headings font-bold text-white mb-6 leading-tight animate-fade-in-up animation-delay-200"
            >
              The <span class="text-[#F59E0B]">SSM</span> Podcast
            </h1>

            <p class="text-lg md:text-xl text-blue-200 leading-relaxed mb-6 animate-fade-in-up animation-delay-300">
              Authentic conversations with single mothers from around the world.
              Real voices, real struggles, real triumphs — new episodes every week.
            </p>

            <!-- Hero Stats -->
            <div class="flex flex-wrap gap-6 text-sm text-blue-200 mb-8 animate-fade-in-up animation-delay-300">
              <div class="flex items-center gap-2">
                <span class="text-2xl font-bold text-white">{{ formatNumber(channelStats.videoCount || channelStats.totalVideosFetched || episodes.length) }}</span> Videos
              </div>
              <div class="flex items-center gap-2">
                <span class="text-2xl font-bold text-white">{{ heroViewCount }}</span> Views
              </div>
              <div class="flex items-center gap-2">
                <span class="text-2xl font-bold text-white">🌍</span> Global Community
              </div>
            </div>

            <!-- CTA Buttons -->
            <div class="flex flex-col sm:flex-row gap-4 animate-fade-in-up animation-delay-400">
              <a
                :href="channelUrl"
                target="_blank"
                rel="noopener noreferrer"
                class="group inline-flex items-center justify-center gap-2.5 px-8 py-4 bg-gradient-to-r from-[#F59E0B] to-[#FBBF24] text-[#1E3A8A] font-bold text-base rounded-2xl shadow-xl shadow-amber-200/50 hover:shadow-2xl hover:shadow-amber-200/60 hover:from-[#FBBF24] hover:to-[#F59E0B] transition-all duration-300 active:scale-[0.97] focus:outline-none focus-visible:ring-2 focus-visible:ring-[#F59E0B] focus-visible:ring-offset-4"
              >
                <svg class="w-5 h-5 text-red-500" fill="currentColor" viewBox="0 0 24 24"><path d="M19.615 3.184c-3.604-.246-11.631-.245-15.23 0-3.897.266-4.356 2.62-4.385 8.816.029 6.185.484 8.549 4.385 8.816 3.6.245 11.626.246 15.23 0 3.897-.266 4.356-2.62 4.385-8.816-.029-6.185-.484-8.549-4.385-8.816zm-10.615 12.816v-8l8 3.993-8 4.007z"/></svg>
                Watch on YouTube
              </a>
              <button
                class="inline-flex items-center justify-center gap-2 px-8 py-4 bg-white/10 backdrop-blur-sm text-white font-bold text-base rounded-2xl border border-white/20 hover:bg-white hover:text-[#1E3A8A] transition-all duration-300 active:scale-[0.97] focus:outline-none focus-visible:ring-2 focus-visible:ring-white focus-visible:ring-offset-4"
                @click="scrollToEpisodes"
              >
                Browse Episodes
                <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"/></svg>
              </button>
            </div>
          </div>

          <!-- Right: Latest Episode Preview Card -->
          <div v-if="latestEpisode" class="relative animate-fade-in-right">
            <div class="relative rounded-3xl overflow-hidden shadow-2xl shadow-black/30 border border-white/10">
              <LazyYouTubePlayer
                :video-id="latestEpisode.youtubeVideoId"
                :title="latestEpisode.title"
                :thumbnail-url="latestEpisode.thumbnailUrl"
                :embed-url="latestEpisode.embedUrl"
                class="aspect-video bg-gray-900"
              />
              <div class="absolute bottom-0 left-0 right-0 bg-gradient-to-t from-black/90 via-black/60 to-transparent p-6 pointer-events-none">
                <span class="px-3 py-1 bg-[#F59E0B]/90 text-[#1E3A8A] text-xs font-bold rounded-full mb-3 inline-block">⭐ Latest Episode</span>
                <h2 class="text-xl font-headings font-bold text-white mb-1 line-clamp-2">{{ latestEpisode.title }}</h2>
                <p class="text-blue-200 text-sm">{{ latestEpisode.duration || '' }} · {{ latestEpisode.category || formatDate(latestEpisode.publishedAt) }}</p>
              </div>
            </div>
            <div class="absolute -inset-4 bg-gradient-to-r from-amber-500/20 via-blue-500/20 to-purple-500/20 rounded-[2rem] blur-2xl -z-10 animate-float-slow" aria-hidden="true" />
          </div>
          <!-- Hero loading skeleton -->
          <div v-else-if="loading" class="relative animate-fade-in-right">
            <div class="relative rounded-3xl overflow-hidden shadow-2xl shadow-black/30 border border-white/10">
              <div class="aspect-video skeleton rounded-none" />
              <div class="absolute bottom-0 left-0 right-0 bg-gradient-to-t from-black/80 to-transparent p-6 space-y-3">
                <div class="skeleton h-5 w-24 rounded-full bg-white/20" />
                <div class="skeleton h-6 w-full rounded-lg bg-white/20" />
                <div class="skeleton h-4 w-32 rounded-lg bg-white/20" />
              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="absolute bottom-0 left-0 right-0" aria-hidden="true">
        <svg viewBox="0 0 1440 80" fill="none" xmlns="http://www.w3.org/2000/svg" preserveAspectRatio="none" class="w-full h-12 md:h-20">
          <path d="M0 80L60 66.7C120 53.3 240 26.7 360 20C480 13.3 600 26.7 720 33.3C840 40 960 40 1080 33.3C1200 26.7 1320 13.3 1380 6.7L1440 0V80H1380C1320 80 1200 80 1080 80C960 80 840 80 720 80C600 80 480 80 360 80C240 80 120 80 60 80H0Z" fill="#F9FAFB"/>
        </svg>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- LIVE STREAM SECTION                                          -->
    <!-- ============================================================ -->
    <section v-if="liveStream" class="py-10 bg-gray-50" aria-labelledby="live-heading">
      <div class="container-custom max-w-5xl">
        <div class="bg-gradient-to-r from-red-600 to-red-500 rounded-3xl overflow-hidden shadow-2xl shadow-red-200/50">
          <div class="p-4 md:p-6 flex items-center gap-4 border-b border-red-400/30">
            <div class="flex items-center gap-2.5 px-4 py-2 bg-white/20 backdrop-blur-sm rounded-full flex-shrink-0">
              <span class="w-2.5 h-2.5 rounded-full bg-white animate-pulse" aria-hidden="true" />
              <span class="text-white font-bold text-sm tracking-wide uppercase">Live Now</span>
            </div>
            <h2 id="live-heading" class="text-white font-headings font-bold text-lg md:text-xl flex-1 truncate">
              {{ liveStream.title }}
            </h2>
            <a
              :href="liveStream.watchUrl || `https://www.youtube.com/watch?v=${liveStream.youtubeVideoId}`"
              target="_blank"
              rel="noopener noreferrer"
              class="flex-shrink-0 inline-flex items-center gap-1.5 px-4 py-2 bg-white/20 backdrop-blur-sm text-white text-sm font-semibold rounded-xl hover:bg-white/30 transition-all"
            >
              <svg class="w-4 h-4" fill="currentColor" viewBox="0 0 24 24"><path d="M19.615 3.184c-3.604-.246-11.631-.245-15.23 0-3.897.266-4.356 2.62-4.385 8.816.029 6.185.484 8.549 4.385 8.816 3.6.245 11.626.246 15.23 0 3.897-.266 4.356-2.62 4.385-8.816-.029-6.185-.484-8.549-4.385-8.816zm-10.615 12.816v-8l8 3.993-8 4.007z"/></svg>
              Watch on YouTube
            </a>
          </div>
          <div class="aspect-video bg-black">
            <LazyYouTubePlayer
              :video-id="liveStream.youtubeVideoId"
              :title="liveStream.title"
              :thumbnail-url="liveStream.thumbnailUrl"
              :embed-url="liveStream.embedUrl"
              :autoplay="true"
            />
          </div>
        </div>
      </div>
    </section>

    <!-- Live Offline State -->
    <section v-else-if="liveStreamChecked" class="py-10 bg-gray-50" aria-labelledby="live-offline-heading">
      <div class="container-custom max-w-3xl">
        <div class="bg-white rounded-3xl p-8 md:p-10 border border-gray-100 shadow-lg text-center">
          <div class="w-16 h-16 mx-auto mb-5 rounded-2xl bg-gray-100 flex items-center justify-center">
            <svg class="w-8 h-8 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15.536 8.464a5 5 0 010 7.072m2.828-9.9a9 9 0 010 12.728M5.586 15H4a1 1 0 01-1-1v-4a1 1 0 011-1h1.586l4.707-4.707C10.923 3.663 12 4.109 12 5v14c0 .891-1.077 1.337-1.707.707L5.586 15z" />
            </svg>
          </div>
          <h2 id="live-offline-heading" class="text-xl font-headings font-bold text-gray-900 mb-2">We're Not Live Right Now</h2>
          <p class="text-gray-500 mb-6">Subscribe to our YouTube channel and turn on notifications so you never miss a live stream.</p>
          <a
            :href="channelUrl"
            target="_blank"
            rel="noopener noreferrer"
            class="inline-flex items-center gap-2 px-6 py-3 bg-[#FF0000] text-white font-bold rounded-xl hover:bg-red-600 transition-all shadow-lg shadow-red-200/50 active:scale-[0.97]"
          >
            <svg class="w-5 h-5" fill="currentColor" viewBox="0 0 24 24"><path d="M19.615 3.184c-3.604-.246-11.631-.245-15.23 0-3.897.266-4.356 2.62-4.385 8.816.029 6.185.484 8.549 4.385 8.816 3.6.245 11.626.246 15.23 0 3.897-.266 4.356-2.62 4.385-8.816-.029-6.185-.484-8.549-4.385-8.816zm-10.615 12.816v-8l8 3.993-8 4.007z"/></svg>
            Subscribe on YouTube
          </a>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- SEARCH & CATEGORY FILTERS                                    -->
    <!-- ============================================================ -->
    <section ref="episodesSection" class="py-6 bg-white border-b border-gray-100 sticky top-[68px] z-30 shadow-sm">
      <div class="container-custom">
        <div class="flex flex-col lg:flex-row gap-4 items-center">
          <!-- Search -->
          <div class="relative flex-1 w-full min-w-0">
            <svg class="absolute left-4 top-1/2 -translate-y-1/2 w-5 h-5 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
            </svg>
            <input
              v-model="searchQuery"
              type="text"
              placeholder="Search episodes, topics, or keywords..."
              class="w-full pl-12 pr-10 py-3 bg-gray-50 border border-gray-200 rounded-xl focus:border-[#1E3A8A] focus:ring-2 focus:ring-[#1E3A8A]/10 focus:bg-white outline-none transition-all text-gray-700 placeholder:text-gray-400 text-sm"
              @input="onSearchInput"
            />
            <button
              v-if="searchQuery"
              @click="searchQuery = ''"
              class="absolute right-3 top-1/2 -translate-y-1/2 w-7 h-7 bg-gray-300 rounded-full flex items-center justify-center text-white hover:bg-gray-400 transition-colors text-xs"
              aria-label="Clear search"
            >✕</button>
          </div>

          <!-- Sort -->
          <select
            v-model="sortBy"
            class="filter-select w-full lg:w-auto"
            @change="resetDisplay"
          >
            <option value="newest">Most Recent</option>
            <option value="popular">Most Popular</option>
          </select>
        </div>

        <!-- Results count -->
        <p class="text-xs text-gray-400 mt-2">
          {{ filteredEpisodes.length }} episode{{ filteredEpisodes.length !== 1 ? 's' : '' }}
          <span v-if="searchQuery">for "{{ searchQuery }}"</span>
        </p>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- FEATURED EPISODES                                            -->
    <!-- ============================================================ -->
    <section v-if="featuredEpisodes.length && !searchQuery" class="py-16 bg-gray-50" aria-labelledby="featured-heading">
      <div class="container-custom">
        <div class="text-center mb-10">
          <span class="inline-block px-4 py-1.5 rounded-full bg-amber-50 text-[#F59E0B] text-sm font-semibold mb-4">⭐ Editor's Picks</span>
          <h2 id="featured-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900">Featured Episodes</h2>
        </div>

        <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6 max-w-5xl mx-auto">
          <article
            v-for="ep in featuredEpisodes.slice(0, 3)"
            :key="ep.id || ep.youtubeVideoId"
            class="video-card group cursor-pointer"
            @click="openEpisodeDetail(ep)"
          >
            <div class="relative aspect-video bg-gray-900 rounded-2xl overflow-hidden mb-4 shadow-lg">
              <img
                v-if="ep.youtubeVideoId"
                :src="ep.thumbnailUrl || `https://img.youtube.com/vi/${ep.youtubeVideoId}/hqdefault.jpg`"
                :alt="ep.title"
                class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-700"
                loading="lazy"
                @error="onThumbnailError($event, ep)"
              />
              <div v-else class="w-full h-full flex items-center justify-center bg-gradient-to-br from-blue-900 to-purple-900 text-5xl">🎙️</div>
              <span v-if="ep.duration" class="absolute bottom-3 right-3 px-2.5 py-1 bg-black/75 backdrop-blur-sm text-white text-xs font-medium rounded-lg">{{ ep.duration }}</span>
              <div class="absolute inset-0 bg-black/0 group-hover:bg-black/30 transition-all flex items-center justify-center">
                <div class="w-14 h-14 bg-[#F59E0B] rounded-full flex items-center justify-center opacity-0 group-hover:opacity-100 transition-all shadow-2xl group-hover:scale-110">
                  <svg class="w-6 h-6 text-[#1E3A8A] ml-0.5" fill="currentColor" viewBox="0 0 24 24"><path d="M8 5v14l11-7z"/></svg>
                </div>
              </div>
            </div>
            <span class="inline-block px-2.5 py-0.5 bg-amber-50 text-[#F59E0B] text-xs font-bold rounded-full mb-2">Featured</span>
            <h3 class="font-headings font-bold text-gray-900 mb-1 group-hover:text-[#1E3A8A] transition-colors line-clamp-2">{{ ep.title }}</h3>
            <p class="text-sm text-gray-500 line-clamp-2">{{ ep.description || 'Watch this featured episode on our YouTube channel.' }}</p>
          </article>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- VIDEO LIBRARY GRID                                           -->
    <!-- ============================================================ -->
    <section :class="['py-16', featuredVisible && !searchQuery ? 'bg-white' : 'bg-gray-50']" aria-labelledby="library-heading">
      <div class="container-custom">
        <div class="flex flex-col md:flex-row md:items-end justify-between mb-10 gap-4">
          <div>
            <h2 id="library-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-2">
              {{ libraryTitle }}
            </h2>
            <p class="text-gray-500">{{ librarySubtitle }}</p>
          </div>
          <a :href="channelUrl" target="_blank" rel="noopener noreferrer"
             class="inline-flex items-center gap-2 px-5 py-3 bg-[#1E3A8A] text-white font-semibold rounded-xl hover:bg-[#1E40AF] transition-all shadow-lg shadow-blue-200/50 group">
            <svg class="w-5 h-5 text-red-400" fill="currentColor" viewBox="0 0 24 24"><path d="M19.615 3.184c-3.604-.246-11.631-.245-15.23 0-3.897.266-4.356 2.62-4.385 8.816.029 6.185.484 8.549 4.385 8.816 3.6.245 11.626.246 15.23 0 3.897-.266 4.356-2.62 4.385-8.816-.029-6.185-.484-8.549-4.385-8.816zm-10.615 12.816v-8l8 3.993-8 4.007z"/></svg>
            Subscribe on YouTube
            <svg class="w-4 h-4 transition-transform group-hover:translate-x-1" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 8l4 4m0 0l-4 4m4-4H3"/></svg>
          </a>
        </div>

        <!-- Loading skeletons -->
        <div v-if="loading" class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-6">
          <div v-for="n in 6" :key="n" class="video-card">
            <div class="aspect-video skeleton rounded-2xl mb-4" />
            <div class="space-y-3">
              <div class="skeleton h-4 w-20 rounded-lg" />
              <div class="skeleton h-5 w-full rounded-lg" />
              <div class="skeleton h-4 w-3/4 rounded-lg" />
            </div>
          </div>
        </div>

        <!-- Error state -->
        <div v-else-if="fetchError" class="text-center py-20">
          <div class="text-6xl mb-4">⚠️</div>
          <h3 class="text-xl font-headings font-bold text-gray-900 mb-2">Unable to Load Videos</h3>
          <p class="text-gray-500 mb-6 max-w-md mx-auto">{{ fetchError }}</p>
          <button
            @click="retryFetch"
            class="inline-flex items-center gap-2 px-6 py-3 bg-[#1E3A8A] text-white font-semibold rounded-xl hover:bg-[#1E40AF] transition-all shadow-lg"
          >
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15"/></svg>
            Retry
          </button>
        </div>

        <!-- Empty state -->
        <div v-else-if="!filteredEpisodes.length" class="text-center py-20 text-gray-400">
          <div class="text-6xl mb-4">{{ searchQuery ? '🔍' : '🎙️' }}</div>
          <p class="text-lg font-medium">{{ searchQuery ? 'No episodes match your search.' : 'No episodes published yet.' }}</p>
          <p class="text-sm mt-1">{{ searchQuery ? 'Try adjusting your search terms.' : 'Subscribe to our YouTube channel to catch new episodes.' }}</p>
          <button v-if="searchQuery" @click="searchQuery = ''" class="text-[#1E3A8A] font-semibold mt-3 hover:underline">Clear search</button>
        </div>

        <!-- Video Grid -->
        <div v-else class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-6">
          <article
            v-for="ep in displayedEpisodes"
            :key="ep.id || ep.youtubeVideoId"
            class="video-card group cursor-pointer"
            @click="openEpisodeDetail(ep)"
          >
            <div class="relative aspect-video bg-gray-900 rounded-2xl overflow-hidden mb-4 shadow-lg">
              <img
                v-if="ep.youtubeVideoId"
                :src="ep.thumbnailUrl || `https://img.youtube.com/vi/${ep.youtubeVideoId}/hqdefault.jpg`"
                :alt="ep.title"
                class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-700"
                loading="lazy"
                @error="onThumbnailError($event, ep)"
              />
              <div v-else class="w-full h-full flex items-center justify-center bg-gradient-to-br from-blue-900 to-purple-900 text-5xl">🎙️</div>
              <span v-if="ep.duration" class="absolute bottom-3 right-3 px-2.5 py-1 bg-black/75 backdrop-blur-sm text-white text-xs font-medium rounded-lg">{{ ep.duration }}</span>
              <div class="absolute inset-0 bg-black/0 group-hover:bg-black/30 transition-all flex items-center justify-center">
                <div class="w-14 h-14 bg-[#F59E0B] rounded-full flex items-center justify-center opacity-0 group-hover:opacity-100 transition-all shadow-2xl group-hover:scale-110">
                  <svg class="w-6 h-6 text-[#1E3A8A] ml-0.5" fill="currentColor" viewBox="0 0 24 24"><path d="M8 5v14l11-7z"/></svg>
                </div>
              </div>
              <!-- Live badge -->
              <span v-if="ep.isLive" class="absolute top-3 left-3 px-2.5 py-1 bg-red-600 text-white text-xs font-bold rounded-lg flex items-center gap-1.5">
                <span class="w-1.5 h-1.5 rounded-full bg-white animate-pulse" /> LIVE
              </span>
            </div>
            <div class="flex items-center gap-2 mb-2 flex-wrap">
              <span v-if="ep.category" class="px-2.5 py-0.5 bg-blue-50 text-[#1E3A8A] text-xs font-semibold rounded-full">{{ ep.category }}</span>
              <span class="text-xs text-gray-400">{{ formatDate(ep.publishedAt) }}</span>
              <span class="text-xs text-gray-400 flex items-center gap-1">
                <svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"/><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z"/></svg>
                {{ formatNumber(ep.viewCount || 0) }}
              </span>
            </div>
            <h3 class="font-headings font-bold text-gray-900 mb-1 group-hover:text-[#1E3A8A] transition-colors line-clamp-2">{{ ep.title }}</h3>
            <p class="text-sm text-gray-500 line-clamp-2 mb-3">{{ ep.description || 'Watch this episode on our YouTube channel.' }}</p>
            <span class="inline-flex items-center gap-1 text-sm font-semibold text-[#1E3A8A] group-hover:gap-2 transition-all">
              Watch Episode
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M14 5l7 7m0 0l-7 7m7-7H3"/></svg>
            </span>
          </article>
        </div>

        <!-- Load More -->
        <div v-if="displayedEpisodes.length < filteredEpisodes.length" class="text-center mt-12">
          <button
            @click="loadMore"
            class="px-10 py-4 bg-white border-2 border-gray-200 text-gray-700 font-semibold rounded-2xl hover:border-[#1E3A8A] hover:text-[#1E3A8A] hover:shadow-lg transition-all active:scale-[0.98]"
          >
            Load More Episodes
            <span class="text-sm text-gray-400 ml-2">({{ filteredEpisodes.length - displayedEpisodes.length }} remaining)</span>
          </button>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- MOST WATCHED EPISODES                                        -->
    <!-- ============================================================ -->
    <section v-if="mostWatched.length && !searchQuery" class="py-16 md:py-20 bg-white" aria-labelledby="watched-heading">
      <div class="container-custom">
        <div class="flex items-center gap-3 mb-10">
          <div class="w-10 h-10 rounded-xl bg-red-100 flex items-center justify-center">
            <svg class="w-5 h-5 text-red-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 7h8m0 0v8m0-8l-8 8-4-4-6 6" />
            </svg>
          </div>
          <h2 id="watched-heading" class="text-2xl md:text-3xl font-headings font-bold text-gray-900">Most Watched Episodes</h2>
        </div>

        <div class="grid grid-cols-1 md:grid-cols-3 gap-5">
          <article
            v-for="(ep, i) in mostWatched.slice(0, 3)"
            :key="ep.id || ep.youtubeVideoId"
            class="most-watched-card group cursor-pointer"
            @click="openEpisodeDetail(ep)"
          >
            <div class="p-5 flex items-start gap-4">
              <div class="text-3xl font-bold font-headings flex-shrink-0" :class="i === 0 ? 'text-[#F59E0B]' : i === 1 ? 'text-gray-300' : 'text-amber-200'">
                {{ String(i + 1).padStart(2, '0') }}
              </div>
              <div class="min-w-0">
                <h3 class="font-headings font-bold text-gray-900 mb-1.5 group-hover:text-[#1E3A8A] transition-colors line-clamp-2">{{ ep.title }}</h3>
                <p class="text-sm text-gray-500 line-clamp-2 mb-3 leading-relaxed">{{ ep.description || '' }}</p>
                <div class="flex items-center gap-3 text-xs text-gray-400">
                  <span>{{ ep.duration || '' }}</span>
                  <span>·</span>
                  <span class="flex items-center gap-1">
                    <svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"/><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z"/></svg>
                    {{ formatNumber(ep.viewCount || 0) }} views
                  </span>
                </div>
              </div>
            </div>
          </article>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- ANIMATED STATISTICS                                          -->
    <!-- ============================================================ -->
    <section ref="statsSection" class="py-16 md:py-20 bg-gray-50" aria-labelledby="stats-heading">
      <div class="container-custom">
        <div class="text-center mb-12">
          <span class="inline-block px-4 py-1.5 rounded-full bg-blue-50 text-[#1E3A8A] text-sm font-semibold mb-4">Community Impact</span>
          <h2 id="stats-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">Podcast by the Numbers</h2>
        </div>

        <div class="grid grid-cols-2 md:grid-cols-4 gap-5 max-w-4xl mx-auto">
          <div v-for="(stat, i) in podcastStats" :key="i" class="podcast-stat-card">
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
    <!-- NEWSLETTER                                                   -->
    <!-- ============================================================ -->
    <section class="py-16 md:py-20 bg-white">
      <div class="container-custom max-w-3xl">
        <div class="bg-gray-50 rounded-3xl p-8 md:p-12 border border-gray-100 text-center">
          <div class="w-16 h-16 mx-auto mb-5 rounded-2xl bg-blue-100 flex items-center justify-center">
            <svg class="w-8 h-8 text-[#1E3A8A]" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z" />
            </svg>
          </div>
          <h2 class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">Never Miss an Episode</h2>
          <p class="text-gray-500 mb-8 max-w-md mx-auto">Get notified about new episodes, live streams, and podcast highlights — straight to your inbox.</p>
          <form @submit.prevent="subscribeNewsletter" class="flex flex-col sm:flex-row gap-3 max-w-md mx-auto">
            <input v-model="newsletterEmail" type="email" required placeholder="your@email.com"
                   class="flex-1 px-5 py-3.5 rounded-xl border-2 border-gray-200 focus:border-[#1E3A8A] focus:ring-4 focus:ring-blue-50 outline-none transition-all text-gray-700 bg-white"
                   :disabled="newsletterSubscribed" />
            <button type="submit"
                    class="px-6 py-3.5 bg-gradient-to-r from-[#1E3A8A] to-[#1E40AF] text-white font-semibold rounded-xl hover:from-[#1E40AF] hover:to-[#1E3A8A] transition-all shadow-lg shadow-blue-200/50 active:scale-[0.97] disabled:opacity-60 disabled:cursor-not-allowed"
                    :disabled="newsletterSubscribed">
              {{ newsletterSubscribed ? '✓ Subscribed' : 'Subscribe' }}
            </button>
          </form>
          <p v-if="newsletterError" class="text-red-500 text-sm mt-3">{{ newsletterError }}</p>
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
          Every experience matters. Share your journey and light the path for someone walking the same road.
        </p>
        <div class="flex flex-col sm:flex-row justify-center gap-4">
          <router-link to="/share-your-story"
                       class="group inline-flex items-center justify-center gap-2.5 px-8 py-4 bg-gradient-to-r from-[#F59E0B] to-[#FBBF24] text-[#1E3A8A] font-bold text-base rounded-2xl shadow-xl shadow-amber-200/50 hover:shadow-2xl hover:shadow-amber-200/60 hover:from-[#FBBF24] hover:to-[#F59E0B] transition-all duration-300 active:scale-[0.97]">
            <svg class="w-5 h-5 transition-transform group-hover:rotate-12" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z"/></svg>
            Share Your Story
          </router-link>
          <router-link to="/contact"
                       class="inline-flex items-center justify-center gap-2 px-8 py-4 bg-white/10 backdrop-blur-sm text-white font-bold text-base rounded-2xl border border-white/20 hover:bg-white hover:text-[#1E3A8A] transition-all duration-300 active:scale-[0.97]">
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"/></svg>
            Contact Us
          </router-link>
        </div>
        <p class="text-blue-200/60 text-sm mt-8">Your privacy matters. Share only what you're comfortable with.</p>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- EPISODE DETAIL MODAL                                         -->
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
          v-if="selectedEpisode"
          class="fixed inset-0 z-[100] bg-black/80 backdrop-blur-sm flex items-start justify-center overflow-y-auto py-8 px-4"
          @click.self="closeDetail"
          @keydown.escape="closeDetail"
          role="dialog"
          aria-modal="true"
          :aria-label="`Episode: ${selectedEpisode.title}`"
        >
          <div class="bg-white rounded-3xl shadow-2xl w-full max-w-4xl overflow-hidden my-auto" @click.stop>
            <!-- Player with error handling -->
            <div class="aspect-video bg-black relative">
              <YouTubeEmbed
                :video-id="selectedEpisode.youtubeVideoId"
                :title="selectedEpisode.title"
                :embed-url="selectedEpisode.embedUrl"
                :autoplay="true"
                @error="onPlayerError"
              />
            </div>

            <!-- Detail Content -->
            <div class="p-6 md:p-8">
              <div class="flex items-start justify-between gap-4 mb-4">
                <div class="flex flex-wrap items-center gap-2">
                  <span v-if="selectedEpisode.category" class="px-3 py-1 bg-blue-50 text-[#1E3A8A] text-xs font-semibold rounded-full">{{ selectedEpisode.category }}</span>
                  <span class="text-sm text-gray-400">{{ formatDate(selectedEpisode.publishedAt) }}</span>
                  <span v-if="selectedEpisode.duration" class="text-sm text-gray-400">· {{ selectedEpisode.duration }}</span>
                  <span v-if="selectedEpisode.viewCount" class="text-sm text-gray-400 flex items-center gap-1">
                    <svg class="w-3.5 h-3.5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"/><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z"/></svg>
                    {{ formatNumber(selectedEpisode.viewCount) }} views
                  </span>
                </div>
                <button @click="closeDetail" class="w-10 h-10 rounded-xl bg-gray-100 flex items-center justify-center hover:bg-gray-200 transition-colors flex-shrink-0" aria-label="Close">
                  <svg class="w-5 h-5 text-gray-500" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"/></svg>
                </button>
              </div>

              <h3 class="text-2xl md:text-3xl font-headings font-bold text-gray-900 mb-4">{{ selectedEpisode.title }}</h3>
              <p class="text-gray-600 leading-relaxed mb-6 whitespace-pre-line">{{ selectedEpisode.description || 'No description available for this episode.' }}</p>

              <!-- Share & Actions -->
              <div class="flex flex-wrap items-center gap-3 pt-4 border-t border-gray-100">
                <span class="text-sm font-semibold text-gray-500 mr-1">Share:</span>
                <button
                  v-for="btn in shareButtons"
                  :key="btn.label"
                  :aria-label="btn.label"
                  class="share-btn"
                  :class="btn.bgClass"
                  @click="shareEpisode(btn.platform)"
                >
                  <svg class="w-4 h-4" fill="currentColor" viewBox="0 0 24 24" v-html="btn.icon" />
                  <span>{{ btn.label }}</span>
                </button>
                <a
                  :href="selectedEpisode.watchUrl || `https://www.youtube.com/watch?v=${selectedEpisode.youtubeVideoId}`"
                  target="_blank"
                  rel="noopener noreferrer"
                  class="ml-auto inline-flex items-center gap-1.5 px-4 py-2 bg-[#FF0000] text-white font-semibold text-sm rounded-xl hover:bg-red-600 transition-all"
                >
                  <svg class="w-4 h-4" fill="currentColor" viewBox="0 0 24 24"><path d="M19.615 3.184c-3.604-.246-11.631-.245-15.23 0-3.897.266-4.356 2.62-4.385 8.816.029 6.185.484 8.549 4.385 8.816 3.6.245 11.626.246 15.23 0 3.897-.266 4.356-2.62 4.385-8.816-.029-6.185-.484-8.549-4.385-8.816zm-10.615 12.816v-8l8 3.993-8 4.007z"/></svg>
                  Watch on YouTube
                </a>
              </div>
            </div>
          </div>
        </div>
      </transition>
    </Teleport>

    <PublicFooter />
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted, nextTick } from 'vue'
import axios from '@/api/axios'
import { contactApi } from '@/api/contact'
import PublicHeader from '@/components/layout/PublicHeader.vue'
import PublicFooter from '@/components/layout/PublicFooter.vue'
import LazyYouTubePlayer from '@/components/podcast/LazyYouTubePlayer.vue'
import YouTubeEmbed from '@/components/podcast/YouTubeEmbed.vue'

// ── YouTube API Helpers ────────────────────────────────────────
const ytApi = {
  getVideos:       (params) => axios.get('/public/youtube/videos', { params }),
  getFeatured:     ()       => axios.get('/public/youtube/videos/featured'),
  getLatest:       ()       => axios.get('/public/youtube/videos/latest'),
  getMostWatched:  (n = 3)  => axios.get('/public/youtube/videos/most-watched', { params: { limit: n } }),
  getVideo:        (id)     => axios.get(`/public/youtube/videos/${id}`),
  getLive:         ()       => axios.get('/public/youtube/live'),
  getStats:        ()       => axios.get('/public/youtube/stats'),
  getChannelId:    ()       => axios.get('/public/youtube/channel-id')
}

// ── State ───────────────────────────────────────────────────────
const episodes = ref([])
const featuredEpisodes = ref([])
const latestEpisode = ref(null)
const liveStream = ref(null)
const liveStreamChecked = ref(false)
const selectedEpisode = ref(null)
const channelStats = ref({})
const searchQuery = ref('')
const sortBy = ref('newest')
const displayedCount = ref(9)
const loading = ref(true)
const fetchError = ref('')
const EPISODES_PER_PAGE = 9
let searchTimer = null
let livePollTimer = null

const channelUrl = 'https://www.youtube.com/@THESTRUGGLESOFSINGLESMOTHERS'

// ── Newsletter ──────────────────────────────────────────────────
const newsletterEmail = ref('')
const newsletterSubscribed = ref(false)
const newsletterError = ref('')

// ── Animated Stats ──────────────────────────────────────────────
const podcastStats = ref([
  { label: 'Videos Published', value: 0, color: 'text-[#1E3A8A]' },
  { label: 'YouTube Subscribers', value: 0, color: 'text-red-500' },
  { label: 'Total Views', value: 0, color: 'text-[#F59E0B]' },
  { label: 'Live Streams', value: 0, color: 'text-emerald-600' }
])
const animatedCounts = ref([0, 0, 0, 0])
const countersVisible = ref(false)
let statsObserver = null

// ── Share ───────────────────────────────────────────────────────
const shareButtons = [
  { label: 'Facebook', platform: 'facebook', bgClass: 'bg-[#1877F2] hover:bg-[#166FE5]', icon: '<path d="M24 12.073c0-6.627-5.373-12-12-12s-12 5.373-12 12c0 5.99 4.388 10.954 10.125 11.854v-8.385H7.078v-3.47h3.047V9.43c0-3.007 1.792-4.669 4.533-4.669 1.312 0 2.686.235 2.686.235v2.953H15.83c-1.491 0-1.956.925-1.956 1.874v2.25h3.328l-.532 3.47h-2.796v8.385C19.612 23.027 24 18.062 24 12.073z"/>' },
  { label: 'X', platform: 'twitter', bgClass: 'bg-black hover:bg-gray-800', icon: '<path d="M18.244 2.25h3.308l-7.227 8.26 8.502 11.24H16.17l-5.214-6.817L4.99 21.75H1.68l7.73-8.835L1.254 2.25H8.08l4.713 6.231zm-1.161 17.52h1.833L7.084 4.126H5.117z"/>' },
  { label: 'WhatsApp', platform: 'whatsapp', bgClass: 'bg-[#25D366] hover:bg-[#22C35E]', icon: '<path d="M17.472 14.382c-.297-.149-1.758-.867-2.03-.967-.273-.099-.471-.148-.67.15-.197.297-.767.966-.94 1.164-.173.199-.347.223-.644.075-.297-.15-1.255-.463-2.39-1.475-.883-.788-1.48-1.761-1.653-2.059-.173-.297-.018-.458.13-.606.134-.133.298-.347.446-.52.149-.174.198-.298.298-.497.099-.198.05-.371-.025-.52-.075-.149-.669-1.612-.916-2.207-.242-.579-.487-.5-.669-.51-.173-.008-.371-.01-.57-.01-.198 0-.52.074-.792.372-.272.297-1.04 1.016-1.04 2.479 0 1.462 1.065 2.875 1.213 3.074.149.198 2.096 3.2 5.077 4.487.709.306 1.262.489 1.694.625.712.227 1.36.195 1.871.118.571-.085 1.758-.719 2.006-1.413.248-.694.248-1.289.173-1.413-.074-.124-.272-.198-.57-.347"/>' }
]

// ── Computed ────────────────────────────────────────────────────
const filteredEpisodes = computed(() => {
  let result = [...episodes.value]
  if (searchQuery.value) {
    const q = searchQuery.value.toLowerCase()
    result = result.filter(e => (e.title || '').toLowerCase().includes(q) || (e.description || '').toLowerCase().includes(q))
  }
  if (sortBy.value === 'popular') {
    result.sort((a, b) => (b.viewCount || 0) - (a.viewCount || 0))
  } else {
    result.sort((a, b) => new Date(b.publishedAt || 0) - new Date(a.publishedAt || 0))
  }
  return result
})

const displayedEpisodes = computed(() => filteredEpisodes.value.slice(0, displayedCount.value))
const mostWatched = computed(() => [...episodes.value].sort((a, b) => (b.viewCount || 0) - (a.viewCount || 0)).slice(0, 3))
const featuredVisible = computed(() => featuredEpisodes.value.length && !searchQuery.value)

const libraryTitle = computed(() => {
  if (searchQuery.value) return `Results for "${searchQuery.value}"`
  return 'Video Library'
})
const librarySubtitle = computed(() => {
  if (searchQuery.value) return `Found ${filteredEpisodes.value.length} matching videos`
  return 'All videos from our YouTube channel — updated automatically'
})

const heroViewCount = computed(() => {
  const views = channelStats.value?.viewCount || channelStats.value?.totalViewsFromVideos
  return views ? formatNumber(views) : '10K+'
})

// ── Methods ─────────────────────────────────────────────────────
function formatDate(d) {
  if (!d) return ''
  try { return new Date(d).toLocaleDateString('en-US', { year: 'numeric', month: 'short', day: 'numeric' }) }
  catch { return d }
}
function formatNumber(n) {
  if (n == null) return '0'
  if (n >= 1000000) return (n / 1000000).toFixed(1) + 'M'
  if (n >= 1000) return (n / 1000).toFixed(1) + 'K'
  return String(n)
}

function scrollToEpisodes() {
  document.querySelector('.sticky.top-\\[68px\\]')?.scrollIntoView({ behavior: 'smooth', block: 'start' })
}
function onSearchInput() {
  clearTimeout(searchTimer)
  searchTimer = setTimeout(() => { displayedCount.value = EPISODES_PER_PAGE }, 300)
}
function resetDisplay() { displayedCount.value = EPISODES_PER_PAGE }
function loadMore() { displayedCount.value += EPISODES_PER_PAGE }
function openEpisodeDetail(ep) { selectedEpisode.value = ep; document.body.style.overflow = 'hidden' }
function closeDetail() { selectedEpisode.value = null; document.body.style.overflow = '' }

function onPlayerError() {
  // Error is handled inside YouTubeEmbed component — shows fallback UI
}

function onThumbnailError(event, ep) {
  // Fallback to a gradient placeholder if thumbnail fails
  event.target.style.display = 'none'
  const parent = event.target.parentElement
  if (parent && !parent.querySelector('.thumbnail-fallback')) {
    const fallback = document.createElement('div')
    fallback.className = 'thumbnail-fallback w-full h-full flex items-center justify-center bg-gradient-to-br from-blue-900 to-purple-900 text-5xl absolute inset-0'
    fallback.innerHTML = '🎙️'
    parent.appendChild(fallback)
  }
}

function shareEpisode(platform) {
  const url = selectedEpisode.value?.watchUrl || `https://www.youtube.com/watch?v=${selectedEpisode.value?.youtubeVideoId}`
  const title = selectedEpisode.value?.title || ''
  const urls = {
    facebook: `https://www.facebook.com/sharer/sharer.php?u=${encodeURIComponent(url)}`,
    twitter: `https://twitter.com/intent/tweet?url=${encodeURIComponent(url)}&text=${encodeURIComponent(title)}`,
    whatsapp: `https://wa.me/?text=${encodeURIComponent(title + ' ' + url)}`
  }
  window.open(urls[platform], '_blank', 'noopener,noreferrer,width=600,height=400')
}

async function subscribeNewsletter() {
  newsletterError.value = ''
  try { await contactApi.subscribeNewsletter({ email: newsletterEmail.value }); newsletterSubscribed.value = true }
  catch { newsletterError.value = 'Something went wrong. Please try again.' }
}

function animateCounters() {
  countersVisible.value = true
  podcastStats.value.forEach((stat, i) => {
    const target = stat.value; const duration = 2000; const steps = 50; const increment = target / steps
    let current = 0
    const timer = setInterval(() => {
      current += increment
      if (current >= target) { animatedCounts.value[i] = target; clearInterval(timer) }
      else animatedCounts.value[i] = Math.floor(current)
    }, duration / steps)
  })
}

async function fetchData() {
  fetchError.value = ''
  loading.value = true
  try {
    const [videosRes, liveRes, statsRes] = await Promise.all([
      ytApi.getVideos({ page: 0, size: 50 }),
      ytApi.getLive().catch(() => ({ data: null })),
      ytApi.getStats().catch(() => ({ data: {} }))
    ])

    const all = videosRes.data.content || videosRes.data || []
    episodes.value = all
    latestEpisode.value = all[0] || null
    featuredEpisodes.value = all.slice(0, 3)

    if (liveRes.data) {
      liveStream.value = liveRes.data
    } else {
      liveStream.value = null
    }
    liveStreamChecked.value = true

    const s = statsRes.data || {}
    channelStats.value = s
    podcastStats.value = [
      { label: 'Videos Published', value: s.videoCount || s.totalVideosFetched || all.length, color: 'text-[#1E3A8A]' },
      { label: 'YouTube Subscribers', value: s.subscriberCount || 0, color: 'text-red-500' },
      { label: 'Total Views', value: s.viewCount || s.totalViewsFromVideos || 0, color: 'text-[#F59E0B]' },
      { label: 'Countries Reached', value: 120, color: 'text-emerald-600' }
    ]
  } catch (e) {
    console.error('YouTube API fetch failed:', e)
    fetchError.value = 'Could not connect to YouTube. Please check your internet connection and try again.'
  } finally {
    loading.value = false
  }

  // Fallback: if YouTube returned no videos, load from DB podcast episodes
  if (!episodes.value.length && !fetchError.value) {
    try {
      const dbRes = await axios.get('/public/podcasts', { params: { page: 0, size: 50 } })
      const dbEpisodes = (dbRes.data.content || dbRes.data || []).map(ep => ({
        id: ep.id,
        youtubeVideoId: ep.youtubeVideoId,
        embedUrl: `https://www.youtube.com/embed/${ep.youtubeVideoId}`,
        watchUrl: `https://www.youtube.com/watch?v=${ep.youtubeVideoId}`,
        title: ep.title,
        description: ep.description || '',
        publishedAt: ep.publishedAt,
        duration: ep.duration || '',
        viewCount: ep.viewsCount || 0,
        thumbnailUrl: ep.thumbnailUrl || `https://img.youtube.com/vi/${ep.youtubeVideoId}/hqdefault.jpg`,
        category: ep.category || '',
        channelTitle: 'The Struggles of Single Mothers'
      }))
      if (dbEpisodes.length) {
        episodes.value = dbEpisodes
        latestEpisode.value = dbEpisodes[0]
        featuredEpisodes.value = dbEpisodes.slice(0, 3)
        podcastStats.value = [
          { label: 'Videos Published', value: dbEpisodes.length, color: 'text-[#1E3A8A]' },
          { label: 'YouTube Subscribers', value: 0, color: 'text-red-500' },
          { label: 'Total Views', value: dbEpisodes.reduce((s, e) => s + (e.viewCount || 0), 0), color: 'text-[#F59E0B]' },
          { label: 'Countries Reached', value: 120, color: 'text-emerald-600' }
        ]
      }
    } catch {
      // DB fallback also failed — already handled by error state
    }
  }
}

function retryFetch() {
  fetchData()
}

function pollLiveStream() {
  // Poll for live stream every 60 seconds
  livePollTimer = setInterval(async () => {
    try {
      const res = await ytApi.getLive()
      if (res.data) {
        liveStream.value = res.data
        liveStreamChecked.value = true
      } else {
        // Only clear if we previously had a live stream
        if (liveStream.value) liveStream.value = null
      }
    } catch {
      // Silently fail — live detection is best-effort
    }
  }, 60000)
}

// ── Lifecycle ───────────────────────────────────────────────────
onMounted(async () => {
  await fetchData()
  pollLiveStream()

  await nextTick()
  const el = document.querySelector('.podcast-stat-card')
  if (el) {
    statsObserver = new IntersectionObserver((entries) => {
      if (entries[0].isIntersecting) { animateCounters(); statsObserver.disconnect() }
    }, { threshold: 0.3 })
    statsObserver.observe(el)
  }
})

onUnmounted(() => {
  if (statsObserver) statsObserver.disconnect()
  if (livePollTimer) clearInterval(livePollTimer)
  document.body.style.overflow = ''
})
</script>

<style scoped>
/* ========== FILTER SELECT ========== */
.filter-select {
  @apply px-4 py-2.5 text-sm font-medium bg-gray-50 border border-gray-200 rounded-xl;
  @apply text-gray-700 focus:border-[#1E3A8A] focus:ring-2 focus:ring-[#1E3A8A]/10 focus:bg-white;
  @apply outline-none transition-all cursor-pointer appearance-none;
  background-image: url('data:image/svg+xml,%3Csvg xmlns=%27http://www.w3.org/2000/svg%27 fill=%27none%27 stroke=%27%239CA3AF%27 viewBox=%270 0 24 24%27%3E%3Cpath stroke-linecap=%27round%27 stroke-linejoin=%27round%27 stroke-width=%272%27 d=%27M19 9l-7 7-7-7%27/%3E%3C/svg%3E');
  background-position: right 10px center; background-size: 16px; background-repeat: no-repeat;
  padding-right: 32px;
}

/* ========== SKELETON ========== */
.skeleton {
  @apply bg-gradient-to-r from-gray-100 via-gray-50 to-gray-100 animate-pulse;
  background-size: 200% 100%;
}

/* ========== VIDEO CARD ========== */
.video-card {
  @apply bg-white rounded-2xl p-4 border border-gray-100 shadow-md;
  @apply hover:shadow-xl hover:-translate-y-1 transition-all duration-500;
}

/* ========== MOST WATCHED CARD ========== */
.most-watched-card {
  @apply bg-white rounded-2xl border border-gray-100 shadow-md;
  @apply hover:shadow-lg hover:-translate-y-1 transition-all duration-300;
}

/* ========== PODCAST STAT CARD ========== */
.podcast-stat-card {
  @apply bg-white rounded-2xl p-6 text-center border border-gray-100 shadow-sm;
  @apply hover:shadow-md hover:-translate-y-1 transition-all duration-300;
}

/* ========== SHARE BUTTONS ========== */
.share-btn {
  @apply inline-flex items-center gap-1.5 px-3.5 py-2 rounded-xl text-white text-sm font-semibold;
  @apply transition-all duration-200 hover:scale-105 active:scale-[0.97];
  @apply focus:outline-none focus-visible:ring-2 focus-visible:ring-offset-2;
  font-family: inherit; border: none; cursor: pointer;
}

/* ========== ACCESSIBILITY ========== */
*:focus-visible { outline: none; }
</style>
