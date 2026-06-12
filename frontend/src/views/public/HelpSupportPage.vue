<template>
  <div>
    <PublicHeader />
    <!-- Hero -->
    <section class="relative pt-28 pb-16 md:pt-36 md:pb-20 overflow-hidden bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF]" aria-labelledby="hero-heading">
      <div class="absolute inset-0 pointer-events-none overflow-hidden" aria-hidden="true">
        <div class="absolute -top-32 -right-32 w-[400px] h-[400px] rounded-full bg-amber-500/8 blur-3xl animate-float-slow" />
        <div class="absolute -bottom-24 -left-24 w-[350px] h-[350px] rounded-full bg-purple-500/8 blur-3xl animate-float-slower" />
      </div>
      <div class="container-custom relative z-10 text-center max-w-3xl">
        <div class="inline-flex items-center gap-2 px-4 py-1.5 rounded-full bg-white/10 border border-white/15 text-white/90 text-sm font-medium mb-6 animate-fade-in-up backdrop-blur-sm">💜 Help &amp; Support</div>
        <h1 id="hero-heading" class="text-4xl sm:text-5xl md:text-6xl font-headings font-bold text-white mb-5 leading-tight animate-fade-in-up animation-delay-200">How Can We <span class="text-[#F59E0B]">Help</span>?</h1>
        <p class="text-lg text-blue-200 max-w-2xl mx-auto leading-relaxed animate-fade-in-up animation-delay-300">Find answers, get support, and connect with our community team. We're here for you.</p>
      </div>
      <div class="absolute bottom-0 left-0 right-0" aria-hidden="true"><svg viewBox="0 0 1440 80" fill="none" preserveAspectRatio="none" class="w-full h-10 md:h-16"><path d="M0 80L60 66.7C120 53.3 240 26.7 360 20C480 13.3 600 26.7 720 33.3C840 40 960 40 1080 33.3C1200 26.7 1320 13.3 1380 6.7L1440 0V80H1380C1320 80 1200 80 1080 80C960 80 840 80 720 80C600 80 480 80 360 80C240 80 120 80 60 80H0Z" fill="#F9FAFB"/></svg></div>
    </section>

    <!-- Search + FAQ -->
    <section class="py-16 md:py-20 bg-gray-50">
      <div class="container-custom max-w-4xl">
        <!-- Search -->
        <div class="relative max-w-xl mx-auto mb-14">
          <svg class="absolute left-4 top-1/2 -translate-y-1/2 w-5 h-5 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"/></svg>
          <input v-model="search" type="text" placeholder="Search help articles..." class="w-full pl-12 pr-5 py-3.5 bg-white border border-gray-200 rounded-xl focus:border-[#1E3A8A] focus:ring-2 focus:ring-[#1E3A8A]/10 outline-none transition-all text-gray-700" />
        </div>

        <!-- FAQ Categories -->
        <div class="space-y-10">
          <div v-for="cat in filteredCategories" :key="cat.title">
            <div class="flex items-center gap-3 mb-5">
              <div class="w-10 h-10 rounded-xl flex items-center justify-center text-lg" :class="cat.bg">{{ cat.icon }}</div>
              <h2 class="text-xl font-headings font-bold text-gray-900">{{ cat.title }}</h2>
            </div>
            <div class="space-y-3">
              <div v-for="(faq, j) in cat.items" :key="j" class="bg-white rounded-xl border border-gray-200 overflow-hidden transition-all" :class="{ 'border-[#1E3A8A]/20 shadow-md': openFaq === `${cat.title}-${j}` }">
                <button class="w-full flex items-center justify-between gap-4 px-5 py-4 text-left focus:outline-none focus-visible:ring-2 focus-visible:ring-[#1E3A8A] focus-visible:ring-inset rounded-xl" @click="openFaq = openFaq === `${cat.title}-${j}` ? null : `${cat.title}-${j}`">
                  <span class="font-semibold text-gray-900 text-sm">{{ faq.q }}</span>
                  <svg class="w-5 h-5 text-gray-400 flex-shrink-0 transition-transform duration-300" :class="{ 'rotate-180 text-[#1E3A8A]': openFaq === `${cat.title}-${j}` }" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2.5" d="M19 9l-7 7-7-7"/></svg>
                </button>
                <div v-show="openFaq === `${cat.title}-${j}`" class="px-5 pb-5 text-gray-600 text-sm leading-relaxed">{{ faq.a }}</div>
              </div>
            </div>
          </div>
          <div v-if="!filteredCategories.length" class="text-center py-10 text-gray-400">No results for "{{ search }}"</div>
        </div>
      </div>
    </section>

    <!-- Contact Methods -->
    <section class="py-16 md:py-20 bg-white" aria-labelledby="contact-heading">
      <div class="container-custom max-w-4xl">
        <div class="text-center mb-10">
          <h2 id="contact-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">Still Need Help?</h2>
          <p class="text-gray-500">Reach out and we'll get back to you within 24 hours.</p>
        </div>
        <div class="grid grid-cols-1 sm:grid-cols-3 gap-5 max-w-2xl mx-auto mb-10">
          <a href="mailto:hello@ssmstories.org" class="contact-card group"><div class="w-12 h-12 rounded-xl bg-blue-100 flex items-center justify-center mb-4 mx-auto group-hover:scale-110 transition-transform"><svg class="w-6 h-6 text-[#1E3A8A]" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"/></svg></div><h3 class="font-headings font-bold text-gray-900 mb-1">Email</h3><p class="text-gray-500 text-sm break-all">hello@ssmstories.org</p></a>
          <a href="https://wa.me/250726268780" target="_blank" rel="noopener noreferrer" class="contact-card group"><div class="w-12 h-12 rounded-xl bg-green-100 flex items-center justify-center mb-4 mx-auto group-hover:scale-110 transition-transform"><svg class="w-6 h-6 text-green-600" fill="currentColor" viewBox="0 0 24 24"><path d="M17.472 14.382c-.297-.149-1.758-.867-2.03-.967-.273-.099-.471-.148-.67.15-.197.297-.767.966-.94 1.164-.173.199-.347.223-.644.075-.297-.15-1.255-.463-2.39-1.475-.883-.788-1.48-1.761-1.653-2.059-.173-.297-.018-.458.13-.606.134-.133.298-.347.446-.52.149-.174.198-.298.298-.497.099-.198.05-.371-.025-.52-.075-.149-.669-1.612-.916-2.207-.242-.579-.487-.5-.669-.51-.173-.008-.371-.01-.57-.01-.198 0-.52.074-.792.372-.272.297-1.04 1.016-1.04 2.479 0 1.462 1.065 2.875 1.213 3.074.149.198 2.096 3.2 5.077 4.487.709.306 1.262.489 1.694.625.712.227 1.36.195 1.871.118.571-.085 1.758-.719 2.006-1.413.248-.694.248-1.289.173-1.413-.074-.124-.272-.198-.57-.347"/></svg></div><h3 class="font-headings font-bold text-gray-900 mb-1">WhatsApp</h3><p class="text-gray-500 text-sm">+250 726 268 780</p></a>
          <a href="https://www.instagram.com/nolinda_belle" target="_blank" rel="noopener noreferrer" class="contact-card group"><div class="w-12 h-12 rounded-xl bg-pink-100 flex items-center justify-center mb-4 mx-auto group-hover:scale-110 transition-transform"><svg class="w-6 h-6 text-pink-600" fill="currentColor" viewBox="0 0 24 24"><path d="M12 2.163c3.204 0 3.584.012 4.85.07 3.252.148 4.771 1.691 4.919 4.919.058 1.265.069 1.645.069 4.849 0 3.205-.012 3.584-.069 4.849-.149 3.225-1.664 4.771-4.919 4.919-1.266.058-1.644.07-4.85.07-3.204 0-3.584-.012-4.849-.07-3.26-.149-4.771-1.699-4.919-4.92-.058-1.265-.07-1.644-.07-4.849 0-3.204.013-3.583.07-4.849.149-3.227 1.664-4.771 4.919-4.919 1.266-.057 1.645-.069 4.849-.069zM12 0C8.741 0 8.333.014 7.053.072 2.695.272.273 2.69.073 7.052.014 8.333 0 8.741 0 12c0 3.259.014 3.668.072 4.948.2 4.358 2.618 6.78 6.98 6.98C8.333 23.986 8.741 24 12 24c3.259 0 3.668-.014 4.948-.072 4.354-.2 6.782-2.618 6.979-6.98.059-1.28.073-1.689.073-4.948 0-3.259-.014-3.667-.072-4.947-.196-4.354-2.617-6.78-6.979-6.98C15.668.014 15.259 0 12 0zm0 5.838a6.162 6.162 0 100 12.324 6.162 6.162 0 000-12.324zM12 16a4 4 0 110-8 4 4 0 010 8zm6.406-11.845a1.44 1.44 0 100 2.881 1.44 1.44 0 000-2.881z"/></svg></div><h3 class="font-headings font-bold text-gray-900 mb-1">Instagram</h3><p class="text-gray-500 text-sm">@nolinda_belle</p></a>
        </div>
        <div class="flex items-start gap-4 p-5 rounded-2xl bg-amber-50 border border-amber-200 max-w-2xl mx-auto">
          <div class="w-9 h-9 rounded-lg bg-amber-200 flex items-center justify-center flex-shrink-0 mt-0.5"><svg class="w-5 h-5 text-amber-700" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z"/></svg></div>
          <div><h4 class="font-headings font-bold text-amber-900 text-sm mb-1">Important Notice</h4><p class="text-amber-800 text-sm leading-relaxed">SSM is a storytelling and community support platform. We are <strong>not</strong> a medical, legal, or crisis support service. If you are in immediate danger or need professional help, please contact your local emergency services or a licensed professional.</p></div>
        </div>
      </div>
    </section>
    <PublicFooter />
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import PublicHeader from '@/components/layout/PublicHeader.vue'
import PublicFooter from '@/components/layout/PublicFooter.vue'

const search = ref(''); const openFaq = ref(null)

const categories = [
  { title: 'Getting Started', icon: '🚀', bg: 'bg-blue-100', items: [
    { q: 'What is SSM?', a: 'SSM (The Struggles of Single Mothers) is a global storytelling and podcast platform dedicated to amplifying the voices, experiences, and resilience of single mothers worldwide.' },
    { q: 'Is SSM free to use?', a: 'Yes, SSM is completely free. Reading stories, listening to podcasts, and accessing community resources costs nothing. We are a community-supported platform.' },
    { q: 'How do I share my story?', a: 'Visit our Share Your Story page, fill out the form with your experience, choose your privacy preferences, and submit. Our team reviews all submissions within 3–5 business days.' }
  ]},
  { title: 'Privacy & Safety', icon: '🔒', bg: 'bg-green-100', items: [
    { q: 'Can I share my story anonymously?', a: 'Absolutely. When submitting your story, choose "Publish Anonymously" and your identity will be protected. Your story will appear under "Anonymous" or a pseudonym of your choice.' },
    { q: 'Who can see my personal information?', a: 'Your email and contact details are only visible to our core editorial team. They are never shared publicly or with third parties without your explicit consent.' },
    { q: 'How do I report inappropriate content?', a: 'Contact us via email at hello@ssmstories.org or WhatsApp with details of the content you wish to report. Our moderation team reviews all reports within 24 hours.' }
  ]},
  { title: 'Podcast & Media', icon: '🎙️', bg: 'bg-purple-100', items: [
    { q: 'How do I listen to the podcast?', a: 'You can watch all podcast episodes on our YouTube channel @THESTRUGGLESOFSINGLESMOTHERS, or browse the Podcast page on our website.' },
    { q: 'Can I be a guest on the podcast?', a: 'We would love to have you! Visit our Contact page, select "Podcast Guest" as the category, and send us a message. Our team will reach out to discuss.' }
  ]},
  { title: 'Community & Support', icon: '🤝', bg: 'bg-amber-100', items: [
    { q: 'Is SSM a crisis support service?', a: 'No. SSM is not a medical, legal, or crisis support service. We are a storytelling and community platform. If you need professional help, please contact local emergency services or a licensed professional.' },
    { q: 'How can I support SSM?', a: 'You can support us by sharing your story, subscribing to our YouTube channel and newsletter, following us on social media, volunteering, or exploring partnership opportunities through our Contact page.' }
  ]}
]

const filteredCategories = computed(() => {
  if (!search.value) return categories
  const q = search.value.toLowerCase()
  return categories.map(cat => ({
    ...cat,
    items: cat.items.filter(f => f.q.toLowerCase().includes(q) || f.a.toLowerCase().includes(q))
  })).filter(cat => cat.items.length)
})
</script>

<style scoped>
.contact-card { @apply bg-white rounded-2xl p-6 text-center border border-gray-100 shadow-sm hover:shadow-lg hover:-translate-y-1 transition-all duration-300 no-underline block; }
*:focus-visible { outline: none; }
</style>
