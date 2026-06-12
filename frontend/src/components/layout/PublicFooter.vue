<template>
  <footer class="bg-gray-900 text-white">
    <div class="container-custom py-16 md:py-20">
      <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-5 gap-10 lg:gap-8">
        <div class="lg:col-span-2">
          <router-link to="/" class="inline-block mb-5">
            <img src="@/assets/images/logo-white.svg" alt="SSM - Struggles of Single Mothers" class="h-9 w-auto" />
          </router-link>
          <p class="text-gray-400 mb-5 leading-relaxed max-w-sm">
            A global storytelling and podcast platform dedicated to amplifying the voices, experiences, and resilience of single mothers worldwide.
          </p>
          <div class="flex flex-wrap items-center gap-3">
            <a href="https://www.instagram.com/nolinda_belle" target="_blank" rel="noopener noreferrer" class="social-link group" aria-label="Instagram">
              <svg class="w-5 h-5 transition-transform group-hover:scale-110" fill="currentColor" viewBox="0 0 24 24"><path d="M12 2.163c3.204 0 3.584.012 4.85.07 3.252.148 4.771 1.691 4.919 4.919.058 1.265.069 1.645.069 4.849 0 3.205-.012 3.584-.069 4.849-.149 3.225-1.664 4.771-4.919 4.919-1.266.058-1.644.07-4.85.07-3.204 0-3.584-.012-4.849-.07-3.26-.149-4.771-1.699-4.919-4.92-.058-1.265-.07-1.644-.07-4.849 0-3.204.013-3.583.07-4.849.149-3.227 1.664-4.771 4.919-4.919 1.266-.057 1.645-.069 4.849-.069zM12 0C8.741 0 8.333.014 7.053.072 2.695.272.273 2.69.073 7.052.014 8.333 0 8.741 0 12c0 3.259.014 3.668.072 4.948.2 4.358 2.618 6.78 6.98 6.98C8.333 23.986 8.741 24 12 24c3.259 0 3.668-.014 4.948-.072 4.354-.2 6.782-2.618 6.979-6.98.059-1.28.073-1.689.073-4.948 0-3.259-.014-3.667-.072-4.947-.196-4.354-2.617-6.78-6.979-6.98C15.668.014 15.259 0 12 0zm0 5.838a6.162 6.162 0 100 12.324 6.162 6.162 0 000-12.324zM12 16a4 4 0 110-8 4 4 0 010 8zm6.406-11.845a1.44 1.44 0 100 2.881 1.44 1.44 0 000-2.881z"/></svg>
            </a>
            <a href="https://wa.me/250726268780" target="_blank" rel="noopener noreferrer" class="social-link group" aria-label="WhatsApp">
              <svg class="w-5 h-5 transition-transform group-hover:scale-110" fill="currentColor" viewBox="0 0 24 24"><path d="M17.472 14.382c-.297-.149-1.758-.867-2.03-.967-.273-.099-.471-.148-.67.15-.197.297-.767.966-.94 1.164-.173.199-.347.223-.644.075-.297-.15-1.255-.463-2.39-1.475-.883-.788-1.48-1.761-1.653-2.059-.173-.297-.018-.458.13-.606.134-.133.298-.347.446-.52.149-.174.198-.298.298-.497.099-.198.05-.371-.025-.52-.075-.149-.669-1.612-.916-2.207-.242-.579-.487-.5-.669-.51-.173-.008-.371-.01-.57-.01-.198 0-.52.074-.792.372-.272.297-1.04 1.016-1.04 2.479 0 1.462 1.065 2.875 1.213 3.074.149.198 2.096 3.2 5.077 4.487.709.306 1.262.489 1.694.625.712.227 1.36.195 1.871.118.571-.085 1.758-.719 2.006-1.413.248-.694.248-1.289.173-1.413-.074-.124-.272-.198-.57-.347"/></svg>
            </a>
            <a href="#" class="social-link group opacity-60 hover:opacity-100" aria-label="X (Twitter) — coming soon" @click.prevent>
              <svg class="w-5 h-5 transition-transform group-hover:scale-110" fill="currentColor" viewBox="0 0 24 24"><path d="M18.244 2.25h3.308l-7.227 8.26 8.502 11.24H16.17l-5.214-6.817L4.99 21.75H1.68l7.73-8.835L1.254 2.25H8.08l4.713 6.231zm-1.161 17.52h1.833L7.084 4.126H5.117z"/></svg>
            </a>
            <a href="https://www.youtube.com/@THESTRUGGLESOFSINGLESMOTHERS" target="_blank" rel="noopener noreferrer" class="social-link group" aria-label="YouTube">
              <svg class="w-5 h-5 transition-transform group-hover:scale-110" fill="currentColor" viewBox="0 0 24 24"><path d="M23.498 6.186a3.016 3.016 0 00-2.122-2.136C19.505 3.545 12 3.545 12 3.545s-7.505 0-9.377.505A3.017 3.017 0 00.502 6.186C0 8.07 0 12 0 12s0 3.93.502 5.814a3.016 3.016 0 002.122 2.136c1.871.505 9.376.505 9.376.505s7.505 0 9.377-.505a3.015 3.015 0 002.122-2.136C24 15.93 24 12 24 12s0-3.93-.502-5.814zM9.545 15.568V8.432L15.818 12l-6.273 3.568z"/></svg>
            </a>
          </div>
        </div>

        <div>
          <h4 class="text-sm font-headings font-bold text-white uppercase tracking-wider mb-5">Quick Links</h4>
          <ul class="space-y-3">
            <li><router-link to="/" class="footer-link">Home</router-link></li>
            <li><router-link to="/stories" class="footer-link">All Stories</router-link></li>
            <li><router-link to="/success-stories" class="footer-link">Success Stories</router-link></li>
            <li><router-link to="/podcast" class="footer-link">Podcast</router-link></li>
            <li><router-link to="/about" class="footer-link">About Us</router-link></li>
            <li><router-link to="/contact" class="footer-link">Contact</router-link></li>
          </ul>
        </div>

        <div>
          <h4 class="text-sm font-headings font-bold text-white uppercase tracking-wider mb-5">Resources</h4>
          <ul class="space-y-3">
            <li><router-link to="/share-your-story" class="footer-link">Share Your Story</router-link></li>
            <li><router-link to="/help" class="footer-link">Help &amp; Support</router-link></li>
            <li><router-link to="/privacy" class="footer-link">Privacy Policy</router-link></li>
            <li><router-link to="/terms" class="footer-link">Terms of Service</router-link></li>
            <li><router-link to="/guidelines" class="footer-link">Community Guidelines</router-link></li>
          </ul>
        </div>

        <div class="sm:col-span-2 lg:col-span-1">
          <h4 class="text-sm font-headings font-bold text-white uppercase tracking-wider mb-5">Contact</h4>
          <ul class="space-y-3 mb-8">
            <li><a href="mailto:hello@ssmstories.org" class="footer-link flex items-center gap-2"><svg class="w-4 h-4 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"/></svg>hello@ssmstories.org</a></li>
            <li><a href="https://wa.me/250726268780" target="_blank" rel="noopener noreferrer" class="footer-link flex items-center gap-2"><svg class="w-4 h-4 flex-shrink-0" fill="currentColor" viewBox="0 0 24 24"><path d="M17.472 14.382c-.297-.149-1.758-.867-2.03-.967-.273-.099-.471-.148-.67.15-.197.297-.767.966-.94 1.164-.173.199-.347.223-.644.075-.297-.15-1.255-.463-2.39-1.475-.883-.788-1.48-1.761-1.653-2.059-.173-.297-.018-.458.13-.606.134-.133.298-.347.446-.52.149-.174.198-.298.298-.497.099-.198.05-.371-.025-.52-.075-.149-.669-1.612-.916-2.207-.242-.579-.487-.5-.669-.51-.173-.008-.371-.01-.57-.01-.198 0-.52.074-.792.372-.272.297-1.04 1.016-1.04 2.479 0 1.462 1.065 2.875 1.213 3.074.149.198 2.096 3.2 5.077 4.487.709.306 1.262.489 1.694.625.712.227 1.36.195 1.871.118.571-.085 1.758-.719 2.006-1.413.248-.694.248-1.289.173-1.413-.074-.124-.272-.198-.57-.347"/></svg>+250 726 268 780</a></li>
            <li><a href="https://www.youtube.com/@THESTRUGGLESOFSINGLESMOTHERS" target="_blank" rel="noopener noreferrer" class="footer-link flex items-center gap-2"><svg class="w-4 h-4 flex-shrink-0 text-red-400" fill="currentColor" viewBox="0 0 24 24"><path d="M19.615 3.184c-3.604-.246-11.631-.245-15.23 0-3.897.266-4.356 2.62-4.385 8.816.029 6.185.484 8.549 4.385 8.816 3.6.245 11.626.246 15.23 0 3.897-.266 4.356-2.62 4.385-8.816-.029-6.185-.484-8.549-4.385-8.816zm-10.615 12.816v-8l8 3.993-8 4.007z"/></svg>YouTube Channel</a></li>
          </ul>

          <h4 class="text-sm font-headings font-bold text-white uppercase tracking-wider mb-4">Stay Connected</h4>
          <form @submit.prevent="subscribe" class="flex">
            <input v-model="email" type="email" required placeholder="Your email" class="flex-1 px-4 py-2.5 rounded-l-xl text-gray-900 text-sm bg-white border-0 focus:ring-2 focus:ring-[#F59E0B] outline-none placeholder:text-gray-400" />
            <button type="submit" class="px-4 py-2.5 bg-gradient-to-r from-[#F59E0B] to-[#FBBF24] text-[#1E3A8A] font-bold text-sm rounded-r-xl hover:from-[#FBBF24] hover:to-[#F59E0B] transition-all active:scale-[0.97]">Join</button>
          </form>
          <p v-if="subscribed" class="text-emerald-400 text-xs mt-2">✓ Thank you for subscribing!</p>
        </div>
      </div>
    </div>

    <div class="border-t border-gray-800">
      <div class="container-custom py-6 flex flex-col md:flex-row items-center justify-between gap-4">
        <p class="text-gray-500 text-sm text-center md:text-left">&copy; {{ new Date().getFullYear() }} The Struggles of Single Mothers. All rights reserved.</p>
        <div class="flex items-center gap-6 text-xs text-gray-500">
          <router-link to="/privacy" class="hover:text-gray-300 transition-colors">Privacy Policy</router-link>
          <router-link to="/terms" class="hover:text-gray-300 transition-colors">Terms of Service</router-link>
          <router-link to="/guidelines" class="hover:text-gray-300 transition-colors">Community Guidelines</router-link>
          <router-link to="/help" class="hover:text-gray-300 transition-colors">Help &amp; Support</router-link>
        </div>
      </div>
    </div>
  </footer>
</template>

<script setup>
import { ref } from 'vue'
import { contactApi } from '@/api/contact'

const email = ref('')
const subscribed = ref(false)

async function subscribe() {
  try {
    await contactApi.subscribeNewsletter({ email: email.value })
    subscribed.value = true
    email.value = ''
    setTimeout(() => { subscribed.value = false }, 5000)
  } catch { /* silent */ }
}
</script>

<style scoped>
.footer-link { @apply text-gray-400 text-sm hover:text-white transition-colors duration-200; text-decoration: none; }
.social-link { @apply w-10 h-10 bg-gray-800 rounded-xl flex items-center justify-center text-gray-400; @apply hover:bg-[#1E3A8A] hover:text-white transition-all duration-200; text-decoration: none; }
</style>
