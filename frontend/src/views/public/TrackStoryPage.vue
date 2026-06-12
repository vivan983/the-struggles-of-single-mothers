<template>
  <div>
    <PublicHeader />

    <!-- Hero -->
    <section class="relative pt-28 pb-16 md:pt-40 md:pb-20 bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF]" aria-labelledby="track-heading">
      <div class="absolute inset-0 pointer-events-none overflow-hidden" aria-hidden="true">
        <div class="absolute -top-32 -right-32 w-[500px] h-[500px] rounded-full bg-amber-500/8 blur-3xl" />
        <div class="absolute -bottom-24 -left-24 w-[400px] h-[400px] rounded-full bg-purple-500/8 blur-3xl" />
      </div>
      <div class="container-custom relative z-10 text-center">
        <h1 id="track-heading" class="text-3xl sm:text-4xl md:text-5xl font-headings font-bold text-white mb-4">
          Track <span class="text-[#F59E0B]">Your Story</span>
        </h1>
        <p class="text-lg text-blue-200 max-w-xl mx-auto">
          Enter your Story ID and email to check the status of your submission.
        </p>
      </div>
      <div class="absolute bottom-0 left-0 right-0" aria-hidden="true">
        <svg viewBox="0 0 1440 80" fill="none" xmlns="http://www.w3.org/2000/svg" preserveAspectRatio="none" class="w-full h-12 md:h-20">
          <path d="M0 80L60 66.7C120 53.3 240 26.7 360 20C480 13.3 600 26.7 720 33.3C840 40 960 40 1080 33.3C1200 26.7 1320 13.3 1380 6.7L1440 0V80H1380C1320 80 1200 80 1080 80C960 80 840 80 720 80C600 80 480 80 360 80C240 80 120 80 60 80H0Z" fill="#F9FAFB"/>
        </svg>
      </div>
    </section>

    <!-- Search Form -->
    <section class="py-12 md:py-16 bg-gray-50">
      <div class="container-custom max-w-xl">
        <form @submit.prevent="trackStory" class="bg-white rounded-2xl shadow-lg border border-gray-200 p-6 md:p-8 space-y-5">
          <div>
            <label for="storyId" class="block text-sm font-semibold text-gray-900 mb-2">Story ID <span class="text-red-500">*</span></label>
            <input id="storyId" v-model="storyId" required type="text" class="w-full px-4 py-3 border border-gray-300 rounded-xl focus:ring-2 focus:ring-[#1E3A8A]/20 focus:border-[#1E3A8A] outline-none bg-gray-50 focus:bg-white" placeholder="e.g. SSM-2026-0001" />
            <p class="text-xs text-gray-400 mt-1">You received this ID when you submitted your story.</p>
          </div>
          <button type="submit" :disabled="loading" class="w-full inline-flex items-center justify-center gap-2 px-6 py-3.5 bg-gradient-to-r from-[#1E3A8A] to-[#1E40AF] text-white font-bold rounded-xl shadow-lg hover:shadow-xl transition-all duration-300 disabled:opacity-60">
            <svg v-if="loading" class="w-5 h-5 animate-spin" fill="none" viewBox="0 0 24 24">
              <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"/>
              <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4z"/>
            </svg>
            <svg v-else class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"/>
            </svg>
            {{ loading ? 'Searching...' : 'Track Story' }}
          </button>
        </form>
      </div>
    </section>

    <!-- Results -->
    <section v-if="result" class="py-8 pb-20 bg-gray-50">
      <div class="container-custom max-w-3xl">
        <div class="bg-white rounded-2xl shadow-lg border border-gray-200 overflow-hidden">
          <!-- Header -->
          <div class="px-6 py-5 bg-gray-50 border-b border-gray-200">
            <div class="flex items-center justify-between flex-wrap gap-3">
              <div>
                <h3 class="text-lg font-headings font-bold text-gray-900">{{ result.storyTitle }}</h3>
                <p class="text-sm text-gray-500">Story ID: <span class="font-mono font-bold text-[#1E3A8A]">{{ result.storyId }}</span></p>
              </div>
              <span class="admin-badge" :class="statusBadgeClass">{{ result.status }}</span>
            </div>
          </div>

          <!-- Timeline -->
          <div class="px-6 py-8">
            <div class="relative">
              <div class="absolute left-5 top-0 bottom-0 w-0.5 bg-gray-200" aria-hidden="true" />
              <div class="space-y-6">
                <div v-for="(step, i) in timeline" :key="i" class="relative flex items-start gap-4">
                  <div class="relative z-10 w-10 h-10 rounded-full flex items-center justify-center flex-shrink-0 border-2 transition-all" :class="stepClass(step)">
                    <svg v-if="step.completed" class="w-5 h-5 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2.5" d="M5 13l4 4L19 7"/>
                    </svg>
                    <svg v-else-if="step.active" class="w-5 h-5 animate-spin" fill="none" viewBox="0 0 24 24">
                      <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"/>
                      <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4z"/>
                    </svg>
                    <span v-else class="text-sm font-bold">{{ i + 1 }}</span>
                  </div>
                  <div class="flex-1 min-w-0 pt-1.5">
                    <h4 class="font-headings font-bold text-gray-900" :class="{ 'text-gray-400': !step.completed && !step.active }">{{ step.label }}</h4>
                    <p class="text-sm text-gray-500">{{ step.description }}</p>
                    <p v-if="step.date" class="text-xs text-gray-400 mt-0.5">{{ step.date }}</p>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- Reviewer Notes (if any) -->
          <div v-if="result.reviewerNotes" class="px-6 py-4 bg-amber-50 border-t border-amber-200">
            <h4 class="text-sm font-bold text-amber-900 mb-1">Reviewer Notes:</h4>
            <p class="text-sm text-amber-800 whitespace-pre-wrap">{{ result.reviewerNotes }}</p>
          </div>

          <!-- Author Info -->
          <div class="px-6 py-4 bg-gray-50 border-t border-gray-200 grid grid-cols-2 sm:grid-cols-4 gap-3 text-sm">
            <div><span class="text-gray-400">Author:</span> <span class="font-semibold">{{ result.fullName }}</span></div>
            <div><span class="text-gray-400">Email:</span> <span class="font-semibold">{{ result.email }}</span></div>
            <div><span class="text-gray-400">Country:</span> <span class="font-semibold">{{ result.country || '—' }}</span></div>
            <div><span class="text-gray-400">Submitted:</span> <span class="font-semibold">{{ formatDate(result.createdAt) }}</span></div>
          </div>
        </div>

        <!-- Notifications for this story -->
        <div v-if="notifications.length > 0" class="mt-6 bg-white rounded-2xl shadow-lg border border-gray-200 overflow-hidden">
          <div class="px-6 py-4 bg-gray-50 border-b border-gray-200">
            <h3 class="font-headings font-bold text-gray-900">Updates &amp; Notifications</h3>
          </div>
          <div class="divide-y divide-gray-100">
            <div v-for="n in notifications" :key="n.id" class="px-6 py-4">
              <div class="flex items-start justify-between gap-3">
                <div>
                  <h4 class="text-sm font-bold text-gray-900">{{ n.subject }}</h4>
                  <p class="text-sm text-gray-600 mt-1" v-html="n.message.substring(0, 200) + '...'"></p>
                </div>
                <span class="text-xs text-gray-400 whitespace-nowrap">{{ formatDate(n.createdAt) }}</span>
              </div>
            </div>
          </div>
        </div>

        <!-- Back to stories link -->
        <div class="mt-8 text-center">
          <router-link to="/stories" class="inline-flex items-center gap-2 text-[#1E3A8A] font-semibold hover:underline">
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 19l-7-7 7-7"/>
            </svg>
            Browse All Stories
          </router-link>
        </div>
      </div>
    </section>

    <!-- Error State -->
    <section v-if="error" class="py-8 bg-gray-50">
      <div class="container-custom max-w-xl">
        <div class="bg-red-50 border border-red-200 rounded-2xl p-6 text-center">
          <svg class="w-12 h-12 text-red-400 mx-auto mb-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4m0 4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z"/>
          </svg>
          <h3 class="text-lg font-bold text-red-900 mb-1">Story Not Found</h3>
          <p class="text-red-700 text-sm">{{ error }}</p>
          <p class="text-red-600 text-xs mt-2">Please check your Story ID and try again. If the problem persists, contact us at hello@ssmstories.org.</p>
        </div>
      </div>
    </section>

    <PublicFooter />
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { submissionsApi } from '@/api/submissions'
import PublicHeader from '@/components/layout/PublicHeader.vue'
import PublicFooter from '@/components/layout/PublicFooter.vue'

const route = useRoute()
const storyId = ref(route.params.storyId || '')
const loading = ref(false)
const result = ref(null)
const error = ref(null)
const notifications = ref([])

const statusBadgeClass = computed(() => {
  const m = {
    PENDING_REVIEW: 'badge-pending',
    NEEDS_REVISION: 'badge-pending',
    APPROVED: 'badge-approved',
    PUBLISHED: 'badge-published',
    REJECTED: 'badge-rejected',
    ARCHIVED: 'badge-draft'
  }
  return m[result.value?.status] || 'badge-draft'
})

const timeline = computed(() => {
  if (!result.value) return []
  const status = result.value.status

  const steps = [
    { key: 'PENDING_REVIEW', label: 'Submitted', description: 'Your story has been received and is awaiting review.', completed: false, active: false, date: null },
    { key: 'NEEDS_REVISION', label: 'Under Review', description: 'Our editorial team is reviewing your story.', completed: false, active: false, date: null },
    { key: 'APPROVED', label: 'Approved', description: 'Your story has been approved and is in the publishing queue.', completed: false, active: false, date: null },
    { key: 'PUBLISHED', label: 'Published', description: 'Your story is live on the SSM platform!', completed: false, active: false, date: null }
  ]

  const statusOrder = ['PENDING_REVIEW', 'NEEDS_REVISION', 'APPROVED', 'PUBLISHED']
  const currentIdx = statusOrder.indexOf(status)

  // Handle REJECTED separately
  if (status === 'REJECTED') {
    steps[0].completed = true
    steps[0].date = formatDate(result.value.createdAt)
    steps[1].label = 'Not Accepted'
    steps[1].description = 'Your story was not accepted for publication.'
    steps[1].completed = true
    steps[2].label = '—'
    steps[3].label = '—'
    return steps
  }

  // Handle NEEDS_REVISION
  if (status === 'NEEDS_REVISION') {
    steps[0].completed = true
    steps[0].date = formatDate(result.value.createdAt)
    steps[1].active = true
    steps[1].description = 'Changes have been requested. Please revise and resubmit.'
    return steps
  }

  for (let i = 0; i < steps.length; i++) {
    if (i < currentIdx) {
      steps[i].completed = true
    } else if (i === currentIdx) {
      steps[i].active = true
      steps[i].completed = status === 'PUBLISHED'
    }
  }

  // Set dates
  if (result.value.createdAt) steps[0].date = formatDate(result.value.createdAt)
  if (result.value.reviewedAt) steps[1].date = formatDate(result.value.reviewedAt)
  if (result.value.reviewedAt && (status === 'APPROVED' || status === 'PUBLISHED')) {
    steps[2].date = formatDate(result.value.reviewedAt)
  }

  return steps
})

function stepClass(step) {
  if (step.completed) return 'bg-green-500 border-green-500 text-white'
  if (step.active) return 'bg-[#1E3A8A] border-[#1E3A8A] text-white'
  return 'bg-white border-gray-300 text-gray-400'
}

function formatDate(d) {
  if (!d) return ''
  try {
    return new Date(d).toLocaleDateString('en-US', { year: 'numeric', month: 'long', day: 'numeric' })
  } catch { return d }
}

async function trackStory() {
  if (!storyId.value.trim()) return
  loading.value = true
  error.value = null
  result.value = null
  notifications.value = []

  try {
    const r = await submissionsApi.trackStory(storyId.value.trim())
    result.value = r.data?.data || r.data

    // Fetch notifications for this author
    if (result.value?.email) {
      try {
        const nRes = await submissionsApi.getAuthorNotifications(result.value.email, { page: 0, size: 10 })
        const allNotifs = nRes.data?.content || nRes.data || []
        notifications.value = allNotifs.filter(n => n.storyId === storyId.value.trim())
      } catch {}
    }
  } catch (e) {
    error.value = e.response?.data?.message || 'We could not find a story with that ID. Please double-check and try again.'
  } finally {
    loading.value = false
  }
}

// Auto-track if Story ID in URL
onMounted(() => {
  if (storyId.value) trackStory()
})
</script>

<style scoped>
.badge-pending { background: #FEF3C7; color: #92400E; padding: 4px 12px; border-radius: 9999px; font-size: 12px; font-weight: 600; }
.badge-approved { background: #DBEAFE; color: #1E40AF; padding: 4px 12px; border-radius: 9999px; font-size: 12px; font-weight: 600; }
.badge-published { background: #D1FAE5; color: #065F46; padding: 4px 12px; border-radius: 9999px; font-size: 12px; font-weight: 600; }
.badge-rejected { background: #FEE2E2; color: #991B1B; padding: 4px 12px; border-radius: 9999px; font-size: 12px; font-weight: 600; }
.badge-draft { background: #F3F4F6; color: #6B7280; padding: 4px 12px; border-radius: 9999px; font-size: 12px; font-weight: 600; }
</style>