<template>
  <div>
    <PublicHeader />
    <section class="relative pt-28 pb-16 md:pt-36 md:pb-20 overflow-hidden bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF]" aria-labelledby="hero-heading">
      <div class="absolute inset-0 pointer-events-none overflow-hidden" aria-hidden="true"><div class="absolute -top-32 -right-32 w-[400px] h-[400px] rounded-full bg-amber-500/8 blur-3xl animate-float-slow" /><div class="absolute -bottom-24 -left-24 w-[350px] h-[350px] rounded-full bg-purple-500/8 blur-3xl animate-float-slower" /></div>
      <div class="container-custom relative z-10 text-center max-w-3xl">
        <div class="inline-flex items-center gap-2 px-4 py-1.5 rounded-full bg-white/10 border border-white/15 text-white/90 text-sm font-medium mb-6 animate-fade-in-up backdrop-blur-sm">🔒 Legal</div>
        <h1 id="hero-heading" class="text-4xl sm:text-5xl md:text-6xl font-headings font-bold text-white mb-4 leading-tight animate-fade-in-up animation-delay-200">Privacy <span class="text-[#F59E0B]">Policy</span></h1>
        <p class="text-blue-200 animate-fade-in-up animation-delay-300">Last updated: June 2026</p>
      </div>
      <div class="absolute bottom-0 left-0 right-0" aria-hidden="true"><svg viewBox="0 0 1440 80" fill="none" preserveAspectRatio="none" class="w-full h-10 md:h-16"><path d="M0 80L60 66.7C120 53.3 240 26.7 360 20C480 13.3 600 26.7 720 33.3C840 40 960 40 1080 33.3C1200 26.7 1320 13.3 1380 6.7L1440 0V80H1380C1320 80 1200 80 1080 80C960 80 840 80 720 80C600 80 480 80 360 80C240 80 120 80 60 80H0Z" fill="#F9FAFB"/></svg></div>
    </section>

    <!-- Breadcrumb -->
    <div class="bg-gray-50 border-b border-gray-100"><div class="container-custom py-3 text-sm text-gray-400"><router-link to="/" class="hover:text-[#1E3A8A]">Home</router-link> <span class="mx-2">/</span> <span class="text-gray-600">Privacy Policy</span></div></div>

    <section class="py-16 md:py-20 bg-gray-50">
      <div class="container-custom max-w-3xl">
        <div class="prose-content space-y-10">
          <div>
            <p class="text-gray-600 leading-relaxed">The Struggles of Single Mothers ("SSM," "we," "us," or "our") is committed to protecting your privacy. This Privacy Policy explains how we collect, use, disclose, and safeguard your information when you visit our website or use our services.</p>
          </div>

          <div v-for="section in sections" :key="section.title" class="bg-white rounded-2xl p-6 md:p-8 border border-gray-100 shadow-sm">
            <div class="flex items-center gap-3 mb-4">
              <div class="w-10 h-10 rounded-xl flex items-center justify-center text-lg" :class="section.bg">{{ section.icon }}</div>
              <h2 class="text-xl font-headings font-bold text-gray-900">{{ section.title }}</h2>
            </div>
            <div class="text-gray-600 leading-relaxed text-sm space-y-3" v-html="section.content" />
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
  { title: 'Information We Collect', icon: '📋', bg: 'bg-blue-100',
    content: '<p>When you interact with SSM, we may collect:</p><ul class="list-disc pl-5 space-y-1"><li><strong>Personal Information:</strong> Name, email address, country, and any details you voluntarily provide when submitting a story, subscribing to our newsletter, or contacting us.</li><li><strong>Story Content:</strong> The stories, experiences, and any media you submit for publication.</li><li><strong>Usage Data:</strong> Pages visited, time spent on the site, referring URLs, and general analytics data collected through cookies and similar technologies.</li><li><strong>Communication Data:</strong> Messages sent through our contact form, including your name, email, subject, and message content.</li></ul>' },
  { title: 'How We Use Your Information', icon: '🔧', bg: 'bg-green-100',
    content: '<p>We use the information we collect to:</p><ul class="list-disc pl-5 space-y-1"><li>Publish and share your story (with your consent and according to your privacy preferences)</li><li>Respond to your inquiries and support requests</li><li>Send newsletter updates (only if you subscribe)</li><li>Improve our website and user experience</li><li>Monitor and analyze usage patterns and trends</li><li>Protect the security and integrity of our platform</li></ul>' },
  { title: 'Story Privacy Options', icon: '🔒', bg: 'bg-purple-100',
    content: '<p>We respect your right to control how your story is shared. When submitting a story, you can choose:</p><ul class="list-disc pl-5 space-y-1"><li><strong>Publish with Full Name:</strong> Your real name will appear on your published story.</li><li><strong>Publish Anonymously:</strong> Your story will appear under "Anonymous" or a pseudonym. Your identity will not be publicly revealed.</li></ul><p class="mt-3">Regardless of your choice, your email address and contact details are never publicly displayed and are accessible only to authorized team members.</p>' },
  { title: 'Cookies & Tracking', icon: '🍪', bg: 'bg-amber-100',
    content: '<p>SSM uses cookies and similar technologies to enhance your browsing experience. These may include:</p><ul class="list-disc pl-5 space-y-1"><li><strong>Essential Cookies:</strong> Required for the website to function properly.</li><li><strong>Analytics Cookies:</strong> Help us understand how visitors interact with the site (e.g., page views, time spent).</li><li><strong>Preference Cookies:</strong> Remember your settings (e.g., dark mode preference).</li></ul><p class="mt-3">You can control or disable cookies through your browser settings. Note that disabling cookies may affect certain features of the website.</p>' },
  { title: 'Data Security', icon: '🛡️', bg: 'bg-rose-100',
    content: '<p>We implement appropriate technical and organizational security measures to protect your personal information against unauthorized access, alteration, disclosure, or destruction. These measures include:</p><ul class="list-disc pl-5 space-y-1"><li>Encrypted data transmission (HTTPS)</li><li>Secure password hashing (BCrypt)</li><li>JWT-based authentication with token expiration</li><li>Role-based access controls</li><li>Regular security reviews</li></ul>' },
  { title: 'Your Rights', icon: '✅', bg: 'bg-emerald-100',
    content: '<p>You have the right to:</p><ul class="list-disc pl-5 space-y-1"><li>Access the personal data we hold about you</li><li>Request correction of inaccurate information</li><li>Request deletion of your data (subject to legal obligations)</li><li>Withdraw consent for newsletter subscriptions at any time</li><li>Request that your story be removed from the platform</li><li>Opt out of analytics tracking</li></ul><p class="mt-3">To exercise any of these rights, contact us at <strong>hello@ssmstories.org</strong>.</p>' },
  { title: 'Third-Party Services', icon: '🔗', bg: 'bg-indigo-100',
    content: '<p>SSM integrates with the following third-party services:</p><ul class="list-disc pl-5 space-y-1"><li><strong>YouTube:</strong> Our podcast section embeds YouTube videos. YouTube may collect data according to its own privacy policy.</li><li><strong>Google Fonts:</strong> We use Google Fonts for typography.</li><li><strong>Analytics:</strong> We may use Google Analytics or similar services to understand website traffic.</li></ul><p class="mt-3">We do not sell, trade, or rent your personal information to third parties.</p>' },
  { title: 'Contact Us', icon: '📧', bg: 'bg-blue-100',
    content: '<p>If you have any questions about this Privacy Policy or wish to exercise your data rights, please contact us:</p><ul class="list-disc pl-5 space-y-1"><li><strong>Email:</strong> hello@ssmstories.org</li><li><strong>WhatsApp:</strong> +250 726 268 780</li><li><strong>Website:</strong> <a href="/contact" class="text-[#1E3A8A] hover:underline">Contact Page</a></li></ul>' }
]
</script>

<style scoped>
.prose-content :deep(ul) { @apply my-2; }
.prose-content :deep(a) { @apply text-[#1E3A8A] hover:underline; }
*:focus-visible { outline: none; }
</style>
