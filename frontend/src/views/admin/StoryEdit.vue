<template>
  <AdminLayout>
    <!-- ═══════════════════════════════════════════════════════════════ -->
    <!-- PAGE HEADER                                                      -->
    <!-- ═══════════════════════════════════════════════════════════════ -->
    <div class="flex items-center justify-between mb-6">
      <div>
        <div class="flex items-center gap-3 mb-1">
          <router-link to="/admin/stories" class="text-sm font-medium hover:underline flex items-center gap-1" style="color:var(--text-secondary)">
            ← Stories
          </router-link>
          <span class="text-gray-300">/</span>
          <h1 class="text-2xl font-headings font-bold">
            {{ isEdit ? 'Edit Story' : 'Create New Story' }}
          </h1>
          <span v-if="isEdit" class="admin-badge text-xs" :class="statusBadge(form.status)">{{ formatStatus(form.status) }}</span>
        </div>
        <p class="text-sm" style="color:var(--text-secondary)">
          {{ isEdit ? 'Edit and manage this story' : 'Write, format, and publish a new story' }}
        </p>
      </div>
      <div class="flex gap-2" v-if="isEdit">
        <button @click="showVersions = !showVersions" class="admin-btn admin-btn-outline admin-btn-sm">📋 Versions</button>
        <button @click="showCommunications = !showCommunications" class="admin-btn admin-btn-outline admin-btn-sm">💬 History</button>
      </div>
    </div>

    <div class="flex gap-6">
      <!-- ═══════════════════════════════════════════════════════════ -->
      <!-- MAIN FORM                                                     -->
      <!-- ═══════════════════════════════════════════════════════════ -->
      <div class="flex-1 min-w-0">
        <form @submit.prevent="handleSave" class="space-y-6">

          <!-- ── SECTION: Basic Information ──────────────────────── -->
          <div class="bg-white rounded-2xl shadow-sm border border-gray-100 p-6 md:p-8">
            <div class="flex items-center gap-2 mb-5">
              <span class="w-8 h-8 rounded-lg flex items-center justify-center text-sm" style="background:#EEF2FF;color:#1E3A8A">📝</span>
              <h2 class="text-lg font-headings font-bold text-gray-900">Basic Information</h2>
            </div>

            <div class="grid grid-cols-1 md:grid-cols-2 gap-5">
              <!-- Story Title -->
              <div class="md:col-span-2">
                <label class="block text-sm font-semibold text-gray-700 mb-1.5">
                  Story Title <span class="text-red-500">*</span>
                </label>
                <input
                  v-model="form.title"
                  required
                  class="w-full px-4 py-3 text-lg font-semibold border border-gray-200 rounded-xl focus:ring-2 focus:ring-[#1E3A8A]/20 focus:border-[#1E3A8A] outline-none bg-gray-50 focus:bg-white transition-all placeholder:text-gray-400"
                  placeholder="Enter a compelling title for your story..."
                  maxlength="500" />
                <p class="text-xs text-gray-400 mt-1">{{ form.title.length }}/500 characters</p>
              </div>

              <!-- Author Name -->
              <div>
                <label class="block text-sm font-semibold text-gray-700 mb-1.5">
                  Author Name <span class="text-red-500">*</span>
                </label>
                <input
                  v-model="form.authorName"
                  required
                  class="w-full px-4 py-3 border border-gray-200 rounded-xl focus:ring-2 focus:ring-[#1E3A8A]/20 focus:border-[#1E3A8A] outline-none bg-gray-50 focus:bg-white transition-all"
                  placeholder="Full name of the author" />
              </div>

              <!-- Author Email -->
              <div>
                <label class="block text-sm font-semibold text-gray-700 mb-1.5">Author Email</label>
                <input
                  v-model="form.authorEmail"
                  type="email"
                  class="w-full px-4 py-3 border border-gray-200 rounded-xl focus:ring-2 focus:ring-[#1E3A8A]/20 focus:border-[#1E3A8A] outline-none bg-gray-50 focus:bg-white transition-all"
                  placeholder="author@email.com" />
              </div>

              <!-- Country -->
              <div>
                <label class="block text-sm font-semibold text-gray-700 mb-1.5">Country</label>
                <select
                  v-model="form.authorCountry"
                  class="w-full px-4 py-3 border border-gray-200 rounded-xl focus:ring-2 focus:ring-[#1E3A8A]/20 focus:border-[#1E3A8A] outline-none bg-gray-50 focus:bg-white transition-all text-gray-700">
                  <option value="">Select a country...</option>
                  <option v-for="c in countries" :key="c.code" :value="c.name">{{ c.flag }} {{ c.name }}</option>
                </select>
              </div>

              <!-- Category -->
              <div>
                <label class="block text-sm font-semibold text-gray-700 mb-1.5">Category</label>
                <select
                  v-model="form.category"
                  class="w-full px-4 py-3 border border-gray-200 rounded-xl focus:ring-2 focus:ring-[#1E3A8A]/20 focus:border-[#1E3A8A] outline-none bg-gray-50 focus:bg-white transition-all text-gray-700">
                  <option value="PERSONAL_STORY">👤 Personal Story</option>
                  <option value="SUCCESS_STORY">🌟 Success Story</option>
                  <option value="STRUGGLE">💪 Struggle & Overcoming</option>
                  <option value="INSPIRATION">✨ Inspiration</option>
                  <option value="PARENTING">👶 Parenting Journey</option>
                  <option value="CAREER">💼 Career & Independence</option>
                  <option value="EDUCATION">📚 Education & Growth</option>
                  <option value="FINANCE">💰 Financial Journey</option>
                  <option value="HEALTH">🏥 Health & Wellness</option>
                  <option value="OTHER">📌 Other</option>
                </select>
              </div>

              <!-- City -->
              <div>
                <label class="block text-sm font-semibold text-gray-700 mb-1.5">City</label>
                <input
                  v-model="form.authorCity"
                  class="w-full px-4 py-3 border border-gray-200 rounded-xl focus:ring-2 focus:ring-[#1E3A8A]/20 focus:border-[#1E3A8A] outline-none bg-gray-50 focus:bg-white transition-all"
                  placeholder="City or region" />
              </div>

              <!-- Age Range -->
              <div>
                <label class="block text-sm font-semibold text-gray-700 mb-1.5">Age Range</label>
                <select
                  v-model="form.authorAgeRange"
                  class="w-full px-4 py-3 border border-gray-200 rounded-xl focus:ring-2 focus:ring-[#1E3A8A]/20 focus:border-[#1E3A8A] outline-none bg-gray-50 focus:bg-white transition-all text-gray-700">
                  <option value="">Not specified</option>
                  <option value="18-24">18–24</option>
                  <option value="25-34">25–34</option>
                  <option value="35-44">35–44</option>
                  <option value="45-54">45–54</option>
                  <option value="55+">55+</option>
                </select>
              </div>
            </div>
          </div>

          <!-- ── SECTION: Story Media ────────────────────────────── -->
          <div class="bg-white rounded-2xl shadow-sm border border-gray-100 p-6 md:p-8">
            <div class="flex items-center gap-2 mb-5">
              <span class="w-8 h-8 rounded-lg flex items-center justify-center text-sm" style="background:#FEF3C7;color:#D97706">🖼️</span>
              <h2 class="text-lg font-headings font-bold text-gray-900">Story Media</h2>
            </div>

            <!-- Cover Image Upload -->
            <div>
              <label class="block text-sm font-semibold text-gray-700 mb-3">HD Cover Image</label>

              <!-- With image -->
              <div v-if="coverPreview" class="space-y-3">
                <div class="relative rounded-xl overflow-hidden border border-gray-200 bg-gray-100 group">
                  <img :src="coverPreview" alt="Cover preview" class="w-full h-48 md:h-64 object-cover" />
                  <div class="absolute bottom-4 right-4 flex gap-2 opacity-0 group-hover:opacity-100 transition-opacity">
                    <button type="button" @click="triggerCoverInput" class="px-4 py-2 bg-white/90 backdrop-blur-sm rounded-lg text-sm font-semibold text-gray-700 shadow-lg hover:bg-white transition-all">
                      🔄 Replace
                    </button>
                    <button type="button" @click="removeCover" class="px-4 py-2 bg-red-500/90 backdrop-blur-sm rounded-lg text-sm font-semibold text-white shadow-lg hover:bg-red-600 transition-all">
                      🗑 Remove
                    </button>
                  </div>
                  <div class="absolute top-3 left-3 px-2 py-1 bg-black/60 text-white text-xs rounded-lg backdrop-blur-sm">
                    HD Cover · 16:9
                  </div>
                </div>
                <p class="text-xs text-gray-400">Click "Replace" to upload a different image, or "Remove" to delete.</p>
              </div>

              <!-- Drop zone -->
              <div v-else
                class="border-2 border-dashed border-gray-200 rounded-2xl p-10 text-center cursor-pointer transition-all hover:border-[#1E3A8A]/40 hover:bg-blue-50/10"
                @click="$refs.coverInput.click()"
                @dragover.prevent="$event.currentTarget.classList.add('border-[#1E3A8A]','bg-blue-50/20')"
                @dragleave.prevent="$event.currentTarget.classList.remove('border-[#1E3A8A]','bg-blue-50/20')"
                @drop.prevent="handleCoverDrop($event); $event.currentTarget.classList.remove('border-[#1E3A8A]','bg-blue-50/20')">
                <input ref="coverInput" type="file" accept="image/jpeg,image/png,image/webp" class="hidden" @change="handleCoverSelect" />
                <div class="w-14 h-14 mx-auto mb-4 rounded-2xl flex items-center justify-center" style="background:#EEF2FF">
                  <svg class="w-7 h-7" style="color:#1E3A8A" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="1.5" d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z"/>
                  </svg>
                </div>
                <p class="text-base font-semibold text-gray-700 mb-1">Drag &amp; drop a cover image here</p>
                <p class="text-sm text-gray-400 mb-3">or click to browse files</p>
                <div class="inline-flex items-center gap-2 px-3 py-1.5 rounded-full text-xs font-medium" style="background:#F3F4F6;color:#6B7280">
                  JPG · PNG · WEBP · Max 10 MB · 16:9 recommended
                </div>
              </div>
            </div>
          </div>

          <!-- ── SECTION: Story Content ──────────────────────────── -->
          <div class="bg-white rounded-2xl shadow-sm border border-gray-100 p-6 md:p-8">
            <div class="flex items-center gap-2 mb-5">
              <span class="w-8 h-8 rounded-lg flex items-center justify-center text-sm" style="background:#E0E7FF;color:#4338CA">✍️</span>
              <h2 class="text-lg font-headings font-bold text-gray-900">Story Content</h2>
              <span class="text-red-500 text-sm">*</span>
            </div>

            <div class="border border-gray-200 rounded-xl overflow-hidden focus-within:ring-2 focus-within:ring-[#1E3A8A]/20 focus-within:border-[#1E3A8A] transition-all bg-white">
              <QuillEditor
                v-model:content="storyContent"
                contentType="html"
                theme="snow"
                toolbar="full"
                :key="editorKey"
                class="min-h-[400px]"
                placeholder="Begin writing your story here... Use the toolbar above to format text, add headings, lists, quotes, links, and images."
                @update:content="triggerAutoSave" />
            </div>
          </div>

          <!-- ── SECTION: Excerpt ────────────────────────────────── -->
          <div class="bg-white rounded-2xl shadow-sm border border-gray-100 p-6 md:p-8">
            <div class="flex items-center gap-2 mb-2">
              <span class="w-8 h-8 rounded-lg flex items-center justify-center text-sm" style="background:#F0FDF4;color:#16A34A">📄</span>
              <h2 class="text-lg font-headings font-bold text-gray-900">Excerpt</h2>
              <span class="text-xs text-gray-400 font-normal">(optional — auto-generated if left empty)</span>
            </div>
            <p class="text-sm text-gray-500 mb-4 ml-10">
              Write a short summary used for previews and story listings. If left empty, it will be auto-generated from the first paragraph.
            </p>

            <div class="ml-10">
              <textarea
                v-model="form.excerpt"
                rows="3"
                class="w-full px-4 py-3 border border-gray-200 rounded-xl focus:ring-2 focus:ring-[#1E3A8A]/20 focus:border-[#1E3A8A] outline-none bg-gray-50 focus:bg-white transition-all resize-none text-sm leading-relaxed"
                :placeholder="excerptPlaceholder"
                maxlength="250"
                @input="excerptCharCount = form.excerpt.length"></textarea>
              <div class="flex items-center justify-between mt-1">
                <p class="text-xs text-gray-400">
                  <span v-if="!form.excerpt.trim()">💡 An excerpt will be auto-generated from your story content</span>
                  <span v-else-if="excerptCharCount < 120" class="text-amber-600">⚠️ Too short — aim for 120–200 characters</span>
                  <span v-else-if="excerptCharCount <= 200" class="text-green-600">✓ Good length for previews</span>
                  <span v-else class="text-blue-600">Acceptable — may be truncated in listings</span>
                </p>
                <span class="text-xs font-mono font-semibold" :class="excerptCharCount > 200 ? 'text-amber-600' : excerptCharCount >= 120 ? 'text-green-600' : 'text-gray-400'">
                  {{ excerptCharCount }}/200
                </span>
              </div>
            </div>
          </div>

          <!-- ── SECTION: Publishing Options ─────────────────────── -->
          <div class="bg-white rounded-2xl shadow-sm border border-gray-100 p-6 md:p-8">
            <div class="flex items-center gap-2 mb-5">
              <span class="w-8 h-8 rounded-lg flex items-center justify-center text-sm" style="background:#F3E8FF;color:#7C3AED">📋</span>
              <h2 class="text-lg font-headings font-bold text-gray-900">Publishing Options</h2>
            </div>

            <div class="space-y-4">
              <!-- Publish mode radio group -->
              <div class="grid grid-cols-1 sm:grid-cols-3 gap-3">
                <label
                  v-for="mode in publishModes" :key="mode.value"
                  class="relative flex items-start gap-3 p-4 rounded-xl border-2 cursor-pointer transition-all"
                  :class="publishMode === mode.value
                    ? 'border-[#1E3A8A] bg-blue-50/30'
                    : 'border-gray-200 hover:border-gray-300 bg-white'">
                  <input
                    type="radio"
                    :value="mode.value"
                    v-model="publishMode"
                    class="mt-0.5 w-4 h-4 accent-[#1E3A8A]" />
                  <div>
                    <div class="font-semibold text-sm text-gray-900">{{ mode.icon }} {{ mode.label }}</div>
                    <p class="text-xs text-gray-500 mt-0.5">{{ mode.description }}</p>
                  </div>
                </label>
              </div>

              <!-- Flags row -->
              <div class="flex flex-wrap items-center gap-4 pt-2 border-t border-gray-100">
                <label class="flex items-center gap-2 cursor-pointer select-none">
                  <input v-model="form.isFeatured" type="checkbox" class="w-4 h-4 rounded accent-[#1E3A8A]" />
                  <span class="text-sm font-medium text-gray-700">⭐ Mark as Featured Story</span>
                </label>
                <label class="flex items-center gap-2 cursor-pointer select-none">
                  <input v-model="form.isSuccessStory" type="checkbox" class="w-4 h-4 rounded accent-[#1E3A8A]" />
                  <span class="text-sm font-medium text-gray-700">🌟 Mark as Success Story</span>
                </label>
                <label class="flex items-center gap-2 cursor-pointer select-none">
                  <input v-model="form.pinnedToHomepage" type="checkbox" class="w-4 h-4 rounded accent-[#1E3A8A]" />
                  <span class="text-sm font-medium text-gray-700">📌 Pin to Homepage</span>
                </label>
                <label class="flex items-center gap-2 cursor-pointer select-none">
                  <input v-model="form.publishAnonymously" type="checkbox" class="w-4 h-4 rounded accent-[#1E3A8A]" />
                  <span class="text-sm font-medium text-gray-700">🕶️ Publish Anonymously</span>
                </label>
              </div>
            </div>
          </div>

          <!-- ── Action Buttons ──────────────────────────────────── -->
          <div class="flex items-center gap-4 pt-2 pb-8">
            <button
              type="submit"
              :disabled="saving"
              class="inline-flex items-center gap-2 px-8 py-3.5 text-white font-bold rounded-xl disabled:opacity-50 transition-all shadow-lg active:scale-[0.98]"
              style="background:linear-gradient(135deg,#1E3A8A,#1E40AF);box-shadow:0 4px 14px rgba(30,58,138,0.3)">
              <svg v-if="saving" class="w-5 h-5 animate-spin" fill="none" viewBox="0 0 24 24">
                <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"/>
                <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4z"/>
              </svg>
              <span v-if="!saving">{{ submitButtonLabel }}</span>
              <span v-else>Saving...</span>
            </button>

            <router-link to="/admin/stories" class="inline-flex items-center px-6 py-3.5 border-2 border-gray-200 text-gray-600 font-semibold rounded-xl hover:border-gray-300 hover:bg-gray-50 transition-colors">
              Cancel
            </router-link>

            <!-- Success feedback -->
            <span v-if="saved" class="flex items-center gap-1.5 text-green-600 font-semibold text-sm animate-pulse">
              <span class="text-lg">✓</span> Story saved successfully!
            </span>

            <!-- Draft indicator -->
            <span v-if="draftAutoSaved" class="flex items-center gap-1.5 text-blue-600 text-xs font-medium">
              📝 Draft auto-saved
            </span>
          </div>

        </form>
      </div>

      <!-- ══════════════════════════════════════════════════════════ -->
      <!-- SIDE PANELS (Edit mode only)                                -->
      <!-- ══════════════════════════════════════════════════════════ -->
      <div v-if="isEdit && (showVersions || showCommunications)" class="w-80 flex-shrink-0 space-y-4">
        <StoryVersionPanel v-if="showVersions" :story-id="route.params.id" />
        <StoryCommunicationPanel v-if="showCommunications" :story-id="route.params.id" />
      </div>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, reactive, computed, onMounted, onBeforeUnmount } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { QuillEditor } from '@vueup/vue-quill'
import '@vueup/vue-quill/dist/vue-quill.snow.css'
import { adminApi } from '@/api/admin'
import { useAuthStore } from '@/stores/auth'
import AdminLayout from '@/components/layout/AdminLayout.vue'
import StoryVersionPanel from '@/components/admin/StoryVersionPanel.vue'
import StoryCommunicationPanel from '@/components/admin/StoryCommunicationPanel.vue'

const route = useRoute()
const router = useRouter()
const auth = useAuthStore()

const isEdit = computed(() => route.params.id != null)
const saving = ref(false)
const saved = ref(false)
const draftAutoSaved = ref(false)
const showVersions = ref(false)
const showCommunications = ref(false)

// Story content — standalone ref (QuillEditor needs a plain ref, not nested in reactive)
const storyContent = ref('')
const editorKey = ref(0) // force re-render if needed

// Cover image state
const coverPreview = ref(null)
const coverFile = ref(null)

// Excerpt
const excerptCharCount = ref(0)

// Publishing
const publishMode = ref('SUBMIT_FOR_REVIEW')
const publishModes = computed(() => {
  const modes = [
    {
      value: 'DRAFT',
      label: 'Save as Draft',
      icon: '📝',
      description: 'Save privately. Only visible in the dashboard. Edit and publish later.'
    },
    {
      value: 'SUBMIT_FOR_REVIEW',
      label: 'Submit for Review',
      icon: '📋',
      description: 'Submit for moderator review. Published after approval.'
    }
  ]
  // Only admins can publish immediately
  if (auth.isAdmin) {
    modes.push({
      value: 'PUBLISH_NOW',
      label: 'Publish Now',
      icon: '🚀',
      description: 'Publish immediately. Story will be visible on all public pages.'
    })
  }
  return modes
})

const form = reactive({
  title: '',
  excerpt: '',
  featuredImage: '',
  authorName: '',
  authorCountry: '',
  authorCity: '',
  authorEmail: '',
  authorAgeRange: '',
  category: 'PERSONAL_STORY',
  isFeatured: false,
  isSuccessStory: false,
  pinnedToHomepage: false,
  publishAnonymously: false,
  reviewerNotes: '',
  status: ''
})

// Auto-generated excerpt placeholder
const excerptPlaceholder = computed(() => {
  const raw = storyContent.value
  if (!raw || raw === '<p><br></p>' || raw === '<p></p>') return 'Your excerpt will appear here automatically once you write content...'
  const plain = raw.replace(/<[^>]+>/g, ' ').replace(/\s+/g, ' ').trim()
  if (!plain) return 'Excerpt will be generated from your content...'
  if (plain.length <= 200) return plain
  const truncated = plain.substring(0, 200)
  const lastSpace = truncated.lastIndexOf(' ')
  return (lastSpace > 120 ? truncated.substring(0, lastSpace) : truncated) + '...'
})

const submitButtonLabel = computed(() => {
  if (isEdit.value) return '💾 Update Story'
  switch (publishMode.value) {
    case 'DRAFT': return '📝 Save as Draft'
    case 'PUBLISH_NOW': return '🚀 Publish Story Now'
    default: return '📋 Submit for Review'
  }
})

// Quill modules
const editorModules = {
  toolbar: [
    [{ header: [1, 2, 3, false] }],
    ['bold', 'italic', 'underline', 'strike'],
    [{ color: [] }, { background: [] }],
    [{ list: 'ordered' }, { list: 'bullet' }],
    ['blockquote', 'code-block'],
    ['link', 'image'],
    [{ align: [] }],
    ['clean']
  ]
}

// Country list
const countries = [
  { code: 'US', name: 'United States', flag: '🇺🇸' }, { code: 'GB', name: 'United Kingdom', flag: '🇬🇧' },
  { code: 'CA', name: 'Canada', flag: '🇨🇦' }, { code: 'AU', name: 'Australia', flag: '🇦🇺' },
  { code: 'NG', name: 'Nigeria', flag: '🇳🇬' }, { code: 'KE', name: 'Kenya', flag: '🇰🇪' },
  { code: 'ZA', name: 'South Africa', flag: '🇿🇦' }, { code: 'GH', name: 'Ghana', flag: '🇬🇭' },
  { code: 'IN', name: 'India', flag: '🇮🇳' }, { code: 'PH', name: 'Philippines', flag: '🇵🇭' },
  { code: 'DE', name: 'Germany', flag: '🇩🇪' }, { code: 'FR', name: 'France', flag: '🇫🇷' },
  { code: 'BR', name: 'Brazil', flag: '🇧🇷' }, { code: 'MX', name: 'Mexico', flag: '🇲🇽' },
  { code: 'JP', name: 'Japan', flag: '🇯🇵' }, { code: 'KR', name: 'South Korea', flag: '🇰🇷' },
  { code: 'CN', name: 'China', flag: '🇨🇳' }, { code: 'AE', name: 'UAE', flag: '🇦🇪' },
  { code: 'EG', name: 'Egypt', flag: '🇪🇬' }, { code: 'ET', name: 'Ethiopia', flag: '🇪🇹' },
  { code: 'TZ', name: 'Tanzania', flag: '🇹🇿' }, { code: 'UG', name: 'Uganda', flag: '🇺🇬' },
  { code: 'RW', name: 'Rwanda', flag: '🇷🇼' }, { code: 'CM', name: 'Cameroon', flag: '🇨🇲' },
  { code: 'CI', name: "Côte d'Ivoire", flag: '🇨🇮' }, { code: 'SN', name: 'Senegal', flag: '🇸🇳' },
  { code: 'JM', name: 'Jamaica', flag: '🇯🇲' }, { code: 'TT', name: 'Trinidad & Tobago', flag: '🇹🇹' },
  { code: 'BB', name: 'Barbados', flag: '🇧🇧' }, { code: 'NZ', name: 'New Zealand', flag: '🇳🇿' },
  { code: 'IE', name: 'Ireland', flag: '🇮🇪' }, { code: 'NL', name: 'Netherlands', flag: '🇳🇱' },
  { code: 'SE', name: 'Sweden', flag: '🇸🇪' }, { code: 'NO', name: 'Norway', flag: '🇳🇴' },
  { code: 'DK', name: 'Denmark', flag: '🇩🇰' }, { code: 'FI', name: 'Finland', flag: '🇫🇮' },
  { code: 'IT', name: 'Italy', flag: '🇮🇹' }, { code: 'ES', name: 'Spain', flag: '🇪🇸' },
  { code: 'PT', name: 'Portugal', flag: '🇵🇹' }, { code: 'AR', name: 'Argentina', flag: '🇦🇷' },
  { code: 'CO', name: 'Colombia', flag: '🇨🇴' }, { code: 'CL', name: 'Chile', flag: '🇨🇱' },
  { code: 'PE', name: 'Peru', flag: '🇵🇪' }, { code: 'SG', name: 'Singapore', flag: '🇸🇬' },
  { code: 'MY', name: 'Malaysia', flag: '🇲🇾' }, { code: 'ID', name: 'Indonesia', flag: '🇮🇩' },
  { code: 'TH', name: 'Thailand', flag: '🇹🇭' }, { code: 'VN', name: 'Vietnam', flag: '🇻🇳' },
  { code: 'BD', name: 'Bangladesh', flag: '🇧🇩' }, { code: 'PK', name: 'Pakistan', flag: '🇵🇰' }
].sort((a, b) => a.name.localeCompare(b.name))

// Status formatting helpers
function statusBadge(s) {
  return {
    DRAFT: 'badge-draft', PENDING_REVIEW: 'badge-pending', NEEDS_REVISION: 'badge-pending',
    APPROVED: 'badge-approved', PUBLISHED: 'badge-published', REJECTED: 'badge-rejected',
    ARCHIVED: 'badge-draft'
  }[s] || 'badge-draft'
}
function formatStatus(s) { return s ? s.replace(/_/g, ' ').replace(/\b\w/g, c => c.toUpperCase()) : s }

// ── Cover Image Handlers ───────────────────────────────────────
function triggerCoverInput() { coverFile.value = null; coverPreview.value = null; form.featuredImage = '' }
function replaceCover() { triggerCoverInput() }
function removeCover() { coverPreview.value = null; coverFile.value = null; form.featuredImage = '' }

function handleCoverDrop(e) {
  const files = e.dataTransfer?.files
  if (files?.length) processCoverFile(files[0])
}
function handleCoverSelect(e) {
  const files = e.target?.files
  if (files?.length) processCoverFile(files[0])
}

async function processCoverFile(file) {
  if (!file.type.startsWith('image/')) { alert('Please select an image file (JPG, PNG, or WEBP).'); return }
  if (!['image/jpeg', 'image/png', 'image/webp'].includes(file.type)) { alert('Unsupported format. Use JPG, PNG, or WEBP.'); return }
  if (file.size > 10 * 1024 * 1024) { alert('Image must be under 10 MB.'); return }

  // Show preview immediately
  coverPreview.value = URL.createObjectURL(file)
  coverFile.value = file

  // Upload immediately
  const fd = new FormData()
  fd.append('file', file)
  fd.append('type', 'images')
  try {
    const r = await adminApi.uploadMedia(fd)
    form.featuredImage = r.data?.data?.filePath || ''
  } catch (e) {
    console.error('Cover upload failed:', e)
    // Keep preview; retry on save
  }
}

// ── Auto-Save Draft ────────────────────────────────────────────
let autoSaveTimer = null

function triggerAutoSave() {
  draftAutoSaved.value = false
  clearTimeout(autoSaveTimer)
  autoSaveTimer = setTimeout(saveDraftToStorage, 8000)
}

function saveDraftToStorage() {
  try {
    const draft = {
      ...form,
      content: storyContent.value,
      publishMode: publishMode.value,
      _timestamp: Date.now()
    }
    const key = isEdit.value ? `ssm_story_draft_${route.params.id}` : 'ssm_story_draft_new'
    localStorage.setItem(key, JSON.stringify(draft))
    draftAutoSaved.value = true
    setTimeout(() => { draftAutoSaved.value = false }, 3000)
  } catch { /* quota exceeded, ignore */ }
}

function loadDraftFromStorage() {
  try {
    const key = isEdit.value ? `ssm_story_draft_${route.params.id}` : 'ssm_story_draft_new'
    const raw = localStorage.getItem(key)
    if (!raw) return false
    const draft = JSON.parse(raw)
    // Only restore drafts less than 24h old
    if (draft._timestamp && Date.now() - draft._timestamp > 86400000) {
      localStorage.removeItem(key)
      return false
    }
    // Restore form fields
    Object.keys(form).forEach(k => {
      if (k in draft) form[k] = draft[k]
    })
    if (draft.content) storyContent.value = draft.content
    if (draft.publishMode) publishMode.value = draft.publishMode
    if (draft.featuredImage) coverPreview.value = draft.featuredImage
    excerptCharCount.value = (form.excerpt || '').length
    localStorage.removeItem(key)
    return true
  } catch { return false }
}

function clearDraft() {
  const key = isEdit.value ? `ssm_story_draft_${route.params.id}` : 'ssm_story_draft_new'
  localStorage.removeItem(key)
}

// ── Load Existing Story (Edit Mode) ────────────────────────────
onMounted(async () => {
  if (isEdit.value) {
    try {
      const r = await adminApi.getStory(route.params.id)
      const story = r.data?.data
      if (story) {
        Object.assign(form, {
          title: story.title || '',
          excerpt: story.excerpt || '',
          featuredImage: story.featuredImage || '',
          authorName: story.authorName || '',
          authorCountry: story.authorCountry || '',
          authorCity: story.authorCity || '',
          authorEmail: story.authorEmail || '',
          authorAgeRange: story.authorAgeRange || '',
          category: story.category || 'PERSONAL_STORY',
          isFeatured: story.isFeatured || false,
          isSuccessStory: story.isSuccessStory || false,
          pinnedToHomepage: story.pinnedToHomepage || false,
          publishAnonymously: story.publishAnonymously || false,
          reviewerNotes: story.reviewerNotes || '',
          status: story.status || ''
        })
        storyContent.value = story.content || ''
        if (story.featuredImage) coverPreview.value = story.featuredImage
        excerptCharCount.value = (story.excerpt || '').length
        // Pre-select publish mode based on current status
        if (story.status === 'DRAFT') publishMode.value = 'DRAFT'
        else if (story.status === 'PUBLISHED') publishMode.value = 'PUBLISH_NOW'
        else publishMode.value = 'SUBMIT_FOR_REVIEW'
        // Force editor re-render with loaded content
        editorKey.value++
      }
    } catch (e) {
      console.error('Failed to load story:', e)
    }
  } else {
    // Check for saved draft
    const restored = loadDraftFromStorage()
    if (restored) {
      editorKey.value++ // re-render editor with restored content
    }
  }
})

onBeforeUnmount(() => {
  clearTimeout(autoSaveTimer)
})

// ── Form Submission ────────────────────────────────────────────
async function handleSave() {
  // Validate
  if (!form.title.trim()) { alert('Story Title is required.'); return }
  if (!form.authorName.trim()) { alert('Author Name is required.'); return }

  const rawContent = storyContent.value
  if (!rawContent || rawContent === '<p><br></p>' || rawContent === '<p></p>' || rawContent.replace(/<[^>]+>/g, '').trim().length < 10) {
    alert('Story Content is required. Please write at least a few sentences.'); return
  }

  saving.value = true
  saved.value = false

  try {
    // Upload cover if still pending
    if (coverFile.value && !form.featuredImage) {
      const fd = new FormData()
      fd.append('file', coverFile.value)
      fd.append('type', 'images')
      const r = await adminApi.uploadMedia(fd)
      form.featuredImage = r.data?.data?.filePath || ''
    }

    const payload = {
      ...form,
      content: storyContent.value,
      publishMode: publishMode.value
    }
    delete payload.status // Let backend determine status

    if (isEdit.value) {
      await adminApi.updateStory(route.params.id, payload)
    } else {
      await adminApi.createStory(payload)
    }

    saved.value = true
    clearDraft()

    // Show success briefly then redirect
    setTimeout(() => {
      saved.value = false
      if (!isEdit.value) {
        router.push('/admin/stories')
      }
    }, 1000)

  } catch (e) {
    const msg = e.response?.data?.message || e.response?.data?.errors?.[0] || 'Unknown error'
    alert('Failed to save story: ' + msg)
  } finally {
    saving.value = false
  }
}
</script>

<style>
/* Quill editor overrides */
.ql-container {
  min-height: 350px;
  font-size: 15px;
  font-family: inherit;
}
.ql-editor {
  min-height: 350px;
  line-height: 1.7;
}
.ql-editor.ql-blank::before {
  font-style: normal;
  color: #9CA3AF;
  font-size: 15px;
}
.ql-toolbar.ql-snow {
  border-radius: 0;
  border-left: none;
  border-right: none;
  border-top: none;
  background: #F9FAFB;
  padding: 10px 16px;
}
.ql-container.ql-snow {
  border: none !important;
}

/* Fade-in animation */
@keyframes fadeInUp {
  from { opacity: 0; transform: translateY(8px); }
  to   { opacity: 1; transform: translateY(0); }
}
.animate-fade-in {
  animation: fadeInUp 0.4s ease-out;
}
</style>
