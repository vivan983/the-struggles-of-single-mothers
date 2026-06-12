<template>
  <header
    class="fixed top-0 left-0 right-0 z-50 transition-all duration-300"
    :class="scrolled
      ? 'bg-white/95 backdrop-blur-md shadow-[0_1px_3px_rgba(0,0,0,0.06),0_4px_12px_rgba(0,0,0,0.04)]'
      : 'bg-white'"
  >
    <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
      <div class="flex items-center justify-between h-[68px]">

        <!-- ========== LOGO ========== -->
        <router-link
          to="/"
          class="flex-shrink-0 flex items-center group"
          aria-label="SSM — Struggles of Single Mothers — Home"
        >
          <img
            src="@/assets/images/logo-horizontal.svg"
            alt="SSM — Struggles of Single Mothers"
            class="h-9 w-auto transition-transform duration-300 group-hover:scale-[1.03]"
          />
        </router-link>

        <!-- ========== DESKTOP NAVIGATION ========== -->
        <nav class="hidden lg:flex items-center gap-0.5" aria-label="Main navigation">
          <router-link to="/" class="nav-link" active-class="nav-link-active" exact>Home</router-link>

          <div class="relative"
            @mouseenter="openDropdown('journeys')"
            @mouseleave="closeDropdown"
            @focusin="openDropdown('journeys')"
            @focusout="handleDropdownFocusOut($event, 'journeys')"
          >
            <button class="nav-link inline-flex items-center gap-1" :class="{ 'nav-link-active': isJourneysActive }" aria-haspopup="true" :aria-expanded="activeDropdown === 'journeys'" @click="toggleDropdown('journeys')">
              Journeys
              <svg class="w-3.5 h-3.5 transition-transform duration-200" :class="{ 'rotate-180': activeDropdown === 'journeys' }" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M19 9l-7 7-7-7"/></svg>
            </button>
            <transition enter-active-class="transition-all duration-200 ease-out" enter-from-class="opacity-0 translate-y-2 scale-95" enter-to-class="opacity-100 translate-y-0 scale-100" leave-active-class="transition-all duration-150 ease-in" leave-from-class="opacity-100 translate-y-0 scale-100" leave-to-class="opacity-0 translate-y-2 scale-95">
              <div v-show="activeDropdown === 'journeys'" class="absolute top-full left-1/2 -translate-x-1/2 mt-2 w-56 bg-white rounded-xl shadow-[0_10px_40px_rgba(0,0,0,0.12)] border border-gray-100 py-2 overflow-hidden">
                <router-link to="/stories" class="dropdown-link" @click="closeDropdown"><span class="dropdown-icon">📖</span><div><div class="dropdown-title">All Stories</div><div class="dropdown-desc">Browse every journey</div></div></router-link>
                <router-link to="/success-stories" class="dropdown-link" @click="closeDropdown"><span class="dropdown-icon">🌟</span><div><div class="dropdown-title">Success Stories</div><div class="dropdown-desc">Triumphs &amp; breakthroughs</div></div></router-link>
                <router-link to="/challenges" class="dropdown-link" @click="closeDropdown"><span class="dropdown-icon">💪</span><div><div class="dropdown-title">Challenges</div><div class="dropdown-desc">Real struggles, real strength</div></div></router-link>
                <router-link to="/community-voices" class="dropdown-link" @click="closeDropdown"><span class="dropdown-icon">🗣️</span><div><div class="dropdown-title">Community Voices</div><div class="dropdown-desc">Stories from the community</div></div></router-link>
                <router-link to="/featured-stories" class="dropdown-link" @click="closeDropdown"><span class="dropdown-icon">⭐</span><div><div class="dropdown-title">Featured Stories</div><div class="dropdown-desc">Editor's picks</div></div></router-link>
              </div>
            </transition>
          </div>

          <router-link to="/podcast" class="nav-link" active-class="nav-link-active">Podcast</router-link>
          <router-link to="/resources" class="nav-link" active-class="nav-link-active">Resources</router-link>
          <router-link to="/about" class="nav-link" active-class="nav-link-active">About Us</router-link>
          <router-link to="/contact" class="nav-link" active-class="nav-link-active">Contact</router-link>
        </nav>

        <!-- ========== CTA BUTTON (Desktop) ========== -->
        <div class="hidden lg:flex items-center">
          <router-link to="/share-your-story" class="cta-button">
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z"/></svg>
            Share Your Story
          </router-link>
        </div>

        <!-- ========== MOBILE HAMBURGER ========== -->
        <button class="lg:hidden relative w-10 h-10 flex items-center justify-center rounded-lg text-gray-700 hover:bg-gray-100 transition-colors focus:outline-none focus-visible:ring-2 focus-visible:ring-primary focus-visible:ring-offset-2" :aria-label="mobileOpen ? 'Close navigation menu' : 'Open navigation menu'" :aria-expanded="mobileOpen" @click="mobileOpen = !mobileOpen">
          <div class="w-5 h-3.5 relative flex flex-col justify-between">
            <span class="block h-0.5 w-full bg-current rounded-full transition-all duration-300 origin-center" :class="mobileOpen ? 'rotate-45 translate-y-[6px]' : ''" />
            <span class="block h-0.5 w-full bg-current rounded-full transition-all duration-300" :class="mobileOpen ? 'opacity-0 scale-x-0' : ''" />
            <span class="block h-0.5 w-full bg-current rounded-full transition-all duration-300 origin-center" :class="mobileOpen ? '-rotate-45 -translate-y-[6px]' : ''" />
          </div>
        </button>
      </div>
    </div>

    <!-- ========== MOBILE NAVIGATION PANEL ========== -->
    <transition enter-active-class="transition-all duration-300 ease-out" enter-from-class="opacity-0 max-h-0" enter-to-class="opacity-100 max-h-[700px]" leave-active-class="transition-all duration-200 ease-in" leave-from-class="opacity-100 max-h-[700px]" leave-to-class="opacity-0 max-h-0">
      <nav v-show="mobileOpen" class="lg:hidden bg-white border-t border-gray-100 overflow-hidden" aria-label="Mobile navigation">
        <div class="px-4 py-3 space-y-1 max-h-[calc(100vh-68px)] overflow-y-auto">
          <router-link to="/" class="mobile-nav-link" :class="{ 'mobile-nav-link-active': $route.path === '/' }" @click="mobileOpen = false"><span class="mobile-nav-icon">🏠</span> Home</router-link>

          <div>
            <button class="mobile-nav-link w-full flex items-center justify-between" :class="{ 'mobile-nav-link-active': isJourneysActive }" @click="mobileDropdownOpen = !mobileDropdownOpen" :aria-expanded="mobileDropdownOpen">
              <span class="flex items-center gap-3"><span class="mobile-nav-icon">📖</span> Journeys</span>
              <svg class="w-4 h-4 transition-transform duration-200" :class="{ 'rotate-180': mobileDropdownOpen }" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2.5" d="M19 9l-7 7-7-7"/></svg>
            </button>
            <div v-show="mobileDropdownOpen" class="ml-7 mt-1 mb-2 space-y-1 border-l-2 border-gray-100 pl-4">
              <router-link to="/stories" class="mobile-sub-link" @click="closeMobile">All Stories</router-link>
              <router-link to="/success-stories" class="mobile-sub-link" @click="closeMobile">Success Stories</router-link>
              <router-link to="/challenges" class="mobile-sub-link" @click="closeMobile">Challenges</router-link>
              <router-link to="/community-voices" class="mobile-sub-link" @click="closeMobile">Community Voices</router-link>
              <router-link to="/featured-stories" class="mobile-sub-link" @click="closeMobile">Featured Stories</router-link>
            </div>
          </div>

          <router-link to="/podcast" class="mobile-nav-link" :class="{ 'mobile-nav-link-active': $route.path === '/podcast' }" @click="mobileOpen = false"><span class="mobile-nav-icon">🎙️</span> Podcast</router-link>
          <router-link to="/resources" class="mobile-nav-link" :class="{ 'mobile-nav-link-active': $route.path === '/resources' }" @click="mobileOpen = false"><span class="mobile-nav-icon">📚</span> Resources</router-link>
          <router-link to="/about" class="mobile-nav-link" :class="{ 'mobile-nav-link-active': $route.path === '/about' }" @click="mobileOpen = false"><span class="mobile-nav-icon">💜</span> About Us</router-link>
          <router-link to="/contact" class="mobile-nav-link" :class="{ 'mobile-nav-link-active': $route.path === '/contact' }" @click="mobileOpen = false"><span class="mobile-nav-icon">✉️</span> Contact</router-link>

          <div class="pt-3 pb-2">
            <router-link to="/share-your-story" class="flex items-center justify-center gap-2 w-full px-5 py-3.5 bg-gradient-to-r from-[#1E3A8A] to-[#1E40AF] text-white font-semibold rounded-xl shadow-lg shadow-blue-900/20 hover:shadow-xl hover:shadow-blue-900/30 hover:from-[#1E40AF] hover:to-[#1E3A8A] transition-all duration-300 active:scale-[0.98]" @click="mobileOpen = false">
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z"/></svg>
              Share Your Story
            </router-link>
          </div>
        </div>
      </nav>
    </transition>
  </header>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted } from 'vue'
import { useRoute } from 'vue-router'

const route = useRoute()
const scrolled = ref(false)
const mobileOpen = ref(false)
const mobileDropdownOpen = ref(false)
const activeDropdown = ref(null)
let dropdownTimer = null

function handleScroll() { scrolled.value = window.scrollY > 10 }
onMounted(() => window.addEventListener('scroll', handleScroll, { passive: true }))
onUnmounted(() => window.removeEventListener('scroll', handleScroll))

const isJourneysActive = computed(() => {
  const journeysRoutes = ['/stories', '/success-stories', '/challenges', '/community-voices', '/featured-stories']
  return journeysRoutes.includes(route.path) || route.path.startsWith('/stories/')
})

function openDropdown(name) { clearTimeout(dropdownTimer); activeDropdown.value = name }
function closeDropdown() { dropdownTimer = setTimeout(() => { activeDropdown.value = null }, 150) }
function toggleDropdown(name) { activeDropdown.value = activeDropdown.value === name ? null : name }
function handleDropdownFocusOut(event, name) { const container = event.currentTarget; if (!container.contains(event.relatedTarget)) { activeDropdown.value = null } }
function closeMobile() { mobileOpen.value = false; mobileDropdownOpen.value = false }
</script>

<style scoped>
.nav-link { @apply relative px-3.5 py-2 text-[15px] font-medium text-gray-600 rounded-lg transition-all duration-200; @apply hover:text-[#1E3A8A] hover:bg-blue-50/70; @apply focus:outline-none focus-visible:ring-2 focus-visible:ring-[#1E3A8A] focus-visible:ring-offset-2; cursor: pointer; background: none; border: none; font-family: inherit; display: inline-flex; align-items: center; text-decoration: none; }
.nav-link-active { @apply text-[#1E3A8A] bg-blue-50/80 font-semibold; }
.nav-link-active::after { content: ''; @apply absolute bottom-1 left-1/2 -translate-x-1/2 w-1 h-1 rounded-full bg-[#F59E0B]; }
.dropdown-link { @apply flex items-start gap-3 px-4 py-2.5 text-sm text-gray-700 hover:bg-blue-50/60 hover:text-[#1E3A8A] transition-colors duration-150; text-decoration: none; display: flex; }
.dropdown-icon { @apply text-base mt-0.5 flex-shrink-0; }
.dropdown-title { @apply font-medium text-[14px] leading-tight; }
.dropdown-desc { @apply text-[11px] text-gray-400 leading-tight mt-0.5; }
.cta-button { @apply inline-flex items-center gap-2 px-5 py-2.5 text-sm font-semibold rounded-xl transition-all duration-300; @apply bg-gradient-to-r from-[#F59E0B] to-[#FBBF24] text-[#1E3A8A]; @apply shadow-md shadow-amber-200/50 hover:shadow-lg hover:shadow-amber-200/70; @apply hover:from-[#FBBF24] hover:to-[#F59E0B] active:scale-[0.97]; @apply focus:outline-none focus-visible:ring-2 focus-visible:ring-[#F59E0B] focus-visible:ring-offset-2; text-decoration: none; }
.mobile-nav-link { @apply flex items-center gap-3 w-full px-4 py-3 text-[15px] font-medium text-gray-700 rounded-xl transition-all duration-200; @apply hover:bg-blue-50/70 hover:text-[#1E3A8A]; text-decoration: none; background: none; border: none; font-family: inherit; cursor: pointer; }
.mobile-nav-link-active { @apply text-[#1E3A8A] bg-blue-50/80 font-semibold; }
.mobile-nav-icon { @apply text-lg flex-shrink-0 w-6 text-center; }
.mobile-sub-link { @apply block px-4 py-2.5 text-[14px] text-gray-600 rounded-lg transition-all duration-200; @apply hover:text-[#1E3A8A] hover:bg-blue-50/50; text-decoration: none; }
</style>
