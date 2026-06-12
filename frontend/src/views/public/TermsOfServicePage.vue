<template>
  <div>
    <PublicHeader />
    <section class="relative pt-28 pb-16 md:pt-36 md:pb-20 overflow-hidden bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF]" aria-labelledby="hero-heading">
      <div class="absolute inset-0 pointer-events-none overflow-hidden" aria-hidden="true"><div class="absolute -top-32 -right-32 w-[400px] h-[400px] rounded-full bg-amber-500/8 blur-3xl animate-float-slow" /><div class="absolute -bottom-24 -left-24 w-[350px] h-[350px] rounded-full bg-purple-500/8 blur-3xl animate-float-slower" /></div>
      <div class="container-custom relative z-10 text-center max-w-3xl">
        <div class="inline-flex items-center gap-2 px-4 py-1.5 rounded-full bg-white/10 border border-white/15 text-white/90 text-sm font-medium mb-6 animate-fade-in-up backdrop-blur-sm">📄 Legal</div>
        <h1 id="hero-heading" class="text-4xl sm:text-5xl md:text-6xl font-headings font-bold text-white mb-4 leading-tight animate-fade-in-up animation-delay-200">Terms of <span class="text-[#F59E0B]">Service</span></h1>
        <p class="text-blue-200 animate-fade-in-up animation-delay-300">Last updated: June 2026</p>
      </div>
      <div class="absolute bottom-0 left-0 right-0" aria-hidden="true"><svg viewBox="0 0 1440 80" fill="none" preserveAspectRatio="none" class="w-full h-10 md:h-16"><path d="M0 80L60 66.7C120 53.3 240 26.7 360 20C480 13.3 600 26.7 720 33.3C840 40 960 40 1080 33.3C1200 26.7 1320 13.3 1380 6.7L1440 0V80H1380C1320 80 1200 80 1080 80C960 80 840 80 720 80C600 80 480 80 360 80C240 80 120 80 60 80H0Z" fill="#F9FAFB"/></svg></div>
    </section>
    <div class="bg-gray-50 border-b border-gray-100"><div class="container-custom py-3 text-sm text-gray-400"><router-link to="/" class="hover:text-[#1E3A8A]">Home</router-link> <span class="mx-2">/</span> <span class="text-gray-600">Terms of Service</span></div></div>

    <section class="py-16 md:py-20 bg-gray-50">
      <div class="container-custom max-w-3xl">
        <div class="space-y-8">
          <div v-for="s in sections" :key="s.title" class="bg-white rounded-2xl p-6 md:p-8 border border-gray-100 shadow-sm">
            <div class="flex items-center gap-3 mb-4"><div class="w-10 h-10 rounded-xl flex items-center justify-center text-lg" :class="s.bg">{{ s.icon }}</div><h2 class="text-xl font-headings font-bold text-gray-900">{{ s.title }}</h2></div>
            <div class="text-gray-600 leading-relaxed text-sm space-y-3" v-html="s.content" />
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

const sections = [
  { title: 'Acceptance of Terms', icon: '✅', bg: 'bg-blue-100',
    content: '<p>By accessing or using the SSM website and services, you agree to be bound by these Terms of Service. If you do not agree with any part of these terms, please do not use our platform.</p>' },
  { title: 'Story Ownership & Rights', icon: '📝', bg: 'bg-green-100',
    content: '<p><strong>You retain ownership</strong> of the stories and content you submit to SSM. By submitting content, you grant SSM a non-exclusive, worldwide, royalty-free license to publish, display, and distribute your story on our platform. You confirm that:</p><ul class="list-disc pl-5 space-y-1"><li>Your story is your own original work</li><li>You have the right to share it</li><li>It does not infringe on the rights of any third party</li></ul>' },
  { title: 'Publishing Rights', icon: '📰', bg: 'bg-purple-100',
    content: '<p>SSM reserves the right to:</p><ul class="list-disc pl-5 space-y-1"><li>Review all submissions before publication</li><li>Edit content for clarity, grammar, and length (with your consent)</li><li>Decline to publish content that violates our Community Guidelines</li><li>Feature your story on our website, social media, and promotional materials</li><li>Remove content at our discretion, with notice where possible</li></ul>' },
  { title: 'Prohibited Content', icon: '🚫', bg: 'bg-rose-100',
    content: '<p>The following content is strictly prohibited on SSM:</p><ul class="list-disc pl-5 space-y-1"><li>Hate speech, harassment, or content that attacks individuals or groups</li><li>Content promoting violence, self-harm, or illegal activities</li><li>False, misleading, or fraudulent information</li><li>Content that violates the privacy or rights of others</li><li>Spam, advertising, or unsolicited commercial content</li><li>Pornographic or sexually explicit material</li></ul>' },
  { title: 'Account Responsibilities', icon: '👤', bg: 'bg-amber-100',
    content: '<p>If you create an account on SSM, you are responsible for maintaining the confidentiality of your login credentials and for all activities that occur under your account. You agree to notify us immediately of any unauthorized use of your account.</p>' },
  { title: 'Content Removal', icon: '🗑️', bg: 'bg-indigo-100',
    content: '<p>SSM may remove content that violates our policies. If you wish to request removal of your own story, contact us at <strong>hello@ssmstories.org</strong>. We will process removal requests within 14 business days. Please note that content already shared or cached by third parties may not be immediately removed from all locations.</p>' },
  { title: 'Limitation of Liability', icon: '⚖️', bg: 'bg-gray-100',
    content: '<p>SSM provides a platform for storytelling and community engagement. We are not responsible for:</p><ul class="list-disc pl-5 space-y-1"><li>The accuracy or reliability of user-submitted content</li><li>Any damages resulting from the use of or inability to use our platform</li><li>Actions taken based on information found on our website</li><li>Content on third-party websites linked from our platform</li></ul><p class="mt-3">SSM is provided "as is" without warranties of any kind, either express or implied.</p>' },
  { title: 'Contact', icon: '📧', bg: 'bg-blue-100',
    content: '<p>For questions about these Terms of Service, contact us at <strong>hello@ssmstories.org</strong> or via our <a href="/contact" class="text-[#1E3A8A] hover:underline">Contact Page</a>.</p>' }
]
</script>

<style scoped>
*:focus-visible { outline: none; }
</style>
