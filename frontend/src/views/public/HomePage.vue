<template>
  <div>
    <PublicHeader />

    <!-- HERO SECTION -->
    <section class="relative min-h-[90vh] flex items-center overflow-hidden bg-gradient-to-br from-[#F8FAFC] via-white to-blue-50/40">
      <div class="absolute inset-0 pointer-events-none overflow-hidden" aria-hidden="true">
        <div class="absolute -top-32 -right-32 w-[500px] h-[500px] rounded-full bg-gradient-to-br from-amber-100/60 to-amber-50/0 blur-3xl animate-float-slow" />
        <div class="absolute -bottom-20 -left-20 w-[400px] h-[400px] rounded-full bg-gradient-to-tr from-blue-100/50 to-blue-50/0 blur-3xl animate-float-slower" />
        <div class="absolute top-1/3 left-1/2 w-[300px] h-[300px] rounded-full bg-gradient-to-br from-purple-100/40 to-purple-50/0 blur-3xl animate-float-medium" />
        <div class="absolute inset-0 opacity-[0.03]" style="background-image: radial-gradient(circle, #1E3A8A 1px, transparent 1px); background-size: 32px 32px;" />
      </div>

      <div class="container-custom relative z-10 py-16 md:py-24">
        <div class="grid grid-cols-1 lg:grid-cols-2 gap-12 lg:gap-16 items-center">
          <div class="max-w-xl">
            <div class="inline-flex items-center gap-2 px-4 py-2 bg-white/80 backdrop-blur-sm rounded-full border border-gray-100 shadow-sm mb-8 animate-fade-in">
              <div class="flex -space-x-2">
                <div v-for="(_, i) in 3" :key="i" class="w-7 h-7 rounded-full bg-gradient-to-br from-amber-400 to-amber-500 border-2 border-white flex items-center justify-center text-[10px]">
                  {{ ['👩‍👧', '👩‍👦', '👩‍👧‍👦'][i] }}
                </div>
                <div class="w-7 h-7 rounded-full bg-gradient-to-br from-emerald-400 to-emerald-500 border-2 border-white flex items-center justify-center text-[10px] font-bold text-white">+</div>
              </div>
              <span class="text-sm font-medium text-gray-600">A safe space for single mothers</span>
            </div>

            <h1 class="text-4xl sm:text-5xl lg:text-6xl xl:text-7xl font-headings font-bold leading-[1.08] tracking-tight text-gray-900 mb-6 animate-fade-in-up">
              Every Story Matters.<br/>
              <span class="relative inline-block">
                <span class="relative z-10 bg-gradient-to-r from-[#1E3A8A] to-[#1E40AF] bg-clip-text text-transparent">Every Voice Deserves to Be Heard.</span>
                <svg class="absolute -bottom-2 left-0 w-full h-3 text-[#F59E0B]/30" viewBox="0 0 200 12" fill="none" aria-hidden="true">
                  <path d="M0 6 Q50 0 100 6 Q150 12 200 6" stroke="currentColor" stroke-width="4" stroke-linecap="round" fill="none"/>
                </svg>
              </span>
            </h1>

            <p class="text-lg sm:text-xl text-gray-500 leading-relaxed mb-8 max-w-lg animate-fade-in-up animation-delay-200">
              A storytelling and podcast platform where single mothers share their journeys, challenges, and triumphs. Real stories. Real strength. Real hope.
            </p>

            <div class="flex flex-col sm:flex-row gap-4 mb-10 animate-fade-in-up animation-delay-400">
              <router-link to="/share-your-story"
                           class="group inline-flex items-center justify-center gap-2.5 px-8 py-4 bg-gradient-to-r from-[#F59E0B] to-[#FBBF24] text-[#1E3A8A] font-bold text-base rounded-2xl shadow-lg shadow-amber-200/60 hover:shadow-xl hover:shadow-amber-200/80 hover:from-[#FBBF24] hover:to-[#F59E0B] transition-all duration-300 active:scale-[0.97] focus:outline-none focus-visible:ring-2 focus-visible:ring-[#F59E0B] focus-visible:ring-offset-4">
                <svg class="w-5 h-5 transition-transform duration-300 group-hover:rotate-12" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z"/></svg>
                Share Your Story
              </router-link>
              <router-link to="/stories"
                           class="group inline-flex items-center justify-center gap-2 px-8 py-4 bg-white text-gray-700 font-bold text-base rounded-2xl border-2 border-gray-200 hover:border-[#1E3A8A] hover:text-[#1E3A8A] hover:bg-blue-50/50 transition-all duration-300 active:scale-[0.97] focus:outline-none focus-visible:ring-2 focus-visible:ring-[#1E3A8A] focus-visible:ring-offset-4">
                Explore Stories
                <svg class="w-4 h-4 transition-transform duration-300 group-hover:translate-x-1" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 8l4 4m0 0l-4 4m4-4H3"/></svg>
              </router-link>
            </div>

            <div ref="heroStatsRef" class="grid grid-cols-2 sm:grid-cols-4 gap-3 animate-fade-in-up animation-delay-600">
              <div class="glass-stat-card"><div class="text-2xl sm:text-3xl font-bold text-[#1E3A8A]">{{ heroStats.stories }}+</div><div class="text-xs text-gray-500 mt-0.5">Stories Published</div></div>
              <div class="glass-stat-card"><div class="text-2xl sm:text-3xl font-bold text-emerald-600">{{ heroStats.countries }}+</div><div class="text-xs text-gray-500 mt-0.5">Countries Reached</div></div>
              <div class="glass-stat-card"><div class="text-2xl sm:text-3xl font-bold text-[#8B5CF6]">{{ heroStats.members }}+</div><div class="text-xs text-gray-500 mt-0.5">Community Members</div></div>
              <div class="glass-stat-card"><div class="text-2xl sm:text-3xl font-bold text-[#F59E0B]">{{ heroStats.episodes }}+</div><div class="text-xs text-gray-500 mt-0.5">Podcast Episodes</div></div>
            </div>
          </div>

          <div class="relative hidden lg:flex items-center justify-center animate-fade-in-right">
            <div class="relative w-full max-w-[520px] aspect-[4/4.5]">
              <div class="absolute inset-0 flex items-center justify-center">
                <div class="w-[420px] h-[420px] rounded-full bg-gradient-to-br from-blue-50 via-white to-amber-50 border border-gray-100/50 shadow-2xl shadow-blue-100/30" />
              </div>
              <div class="absolute inset-0 flex items-center justify-center animate-spin-very-slow">
                <svg class="w-[380px] h-[380px]" viewBox="0 0 200 200" fill="none" aria-hidden="true">
                  <circle cx="100" cy="100" r="94" stroke="#F59E0B" stroke-width="0.5" stroke-dasharray="6 8" opacity="0.3"/>
                  <circle cx="100" cy="100" r="88" stroke="#1E3A8A" stroke-width="0.3" stroke-dasharray="2 6" opacity="0.15"/>
                </svg>
              </div>
              <div class="absolute inset-0 flex items-center justify-center">
                <div class="relative w-[200px] h-[200px]">
                  <div class="absolute inset-0 rounded-full bg-gradient-to-br from-amber-200/40 via-blue-200/30 to-purple-200/30 blur-2xl" />
                  <svg class="relative w-full h-full drop-shadow-lg" viewBox="0 0 160 160" fill="none" aria-hidden="true">
                    <path d="M80 30 C60 30 45 45 40 60 C36 72 36 82 42 90 C48 98 58 104 68 108 C73 110 77 112 80 114 C83 112 87 110 92 108 C102 104 112 98 118 90 C124 82 124 72 120 60 C115 45 100 30 80 30 Z" fill="url(#motherGrad)" opacity="0.15"/>
                    <circle cx="80" cy="22" r="14" fill="url(#motherGrad)" opacity="0.25"/>
                    <ellipse cx="80" cy="62" rx="18" ry="24" fill="url(#childGrad)" opacity="0.3"/>
                    <circle cx="80" cy="38" r="10" fill="url(#childGrad)" opacity="0.3"/>
                    <path d="M80 46 C76 40 70 40 70 46 C70 52 80 60 80 60 C80 60 90 52 90 46 C90 40 84 40 80 46 Z" fill="#F59E0B" opacity="0.35"/>
                    <defs>
                      <linearGradient id="motherGrad" x1="0" y1="0" x2="1" y2="1"><stop stop-color="#1E3A8A"/><stop offset="1" stop-color="#1E40AF"/></linearGradient>
                      <linearGradient id="childGrad" x1="0" y1="0" x2="1" y2="1"><stop stop-color="#F59E0B"/><stop offset="1" stop-color="#FBBF24"/></linearGradient>
                    </defs>
                  </svg>
                </div>
              </div>
              <div class="absolute top-6 -right-4 bg-white/85 backdrop-blur-md rounded-2xl px-5 py-3 shadow-xl shadow-gray-200/50 border border-white/80 flex items-center gap-3 animate-float">
                <div class="w-10 h-10 rounded-xl bg-gradient-to-br from-amber-400 to-amber-500 flex items-center justify-center text-white text-lg shadow-lg shadow-amber-200/50">✨</div>
                <div><div class="text-sm font-bold text-gray-800">Inspiration</div><div class="text-xs text-gray-400">Your story could be the light that guides another mother through her darkest moments.</div></div>
              </div>
              <div class="absolute bottom-10 -left-4 bg-white/85 backdrop-blur-md rounded-2xl px-5 py-3 shadow-xl shadow-gray-200/50 border border-white/80 flex items-center gap-3 animate-float animation-delay-300">
                <div class="w-10 h-10 rounded-xl bg-gradient-to-br from-purple-400 to-purple-600 flex items-center justify-center text-white text-lg shadow-lg shadow-purple-200/50">💜</div>
                <div><div class="text-sm font-bold text-gray-800">Community</div><div class="text-xs text-gray-400">Build meaningful relationships with mothers worldwide who share similar experiences and challenges.</div></div>
              </div>
              <div class="absolute bottom-28 -right-6 bg-white/85 backdrop-blur-md rounded-2xl px-5 py-3 shadow-xl shadow-gray-200/50 border border-white/80 flex items-center gap-3 animate-float animation-delay-600">
                <div class="w-10 h-10 rounded-xl bg-gradient-to-br from-blue-500 to-blue-700 flex items-center justify-center text-white text-lg shadow-lg shadow-blue-200/50">🎙️</div>
                <div><div class="text-sm font-bold text-gray-800">Podcast</div><div class="text-xs text-gray-400">Authentic conversations with single mothers from around the world. New episodes every week.</div></div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="absolute bottom-8 left-1/2 -translate-x-1/2 flex flex-col items-center gap-2 animate-bounce-slow opacity-50" aria-hidden="true">
        <span class="text-xs font-medium text-gray-400 tracking-widest uppercase">View All</span>
        <svg class="w-5 h-5 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 14l-7 7m0 0l-7-7m7 7V3"/></svg>
      </div>
    </section>

    <!-- WHY SSM MATTERS -->
    <section class="py-16 md:py-24 bg-white" aria-labelledby="why-heading">
      <div class="container-custom">
        <div class="text-center mb-14">
          <span class="inline-block px-4 py-1.5 rounded-full bg-blue-50 text-[#1E3A8A] text-sm font-semibold mb-4">Why SSM Matters</span>
          <h2 id="why-heading" class="text-3xl md:text-5xl font-headings font-bold text-gray-900 mb-3">Why SSM Matters</h2>
          <p class="text-gray-500 max-w-xl mx-auto">We believe every single mother's journey deserves to be documented and celebrated.</p>
        </div>
        <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-6 max-w-6xl mx-auto">
          <div class="why-card group">
            <div class="w-14 h-14 rounded-2xl bg-blue-100 flex items-center justify-center mb-5 group-hover:scale-110 group-hover:bg-[#1E3A8A] transition-all duration-300">
              <svg class="w-7 h-7 text-[#1E3A8A] group-hover:text-white transition-colors" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 11a7 7 0 01-7 7m0 0a7 7 0 01-7-7m7 7v4m0 0H8m4 0h4m-4-8a3 3 0 01-3-3V5a3 3 0 116 0v6a3 3 0 01-3 3z"/></svg>
            </div>
            <h3 class="text-lg font-headings font-bold text-gray-900 mb-2">A Place to Be Heard</h3>
            <p class="text-gray-500 text-sm leading-relaxed">Share your story without judgment and connect with a community that truly understands your journey.</p>
          </div>
          <div class="why-card group">
            <div class="w-14 h-14 rounded-2xl bg-amber-100 flex items-center justify-center mb-5 group-hover:scale-110 group-hover:bg-[#F59E0B] transition-all duration-300">
              <svg class="w-7 h-7 text-[#F59E0B] group-hover:text-white transition-colors" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.747 0 3.332.477 4.5 1.253v13C19.832 18.477 18.247 18 16.5 18c-1.746 0-3.332.477-4.5 1.253"/></svg>
            </div>
            <h3 class="text-lg font-headings font-bold text-gray-900 mb-2">A Place to Learn</h3>
            <p class="text-gray-500 text-sm leading-relaxed">Access resources, expert advice, and real experiences from mothers who have walked your path.</p>
          </div>
          <div class="why-card group">
            <div class="w-14 h-14 rounded-2xl bg-purple-100 flex items-center justify-center mb-5 group-hover:scale-110 group-hover:bg-purple-500 transition-all duration-300">
              <svg class="w-7 h-7 text-purple-600 group-hover:text-white transition-colors" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.656-.126-1.283-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.656.126-1.283.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0zm6 3a2 2 0 11-4 0 2 2 0 014 0zM7 10a2 2 0 11-4 0 2 2 0 014 0z"/></svg>
            </div>
            <h3 class="text-lg font-headings font-bold text-gray-900 mb-2">A Place to Connect</h3>
            <p class="text-gray-500 text-sm leading-relaxed">Build meaningful relationships with mothers worldwide who share similar experiences and challenges.</p>
          </div>
          <div class="why-card group">
            <div class="w-14 h-14 rounded-2xl bg-emerald-100 flex items-center justify-center mb-5 group-hover:scale-110 group-hover:bg-emerald-500 transition-all duration-300">
              <svg class="w-7 h-7 text-emerald-600 group-hover:text-white transition-colors" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z"/></svg>
            </div>
            <h3 class="text-lg font-headings font-bold text-gray-900 mb-2">A Place to Inspire</h3>
            <p class="text-gray-500 text-sm leading-relaxed">Your story could be the light that guides another mother through her darkest moments.</p>
          </div>
        </div>
      </div>
    </section>

    <!-- HOW IT WORKS -->
    <section class="py-16 md:py-24 bg-gray-50" aria-labelledby="how-heading">
      <div class="container-custom max-w-5xl">
        <div class="text-center mb-14">
          <span class="inline-block px-4 py-1.5 rounded-full bg-amber-50 text-[#F59E0B] text-sm font-semibold mb-4">Sharing your story is simple and meaningful</span>
          <h2 id="how-heading" class="text-3xl md:text-5xl font-headings font-bold text-gray-900 mb-3">How It Works</h2>
          <p class="text-gray-500 max-w-xl mx-auto">Sharing your story is simple and meaningful</p>
        </div>
        <div class="relative">
          <div class="hidden lg:block absolute top-1/2 left-8 right-8 h-0.5 bg-gradient-to-r from-[#1E3A8A]/30 via-[#F59E0B]/50 to-emerald-500/30 -translate-y-1/2" aria-hidden="true" />
          <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-5">
            <div v-for="(step, i) in howItWorks" :key="i" class="how-step group text-center">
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

    <!-- FEATURED STORIES -->
    <section class="py-16 md:py-24 bg-white" aria-labelledby="stories-heading">
      <div class="container-custom">
        <div class="flex flex-col md:flex-row md:items-end justify-between mb-12 gap-4">
          <div>
            <span class="inline-block px-4 py-1.5 rounded-full bg-blue-50 text-[#1E3A8A] text-sm font-semibold mb-4">Stories</span>
            <h2 id="stories-heading" class="text-3xl md:text-5xl font-headings font-bold text-gray-900 mb-2">Featured Stories</h2>
            <p class="text-gray-500">Discover powerful journeys from single mothers around the world</p>
          </div>
          <router-link to="/stories" class="inline-flex items-center gap-2 text-[#1E3A8A] font-semibold hover:gap-3 transition-all group text-sm">
            View All
            <svg class="w-4 h-4 transition-transform group-hover:translate-x-1" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 8l4 4m0 0l-4 4m4-4H3"/></svg>
          </router-link>
        </div>
        <div v-if="loading.stories" class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-6">
          <div v-for="n in 6" :key="n" class="bg-white rounded-2xl border border-gray-100 shadow-md overflow-hidden">
            <div class="aspect-[4/3] skeleton" />
            <div class="p-5 space-y-3"><div class="skeleton h-4 w-20 rounded-lg" /><div class="skeleton h-5 w-full rounded-lg" /><div class="skeleton h-4 w-full rounded-lg" /></div>
          </div>
        </div>
        <div v-else-if="featuredStories.length" class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-6">
          <article v-for="story in featuredStories.slice(0, 6)" :key="story.id" class="story-card group">
            <router-link :to="localePath('/stories/' + story.slug)" class="block">
              <div class="relative h-52 bg-gray-100 rounded-2xl overflow-hidden mb-4">
                <img v-if="story.featuredImage" :src="story.featuredImage" :alt="story.title" class="absolute inset-0 w-full h-full object-cover group-hover:scale-105 transition-transform duration-700" loading="lazy" />
                <div v-else class="absolute inset-0 flex items-center justify-center bg-gradient-to-br from-blue-50 to-purple-50 text-5xl">📖</div>
                <span v-if="story.category" class="absolute top-3 left-3 px-2.5 py-1 bg-white/90 backdrop-blur-sm text-xs font-semibold text-[#1E3A8A] rounded-full shadow-sm">{{ formatCat(story.category) }}</span>
                <span class="absolute bottom-3 right-3 px-2.5 py-1 bg-black/60 backdrop-blur-sm text-white text-xs rounded-lg">{{ story.readTime || 'Read Story' }}</span>
              </div>
              <h3 class="text-lg font-headings font-bold text-gray-900 mb-2 group-hover:text-[#1E3A8A] transition-colors line-clamp-2">{{ story.title }}</h3>
              <p class="text-sm text-gray-500 line-clamp-2 mb-4 leading-relaxed">{{ story.excerpt || story.content?.substring(0, 120) }}</p>
              <div class="flex items-center justify-between text-xs text-gray-400 pt-3 border-t border-gray-100">
                <span>{{ story.authorName || 'Anonymous' }} · {{ story.authorCountry || '' }}</span>
                <span>{{ formatDate(story.publishedAt) }}</span>
              </div>
            </router-link>
          </article>
        </div>
        <div v-else class="text-center py-16 text-gray-400">
          <div class="text-6xl mb-4">📝</div>
          <p class="text-lg">Try adjusting your search or filters</p>
          <router-link to="/share-your-story" class="text-[#1E3A8A] font-semibold mt-2 inline-block hover:underline">Share Your Story →</router-link>
        </div>
      </div>
    </section>

    <!-- PODCAST PREVIEW -->
    <section class="py-16 md:py-24 bg-[#1E3A8A] relative overflow-hidden" aria-labelledby="podcast-heading">
      <div class="absolute inset-0 pointer-events-none" aria-hidden="true">
        <div class="absolute top-10 right-10 w-96 h-96 bg-amber-500/10 rounded-full blur-3xl" />
        <div class="absolute bottom-10 left-10 w-96 h-96 bg-purple-500/10 rounded-full blur-3xl" />
        <div class="absolute inset-0 opacity-5" style="background-image: radial-gradient(circle, white 1px, transparent 1px); background-size: 40px 40px;" />
      </div>
      <div class="container-custom relative z-10">
        <div class="flex flex-col md:flex-row md:items-end justify-between mb-10 gap-4">
          <div>
            <span class="inline-block px-3 py-1 bg-amber-500/20 text-amber-300 text-xs font-semibold rounded-full mb-4">🎙️ The SSM Podcast</span>
            <h2 id="podcast-heading" class="text-3xl md:text-5xl font-headings font-bold text-white mb-3">Authentic conversations with single mothers from around the world. Real voices, real struggles, real triumphs.</h2>
            <p class="text-lg text-blue-200">Authentic conversations with single mothers from around the world. New episodes every week.</p>
          </div>
          <a :href="channelUrl" target="_blank" rel="noopener noreferrer" class="inline-flex items-center gap-2 px-5 py-3 bg-white/10 backdrop-blur-sm text-white font-semibold rounded-xl border border-white/20 hover:bg-white/20 transition-all group">
            <svg class="w-5 h-5 text-red-400" fill="currentColor" viewBox="0 0 24 24"><path d="M19.615 3.184c-3.604-.246-11.631-.245-15.23 0-3.897.266-4.356 2.62-4.385 8.816.029 6.185.484 8.549 4.385 8.816 3.6.245 11.626.246 15.23 0 3.897-.266 4.356-2.62 4.385-8.816-.029-6.185-.484-8.549-4.385-8.816zm-10.615 12.816v-8l8 3.993-8 4.007z"/></svg>
            Watch on YouTube
            <svg class="w-4 h-4 transition-transform group-hover:translate-x-1" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 8l4 4m0 0l-4 4m4-4H3"/></svg>
          </a>
        </div>
        <div v-if="featuredEpisode" class="glass-card-dark p-6 md:p-8 mb-8">
          <div class="grid grid-cols-1 lg:grid-cols-5 gap-6 items-center">
            <div class="lg:col-span-2 aspect-video rounded-xl overflow-hidden shadow-2xl">
              <iframe :src="'https://www.youtube.com/embed/' + featuredEpisode.youtubeVideoId" class="w-full h-full" style="border:none" allowfullscreen allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share; fullscreen" :title="featuredEpisode.title" />
            </div>
            <div class="lg:col-span-3">
              <span class="px-3 py-1 bg-amber-500/20 text-amber-300 text-xs font-semibold rounded-full mb-3 inline-block">⭐ Featured Episodes</span>
              <h3 class="text-2xl md:text-3xl font-headings font-bold text-white mb-3">{{ featuredEpisode.title }}</h3>
              <p class="text-blue-200 mb-6">{{ featuredEpisode.description || '' }}</p>
              <a :href="'https://www.youtube.com/watch?v=' + featuredEpisode.youtubeVideoId" target="_blank" rel="noopener noreferrer" class="inline-flex items-center gap-2 px-6 py-3 bg-[#F59E0B] text-[#1E3A8A] font-semibold rounded-xl hover:bg-amber-400 transition-all shadow-lg shadow-amber-500/30">Watch Now</a>
            </div>
          </div>
        </div>
        <div class="grid grid-cols-1 md:grid-cols-3 gap-4">
          <div v-for="ep in recentEpisodes" :key="ep.id" class="bg-white/5 backdrop-blur-sm border border-white/10 rounded-2xl p-5 hover:bg-white/10 transition-all group cursor-pointer" @click="openPodcastEpisode(ep)">
            <div class="flex items-start gap-4">
              <div class="w-16 h-12 rounded-lg bg-gradient-to-br from-amber-400 to-amber-600 flex items-center justify-center text-white shadow-lg flex-shrink-0 group-hover:scale-110 transition-transform">▶</div>
              <div class="min-w-0">
                <h4 class="text-white font-semibold truncate">{{ ep.title }}</h4>
                <p class="text-blue-200/70 text-xs mt-1">{{ ep.duration || '' }} · {{ formatDate(ep.publishedAt) }}</p>
                <p class="text-blue-200/50 text-xs mt-1 line-clamp-2">{{ ep.description || '' }}</p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- COMMUNITY TESTIMONIALS -->
    <section class="py-16 md:py-24 bg-gray-50" aria-labelledby="testimonials-heading">
      <div class="container-custom">
        <div class="text-center mb-14">
          <span class="inline-block px-4 py-1.5 rounded-full bg-blue-50 text-[#1E3A8A] text-sm font-semibold mb-4">Community Voices</span>
          <h2 id="testimonials-heading" class="text-3xl md:text-5xl font-headings font-bold text-gray-900 mb-3">Community Testimonials</h2>
          <p class="text-gray-500 max-w-xl mx-auto">What our community members say about SSM</p>
        </div>
        <div class="relative max-w-4xl mx-auto">
          <div class="overflow-hidden rounded-3xl">
            <div class="flex transition-transform duration-500 ease-out" :style="{ transform: 'translateX(-' + testimonialIndex * 100 + '%)' }">
              <div v-for="(t, i) in testimonials" :key="i" class="w-full flex-shrink-0 px-4">
                <div class="bg-white rounded-3xl p-8 md:p-12 shadow-xl shadow-gray-100/50 border border-gray-100 text-center">
                  <div class="text-6xl text-[#F59E0B]/20 font-serif leading-none mb-5">&ldquo;</div>
                  <p class="text-lg md:text-xl text-gray-600 leading-relaxed mb-8 italic max-w-2xl mx-auto">{{ t.text }}</p>
                  <div class="w-16 h-16 mx-auto mb-4 rounded-full bg-gradient-to-br from-blue-100 to-purple-100 flex items-center justify-center text-3xl shadow-lg">{{ t.avatar }}</div>
                  <div class="font-headings font-bold text-gray-900 text-lg">{{ t.name }}</div>
                  <div class="text-sm text-gray-400">{{ t.country }}</div>
                </div>
              </div>
            </div>
          </div>
          <button @click="prevTestimonial" class="absolute left-0 top-1/2 -translate-y-1/2 -translate-x-3 w-12 h-12 bg-white rounded-full shadow-xl border border-gray-100 flex items-center justify-center text-gray-500 hover:text-[#1E3A8A] hover:border-[#1E3A8A] transition-all z-10" :class="{ 'opacity-30 cursor-not-allowed': testimonialIndex === 0, 'hidden sm:flex': true }" :disabled="testimonialIndex === 0">←</button>
          <button @click="nextTestimonial" class="absolute right-0 top-1/2 -translate-y-1/2 translate-x-3 w-12 h-12 bg-white rounded-full shadow-xl border border-gray-100 flex items-center justify-center text-gray-500 hover:text-[#1E3A8A] hover:border-[#1E3A8A] transition-all z-10" :class="{ 'opacity-30 cursor-not-allowed': testimonialIndex >= testimonials.length - 1, 'hidden sm:flex': true }" :disabled="testimonialIndex >= testimonials.length - 1">→</button>
          <div class="flex justify-center gap-2 mt-6">
            <button v-for="(_, i) in testimonials" :key="i" @click="testimonialIndex = i" class="w-2.5 h-2.5 rounded-full transition-all duration-300" :class="i === testimonialIndex ? 'bg-[#1E3A8A] w-8' : 'bg-gray-300 hover:bg-gray-400'" :aria-label="'View All' + ' ' + (i + 1)" />
          </div>
        </div>
      </div>
    </section>

    <!-- IMPACT STATS -->
    <section ref="impactSectionEl" class="py-16 md:py-24 bg-white" aria-labelledby="impact-heading">
      <div class="container-custom">
        <div class="text-center mb-14">
          <span class="inline-block px-4 py-1.5 rounded-full bg-emerald-50 text-emerald-600 text-sm font-semibold mb-4">Our Growing Community</span>
          <h2 id="impact-heading" class="text-3xl md:text-5xl font-headings font-bold text-gray-900 mb-3">Our Growing Community</h2>
          <p class="text-gray-500 max-w-xl mx-auto">Discover powerful journeys from single mothers around the world</p>
        </div>
        <div class="grid grid-cols-2 lg:grid-cols-4 gap-6 max-w-5xl mx-auto">
          <div v-for="(s, i) in impactStats" :key="i" class="impact-card" :class="s.bg">
            <div class="w-12 h-12 rounded-xl flex items-center justify-center mx-auto mb-4 group-hover:scale-110 transition-transform duration-300" :class="s.iconBg">
              <svg class="w-6 h-6" :class="s.iconColor" fill="none" stroke="currentColor" viewBox="0 0 24 24" v-html="s.icon" />
            </div>
            <div class="text-3xl md:text-4xl font-bold font-headings mb-1" :class="s.color">
              <span v-if="countersVisible">{{ animatedCounts[i] }}+</span>
              <span v-else>0+</span>
            </div>
            <div class="text-sm text-gray-500 font-medium">{{ s.label }}</div>
          </div>
        </div>
      </div>
    </section>

    <!-- NEWSLETTER -->
    <section class="py-16 md:py-24 bg-gray-50">
      <div class="container-custom max-w-3xl">
        <div class="bg-white rounded-3xl p-8 md:p-14 shadow-xl shadow-gray-200/50 border border-gray-100 text-center">
          <div class="w-16 h-16 mx-auto mb-5 rounded-2xl bg-blue-100 flex items-center justify-center">
            <svg class="w-8 h-8 text-[#1E3A8A]" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"/></svg>
          </div>
          <h2 class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">Join Our Community</h2>
          <p class="text-gray-500 mb-8 max-w-md mx-auto">Get weekly stories, podcast updates, and resources delivered to your inbox.</p>
          <form @submit.prevent="subscribeNewsletter" class="flex flex-col sm:flex-row gap-3 max-w-md mx-auto">
            <input v-model="newsletterEmail" type="email" required :placeholder="'your@email.com'" class="flex-1 px-5 py-3.5 rounded-xl border-2 border-gray-200 focus:border-[#1E3A8A] focus:ring-4 focus:ring-blue-50 outline-none transition-all text-gray-700" :disabled="newsletterSubscribed" />
            <button type="submit" class="px-6 py-3.5 bg-gradient-to-r from-[#1E3A8A] to-[#1E40AF] text-white font-semibold rounded-xl hover:from-[#1E40AF] hover:to-[#1E3A8A] transition-all shadow-lg shadow-blue-200/50 active:scale-[0.97] disabled:opacity-60 disabled:cursor-not-allowed" :disabled="newsletterSubscribed">{{ newsletterSubscribed ? 'Welcome to the community! Check your inbox.' : 'Subscribe Now' }}</button>
          </form>
          <p v-if="newsletterError" class="text-red-500 text-sm mt-3">Something went wrong. Please try again.</p>
        </div>
      </div>
    </section>

    <!-- FINAL CTA -->
    <section class="relative py-20 md:py-28 overflow-hidden bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF]">
      <div class="absolute inset-0 pointer-events-none" aria-hidden="true">
        <div class="absolute top-10 right-10 w-80 h-80 bg-amber-500/10 rounded-full blur-3xl" />
        <div class="absolute bottom-10 left-10 w-80 h-80 bg-purple-500/10 rounded-full blur-3xl" />
      </div>
      <div class="container-custom relative z-10 text-center max-w-3xl">
        <h2 class="text-3xl md:text-5xl lg:text-6xl font-headings font-bold text-white mb-5 leading-tight">Your Story Could Inspire Someone Today</h2>
        <p class="text-lg md:text-xl text-blue-200 leading-relaxed mb-10 max-w-2xl mx-auto">Every experience matters. Share your journey and light the path for someone walking the same road.</p>
        <div class="flex flex-col sm:flex-row justify-center gap-4">
          <router-link to="/share-your-story" class="group inline-flex items-center justify-center gap-2.5 px-8 py-4 bg-gradient-to-r from-[#F59E0B] to-[#FBBF24] text-[#1E3A8A] font-bold text-base rounded-2xl shadow-xl shadow-amber-200/50 hover:shadow-2xl hover:shadow-amber-200/60 hover:from-[#FBBF24] hover:to-[#F59E0B] transition-all duration-300 active:scale-[0.97]">
            <svg class="w-5 h-5 transition-transform group-hover:rotate-12" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z"/></svg>
            Share Your Story
          </router-link>
          <router-link to="/contact" class="inline-flex items-center justify-center gap-2 px-8 py-4 bg-white/10 backdrop-blur-sm text-white font-bold text-base rounded-2xl border border-white/20 hover:bg-white hover:text-[#1E3A8A] transition-all duration-300 active:scale-[0.97]">Contact</router-link>
        </div>
        <p class="text-blue-200/60 text-sm mt-8">Your privacy matters. Share only what you're comfortable with.</p>
      </div>
    </section>

    <button v-show="showScrollTop" @click="scrollToTop" class="fixed bottom-6 right-6 z-50 w-12 h-12 bg-[#1E3A8A] text-white rounded-xl shadow-xl shadow-blue-200/50 hover:bg-[#1E40AF] hover:shadow-2xl hover:scale-105 transition-all duration-300 flex items-center justify-center focus:outline-none focus-visible:ring-2 focus-visible:ring-[#1E3A8A] focus-visible:ring-offset-2" :aria-label="'Back'">
      <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2.5" d="M5 15l7-7 7 7"/></svg>
    </button>

    <PublicFooter />
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, onUnmounted, nextTick } from 'vue'
import { useStoriesStore } from '@/stores/stories'
import axios from '@/api/axios'
import { contactApi } from '@/api/contact'
import PublicHeader from '@/components/layout/PublicHeader.vue'
import PublicFooter from '@/components/layout/PublicFooter.vue'

const storiesStore = useStoriesStore()
const featuredStories = ref([])
const featuredEpisode = ref(null)
const recentEpisodes = ref([])
const loading = reactive({ stories: true })

const ytApi = {
  getFeatured: () => axios.get('/public/youtube/videos/featured'),
  getVideos: (params) => axios.get('/public/youtube/videos', { params }),
}

const heroStats = reactive({ stories: 1200, countries: 120, members: 5000, episodes: 55 })

const howItWorks = [
  { title: 'Share Your Story', desc: 'Fill out our simple form with your experience. You control your privacy and how much you share.', bg: 'bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF]' },
  { title: 'Editorial Review', desc: 'Our caring team reviews your story for clarity and alignment with our guidelines.', bg: 'bg-gradient-to-br from-[#F59E0B] to-[#FBBF24]' },
  { title: 'Approval', desc: 'Once approved, you will be notified by email. Your story is now ready to reach hearts around the world.', bg: 'bg-gradient-to-br from-purple-500 to-purple-600' },
  { title: 'Publication', desc: 'Your story goes live and inspires thousands of mothers.', bg: 'bg-gradient-to-br from-emerald-500 to-emerald-600' }
]

const impactStats = [
  { label: 'Stories Published', value: 1200, color: 'text-[#1E3A8A]', bg: 'bg-blue-50/50', iconBg: 'bg-blue-100', iconColor: 'text-[#1E3A8A]', icon: '<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 20H5a2 2 0 01-2-2V6a2 2 0 012-2h10a2 2 0 012 2v1m2 13a2 2 0 01-2-2V7m2 13a2 2 0 002-2V9a2 2 0 00-2-2h-2m-4-3H9M7 16h6M7 8h6v4H7V8z"/>' },
  { label: 'Countries Reached', value: 120, color: 'text-emerald-600', bg: 'bg-emerald-50/50', iconBg: 'bg-emerald-100', iconColor: 'text-emerald-600', icon: '<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3.055 11H5a2 2 0 012 2v1a2 2 0 002 2 2 2 0 012 2v2.945M8 3.935V5.5A2.5 2.5 0 0010.5 8h.5a2 2 0 012 2 2 2 0 104 0 2 2 0 012-2h1.064M15 20.488V18a2 2 0 012-2h3.064M21 12a9 9 0 11-18 0 9 9 0 0118 0z"/>' },
  { label: 'Podcast Episodes', value: 55, color: 'text-[#F59E0B]', bg: 'bg-amber-50/50', iconBg: 'bg-amber-100', iconColor: 'text-[#F59E0B]', icon: '<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19.615 3.184c-3.604-.246-11.631-.245-15.23 0-3.897.266-4.356 2.62-4.385 8.816.029 6.185.484 8.549 4.385 8.816 3.6.245 11.626.246 15.23 0 3.897-.266 4.356-2.62 4.385-8.816-.029-6.185-.484-8.549-4.385-8.816zm-10.615 12.816v-8l8 3.993-8 4.007z"/>' },
  { label: 'Mothers Inspired', value: 5000, color: 'text-purple-600', bg: 'bg-purple-50/50', iconBg: 'bg-purple-100', iconColor: 'text-purple-600', icon: '<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z"/>' }
]
const animatedCounts = ref([0, 0, 0, 0])
const countersVisible = ref(false)
let impactObserver = null

const testimonials = [
  { avatar: '👩‍👧', name: 'Marie K.', country: 'Kenya', text: 'Sharing my story on SSM was the first time I felt truly heard. The community embraced me with so much love and support — I found my voice again.' },
  { avatar: '👩‍👦', name: 'Sarah M.', country: 'United States', text: 'I was at my lowest point when I found SSM. Reading other mothers\' stories gave me the courage to keep fighting for my children. I\'m not alone anymore.' },
  { avatar: '👩‍👧‍👦', name: 'Priya S.', country: 'India', text: 'Being a single mother is hard. But knowing women everywhere are rising — that gave me so much strength. Now I share my story to pay it forward.' },
  { avatar: '👩‍👧', name: 'Amara O.', country: 'Nigeria', text: 'The podcast episodes changed my life. Hearing real voices, real struggles — it reminded me that my story matters too. We are stronger together.' }
]
const testimonialIndex = ref(0)
let testimonialTimer = null

const newsletterEmail = ref('')
const newsletterSubscribed = ref(false)
const newsletterError = ref('')
const showScrollTop = ref(false)
const channelUrl = 'https://www.youtube.com/@THESTRUGGLESOFSINGLESMOTHERS'

function formatDate(d) { if (!d) return ''; try { return new Date(d).toLocaleDateString(t('common.localeCode') || 'en-US', { year: 'numeric', month: 'short', day: 'numeric' }) } catch { return d } }
function formatCat(c) { if (!c) return 'All Stories'; return c.replace(/_/g, ' ').replace(/\b\w/g, ch => ch.toUpperCase()) }

function nextTestimonial() { testimonialIndex.value = (testimonialIndex.value + 1) % testimonials.length; resetTimer() }
function prevTestimonial() { if (testimonialIndex.value > 0) testimonialIndex.value--; resetTimer() }
function resetTimer() { clearInterval(testimonialTimer); testimonialTimer = setInterval(() => { testimonialIndex.value = (testimonialIndex.value + 1) % testimonials.length }, 5000) }

function scrollToTop() { window.scrollTo({ top: 0, behavior: 'smooth' }) }
function handleScroll() { showScrollTop.value = window.scrollY > 500 }

function openPodcastEpisode(ep) { window.open('https://www.youtube.com/watch?v=' + ep.youtubeVideoId, '_blank', 'noopener,noreferrer') }

async function subscribeNewsletter() {
  newsletterError.value = ''
  try { await contactApi.subscribeNewsletter({ email: newsletterEmail.value }); newsletterSubscribed.value = true }
  catch { newsletterError.value = 'Something went wrong. Please try again.' }
}

function animateCounters() {
  countersVisible.value = true
  impactStats.forEach((s, i) => { const tg = s.value, d = 2000, st = 50, inc = tg / st; let c = 0; const tm = setInterval(() => { c += inc; if (c >= tg) { animatedCounts.value[i] = tg; clearInterval(tm) } else animatedCounts.value[i] = Math.floor(c) }, d / st) })
}

onMounted(async () => {
  try {
    await Promise.all([
      storiesStore.fetchFeaturedStories().then(() => { featuredStories.value = storiesStore.featuredStories || [] }),
      ytApi.getFeatured().then(r => { featuredEpisode.value = r.data }).catch(() => {}),
      ytApi.getVideos({ page: 0, size: 3 }).then(r => { recentEpisodes.value = (r.data.content || []).slice(0, 3) }).catch(() => {})
    ])
  } catch {} finally { loading.stories = false }

  await nextTick()
  const el = document.querySelector('.impact-card')
  if (el) { impactObserver = new IntersectionObserver((e) => { if (e[0].isIntersecting) { animateCounters(); impactObserver.disconnect() } }, { threshold: 0.3 }); impactObserver.observe(el) }

  testimonialTimer = setInterval(() => { testimonialIndex.value = (testimonialIndex.value + 1) % testimonials.length }, 5000)
  window.addEventListener('scroll', handleScroll, { passive: true })
})

onUnmounted(() => {
  if (impactObserver) impactObserver.disconnect()
  clearInterval(testimonialTimer)
  window.removeEventListener('scroll', handleScroll)
})
</script>

<style scoped>
.why-card { @apply bg-white rounded-2xl p-6 border border-gray-100 shadow-sm text-center; @apply hover:shadow-lg hover:-translate-y-1 transition-all duration-300; }
.how-step { @apply bg-white rounded-2xl p-6 border border-gray-100 shadow-sm; @apply hover:shadow-lg hover:-translate-y-1 transition-all duration-300; }
.story-card { @apply bg-white rounded-2xl p-4 border border-gray-100 shadow-md; @apply hover:shadow-xl hover:-translate-y-1 transition-all duration-500; }
.impact-card { @apply rounded-2xl p-6 md:p-8 text-center border border-gray-100; @apply hover:shadow-lg hover:-translate-y-1 transition-all duration-300; }
.glass-card-dark { @apply bg-white/5 backdrop-blur-md border border-white/10 rounded-3xl; }
.skeleton { @apply bg-gradient-to-r from-gray-100 via-gray-50 to-gray-100 animate-pulse; background-size: 200% 100%; }
*:focus-visible { outline: none; }
</style>
