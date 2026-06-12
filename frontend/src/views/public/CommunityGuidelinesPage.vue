<template>
  <div>
    <PublicHeader />
    <section class="relative pt-28 pb-16 md:pt-36 md:pb-20 overflow-hidden bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF]" aria-labelledby="hero-heading">
      <div class="absolute inset-0 pointer-events-none overflow-hidden" aria-hidden="true"><div class="absolute -top-32 -right-32 w-[400px] h-[400px] rounded-full bg-amber-500/8 blur-3xl animate-float-slow" /><div class="absolute -bottom-24 -left-24 w-[350px] h-[350px] rounded-full bg-purple-500/8 blur-3xl animate-float-slower" /></div>
      <div class="container-custom relative z-10 text-center max-w-3xl">
        <div class="inline-flex items-center gap-2 px-4 py-1.5 rounded-full bg-white/10 border border-white/15 text-white/90 text-sm font-medium mb-6 animate-fade-in-up backdrop-blur-sm">💜 Community</div>
        <h1 id="hero-heading" class="text-4xl sm:text-5xl md:text-6xl font-headings font-bold text-white mb-4 leading-tight animate-fade-in-up animation-delay-200">Community <span class="text-[#F59E0B]">Guidelines</span></h1>
        <p class="text-lg text-blue-200 max-w-2xl mx-auto leading-relaxed animate-fade-in-up animation-delay-300">Our community is built on respect, support, and the shared belief that every mother's story deserves to be heard.</p>
      </div>
      <div class="absolute bottom-0 left-0 right-0" aria-hidden="true"><svg viewBox="0 0 1440 80" fill="none" preserveAspectRatio="none" class="w-full h-10 md:h-16"><path d="M0 80L60 66.7C120 53.3 240 26.7 360 20C480 13.3 600 26.7 720 33.3C840 40 960 40 1080 33.3C1200 26.7 1320 13.3 1380 6.7L1440 0V80H1380C1320 80 1200 80 1080 80C960 80 840 80 720 80C600 80 480 80 360 80C240 80 120 80 60 80H0Z" fill="#F9FAFB"/></svg></div>
    </section>
    <div class="bg-gray-50 border-b border-gray-100"><div class="container-custom py-3 text-sm text-gray-400"><router-link to="/" class="hover:text-[#1E3A8A]">Home</router-link> <span class="mx-2">/</span> <span class="text-gray-600">Community Guidelines</span></div></div>

    <!-- Our Principles -->
    <section class="py-16 md:py-20 bg-gray-50">
      <div class="container-custom max-w-5xl">
        <div class="text-center mb-12">
          <h2 class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">Our Principles</h2>
          <p class="text-gray-500 max-w-xl mx-auto">These values guide how we treat each other and the stories we share.</p>
        </div>
        <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-5">
          <div v-for="p in principles" :key="p.title" class="principle-card group">
            <div class="w-12 h-12 rounded-xl flex items-center justify-center mb-4 group-hover:scale-110 transition-transform duration-300" :class="p.bg"><span class="text-2xl">{{ p.icon }}</span></div>
            <h3 class="font-headings font-bold text-gray-900 text-lg mb-2">{{ p.title }}</h3>
            <p class="text-gray-500 text-sm leading-relaxed">{{ p.desc }}</p>
          </div>
        </div>
      </div>
    </section>

    <!-- Encouraged vs Prohibited -->
    <section class="py-16 md:py-20 bg-white">
      <div class="container-custom max-w-5xl">
        <div class="grid grid-cols-1 lg:grid-cols-2 gap-8">
          <!-- Encouraged -->
          <div class="bg-white rounded-3xl border border-gray-100 shadow-lg p-8">
            <div class="flex items-center gap-3 mb-6"><div class="w-10 h-10 rounded-xl bg-green-100 flex items-center justify-center"><svg class="w-5 h-5 text-green-600" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z"/></svg></div><h3 class="text-xl font-headings font-bold text-gray-900">Encouraged</h3></div>
            <ul class="space-y-3">
              <li v-for="(item, i) in encouraged" :key="i" class="flex items-start gap-3 text-sm text-gray-600"><svg class="w-5 h-5 text-green-500 mt-0.5 flex-shrink-0" fill="currentColor" viewBox="0 0 24 24"><path d="M9 16.17L4.83 12l-1.42 1.41L9 19 21 7l-1.41-1.41z"/></svg><span>{{ item }}</span></li>
            </ul>
          </div>
          <!-- Prohibited -->
          <div class="bg-white rounded-3xl border border-gray-100 shadow-lg p-8">
            <div class="flex items-center gap-3 mb-6"><div class="w-10 h-10 rounded-xl bg-red-100 flex items-center justify-center"><svg class="w-5 h-5 text-red-600" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M18.364 18.364A9 9 0 005.636 5.636m12.728 12.728A9 9 0 015.636 5.636m12.728 12.728L5.636 5.636"/></svg></div><h3 class="text-xl font-headings font-bold text-gray-900">Prohibited</h3></div>
            <ul class="space-y-3">
              <li v-for="(item, i) in prohibited" :key="i" class="flex items-start gap-3 text-sm text-gray-600"><svg class="w-5 h-5 text-red-400 mt-0.5 flex-shrink-0" fill="currentColor" viewBox="0 0 24 24"><path d="M19 6.41L17.59 5 12 10.59 6.41 5 5 6.41 10.59 12 5 17.59 6.41 19 12 13.41 17.59 19 19 17.59 13.41 12 19 6.41z"/></svg><span>{{ item }}</span></li>
            </ul>
          </div>
        </div>
      </div>
    </section>

    <!-- Reporting -->
    <section class="py-16 md:py-20 bg-gray-50">
      <div class="container-custom max-w-3xl">
        <div class="bg-white rounded-3xl p-8 md:p-10 border border-gray-100 shadow-lg">
          <div class="flex items-center gap-3 mb-5"><div class="w-10 h-10 rounded-xl bg-amber-100 flex items-center justify-center"><svg class="w-5 h-5 text-amber-600" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 21v-4m0 0V5a2 2 0 012-2h6.5l1 1H21l-3 6 3 6h-8.5l-1-1H5a2 2 0 00-2 2zm9-13.5V9"/></svg></div><h2 class="text-2xl font-headings font-bold text-gray-900">Reporting &amp; Moderation</h2></div>
          <div class="text-gray-600 leading-relaxed text-sm space-y-3">
            <p>We are committed to maintaining a safe and supportive community. If you encounter content that violates our guidelines:</p>
            <ol class="list-decimal pl-5 space-y-2">
              <li><strong>Report it:</strong> Contact us at <strong>hello@ssmstories.org</strong> or via WhatsApp at <strong>+250 726 268 780</strong> with details of the content and why you believe it violates our guidelines.</li>
              <li><strong>Review:</strong> Our moderation team reviews all reports within 24 hours.</li>
              <li><strong>Action:</strong> Content found to violate our guidelines will be removed. Repeat offenders may have their accounts suspended or permanently banned.</li>
              <li><strong>Appeal:</strong> If you believe your content was removed in error, you may appeal by contacting us with an explanation.</li>
            </ol>
          </div>
        </div>
      </div>
    </section>
    <PublicFooter />
  </div>
</template>

<script setup>
import PublicHeader from '@/components/layout/PublicHeader.vue'
import PublicFooter from '@/components/layout/PublicFooter.vue'

const principles = [
  { icon: '💜', title: 'Respect', desc: 'Treat every community member and their story with dignity. We have zero tolerance for hate speech, harassment, or personal attacks.', bg: 'bg-rose-100' },
  { icon: '🤝', title: 'Support', desc: 'Lift each other up. Offer encouragement, empathy, and kindness. A supportive word can change someone\'s entire day.', bg: 'bg-blue-100' },
  { icon: '🔒', title: 'Privacy', desc: 'Protect your own privacy and respect the privacy of others. Never share personal details without consent.', bg: 'bg-purple-100' },
  { icon: '🌍', title: 'Inclusion', desc: 'Every voice matters — regardless of race, religion, nationality, orientation, or circumstance. Our strength is in our diversity.', bg: 'bg-green-100' },
  { icon: '✨', title: 'Authenticity', desc: 'Share your real experiences. Authentic stories create the deepest connections and inspire the most genuine hope.', bg: 'bg-amber-100' },
  { icon: '🌟', title: 'Empowerment', desc: 'Share with the intention of lifting others. Every story should offer hope, insight, or solidarity to fellow mothers.', bg: 'bg-indigo-100' }
]

const encouraged = [
  'Share authentic personal experiences and journeys',
  'Offer encouragement, empathy, and supportive words',
  'Celebrate the achievements of fellow community members',
  'Respect differing opinions, cultures, and life circumstances',
  'Protect your privacy and only share what you\'re comfortable with',
  'Report content that violates these guidelines',
  'Engage with kindness and an open heart'
]

const prohibited = [
  'Hate speech, harassment, bullying, or personal attacks',
  'Content promoting violence, self-harm, or illegal activities',
  'Sharing others\' personal information without consent (doxxing)',
  'False, misleading, or deceptive information',
  'Spam, advertising, or unsolicited commercial content',
  'Sexually explicit, pornographic, or obscene material',
  'Content that exploits or endangers children',
  'Impersonating another person or organization'
]
</script>

<style scoped>
.principle-card { @apply bg-white rounded-2xl p-6 border border-gray-100 shadow-sm hover:shadow-lg hover:-translate-y-1 transition-all duration-300; }
*:focus-visible { outline: none; }
</style>
