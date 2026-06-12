<template>
  <AdminLayout>
    <!-- Header -->
    <div class="flex items-center justify-between mb-6">
      <div>
        <h1 class="text-2xl font-headings font-bold">Campaign Manager</h1>
        <p class="text-sm" style="color:var(--text-secondary)">Create, schedule, and track advertisements & promotions</p>
      </div>
      <div class="flex gap-2">
        <button @click="checkExpirations" class="admin-btn admin-btn-outline admin-btn-sm">🔄 Check Expirations</button>
        <button @click="openCreate" class="admin-btn admin-btn-primary">+ New Campaign</button>
      </div>
    </div>

    <!-- ================================================================ -->
    <!-- DASHBOARD STATS                                                   -->
    <!-- ================================================================ -->
    <div class="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-6 gap-3 mb-6">
      <div v-for="s in statCards" :key="s.label" class="admin-card text-center py-4" :style="{ borderLeft: `4px solid ${s.color}` }">
        <div class="text-2xl font-bold font-headings" :style="{ color: s.color }">{{ s.value }}</div>
        <div class="text-xs font-semibold mt-1" style="color:var(--text-secondary)">{{ s.label }}</div>
      </div>
    </div>

    <!-- ================================================================ -->
    <!-- FILTERS & DATA TABLE                                              -->
    <!-- ================================================================ -->
    <div class="flex gap-2 mb-4">
      <select v-model="filterStatus" class="admin-select" @change="loadAds">
        <option value="">All Campaigns</option>
        <option value="ACTIVE">Active</option>
        <option value="SCHEDULED">Scheduled</option>
        <option value="PAUSED">Paused</option>
        <option value="EXPIRED">Expired</option>
        <option value="ARCHIVED">Archived</option>
      </select>
      <select v-model="filterType" class="admin-select" @change="loadAds">
        <option value="">All Types</option>
        <option value="HOMEPAGE_BANNER">Homepage Banner</option>
        <option value="SIDEBAR_BANNER">Sidebar Banner</option>
        <option value="STORY_PROMOTION">Story Promotion</option>
        <option value="SUCCESS_STORY_PROMOTION">Success Story</option>
        <option value="PODCAST_PROMOTION">Podcast</option>
        <option value="COMMUNITY_ANNOUNCEMENT">Announcement</option>
        <option value="NEWSLETTER_CAMPAIGN">Newsletter</option>
        <option value="EVENT_PROMOTION">Event</option>
        <option value="SPONSORED_CAMPAIGN">Sponsored</option>
      </select>
      <input v-model="search" class="admin-search" placeholder="Search campaigns..." />
    </div>

    <!-- Data Table -->
    <div class="admin-card overflow-x-auto">
      <table class="admin-table" v-if="filteredAds.length">
        <thead><tr>
          <th>Campaign</th><th>Type</th><th>Placement</th><th>Schedule</th>
          <th>Stats</th><th>Status</th><th class="text-right">Actions</th>
        </tr></thead>
        <tbody>
          <tr v-for="ad in filteredAds" :key="ad.id">
            <td>
              <div class="flex items-center gap-3">
                <img v-if="ad.imageUrl" :src="ad.imageUrl" class="w-10 h-10 rounded-lg object-cover flex-shrink-0" />
                <div class="min-w-0">
                  <div class="text-sm font-semibold truncate">{{ ad.title }}</div>
                  <div class="text-xs" style="color:var(--text-secondary)">{{ ad.campaignName || '—' }}</div>
                </div>
              </div>
            </td>
            <td><span class="text-xs font-semibold">{{ formatType(ad.adType) }}</span></td>
            <td class="text-xs">{{ ad.placement || 'SIDEBAR' }}</td>
            <td class="text-xs whitespace-nowrap">
              <div>{{ ad.startDate ? formatDate(ad.startDate) : '—' }}</div>
              <div style="color:var(--text-secondary)">→ {{ ad.endDate ? formatDate(ad.endDate) : 'Ongoing' }}</div>
            </td>
            <td>
              <div class="text-xs"><span class="font-semibold">{{ ad.clicksCount || 0 }}</span> clicks</div>
              <div class="text-xs" style="color:var(--text-secondary)">{{ ad.impressionsCount || 0 }} views</div>
            </td>
            <td><span class="admin-badge" :class="statusBadge(ad.status)">{{ ad.status }}</span></td>
            <td class="text-right">
              <div class="flex items-center justify-end gap-1 flex-wrap">
                <button @click="openEdit(ad)" class="admin-btn admin-btn-outline admin-btn-sm">Edit</button>
                <button @click="openPreview(ad)" class="admin-btn admin-btn-outline admin-btn-sm">👁</button>
                <button @click="duplicateAd(ad)" class="admin-btn admin-btn-outline admin-btn-sm">📋</button>
                <template v-if="ad.status === 'ACTIVE'">
                  <button @click="changeStatus(ad, 'PAUSED')" class="admin-btn admin-btn-outline admin-btn-sm">⏸</button>
                </template>
                <template v-else-if="ad.status === 'PAUSED'">
                  <button @click="changeStatus(ad, 'ACTIVE')" class="admin-btn admin-btn-success admin-btn-sm">▶</button>
                </template>
                <button v-if="ad.status !== 'ARCHIVED'" @click="changeStatus(ad, 'ARCHIVED')" class="admin-btn admin-btn-outline admin-btn-sm">📦</button>
                <button v-if="ad.status === 'ARCHIVED'" @click="deleteAd(ad.id)" class="admin-btn admin-btn-danger admin-btn-sm">🗑</button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
      <div v-else class="text-center py-12" style="color:var(--text-secondary)"><div class="text-4xl mb-3">📢</div>No campaigns found</div>
    </div>

    <!-- ================================================================ -->
    <!-- TOP PERFORMING CAMPAIGNS                                          -->
    <!-- ================================================================ -->
    <div class="mt-8" v-if="topCampaigns.length">
      <h2 class="text-lg font-headings font-bold mb-4">🏆 Top Performing Campaigns</h2>
      <div class="grid grid-cols-1 md:grid-cols-3 gap-4">
        <div v-for="(c, i) in topCampaigns" :key="c.id" class="admin-card">
          <div class="flex items-center gap-3 mb-3">
            <div class="w-8 h-8 rounded-full flex items-center justify-center text-white font-bold text-sm" :style="{ background: i === 0 ? '#F59E0B' : i === 1 ? '#94A3B8' : '#CD853F' }">{{ i + 1 }}</div>
            <div class="min-w-0"><div class="text-sm font-semibold truncate">{{ c.title }}</div><div class="text-xs" style="color:var(--text-secondary)">{{ c.campaignName || '—' }}</div></div>
          </div>
          <div class="grid grid-cols-3 gap-2 text-center">
            <div><div class="text-lg font-bold text-[#1E3A8A]">{{ c.clicks }}</div><div class="text-xs" style="color:var(--text-secondary)">Clicks</div></div>
            <div><div class="text-lg font-bold text-gray-600">{{ c.impressions }}</div><div class="text-xs" style="color:var(--text-secondary)">Views</div></div>
            <div><div class="text-lg font-bold text-green-600">{{ c.ctr }}%</div><div class="text-xs" style="color:var(--text-secondary)">CTR</div></div>
          </div>
        </div>
      </div>
    </div>

    <!-- ================================================================ -->
    <!-- CREATE / EDIT MODAL                                               -->
    <!-- ================================================================ -->
    <div v-if="showBuilder" class="admin-modal-overlay" @click.self="showBuilder = false">
      <div class="admin-modal max-w-4xl max-h-[90vh] overflow-y-auto">
        <div class="admin-modal-header sticky top-0 bg-white z-10 border-b pb-3">
          <h3 class="text-lg font-headings font-bold">{{ editingId ? 'Edit Campaign' : 'Create Campaign' }}</h3>
          <button @click="showBuilder = false" class="admin-btn admin-btn-outline admin-btn-sm">✕</button>
        </div>
        <div class="admin-modal-body space-y-5">
          <!-- Basic Info -->
          <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div>
              <label class="text-xs font-semibold block mb-1">Title *</label>
              <input v-model="form.title" required class="admin-input w-full" placeholder="Campaign title" />
            </div>
            <div>
              <label class="text-xs font-semibold block mb-1">Campaign Name</label>
              <input v-model="form.campaignName" class="admin-input w-full" placeholder="e.g. Summer 2026 Awareness" />
            </div>
          </div>
          <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div>
              <label class="text-xs font-semibold block mb-1">Type</label>
              <select v-model="form.adType" class="admin-input w-full">
                <option value="HOMEPAGE_BANNER">Homepage Banner</option>
                <option value="SIDEBAR_BANNER">Sidebar Banner</option>
                <option value="STORY_PROMOTION">Story Promotion</option>
                <option value="SUCCESS_STORY_PROMOTION">Success Story Promotion</option>
                <option value="PODCAST_PROMOTION">Podcast Promotion</option>
                <option value="COMMUNITY_ANNOUNCEMENT">Community Announcement</option>
                <option value="NEWSLETTER_CAMPAIGN">Newsletter Campaign</option>
                <option value="EVENT_PROMOTION">Event Promotion</option>
                <option value="SPONSORED_CAMPAIGN">Sponsored Campaign</option>
              </select>
            </div>
            <div>
              <label class="text-xs font-semibold block mb-1">Placement</label>
              <select v-model="form.placement" class="admin-input w-full">
                <option value="HOMEPAGE_HERO">Homepage Hero</option>
                <option value="HOMEPAGE_CONTENT">Homepage Content</option>
                <option value="STORIES_PAGE">Stories Page</option>
                <option value="SUCCESS_STORIES_PAGE">Success Stories Page</option>
                <option value="PODCAST_PAGE">Podcast Page</option>
                <option value="SIDEBAR">Sidebar</option>
                <option value="FOOTER">Footer</option>
                <option value="SITE_WIDE_BANNER">Site-Wide Banner</option>
              </select>
            </div>
          </div>

          <!-- Content Builder -->
          <div class="bg-gray-50 rounded-xl p-4 space-y-3">
            <h4 class="font-headings font-bold text-sm text-gray-700">📝 Content Builder</h4>
            <div>
              <label class="text-xs font-semibold block mb-1">Headline</label>
              <input v-model="form.headline" class="admin-input w-full" placeholder="Attention-grabbing headline" />
            </div>
            <div>
              <label class="text-xs font-semibold block mb-1">Subheadline</label>
              <input v-model="form.subheadline" class="admin-input w-full" placeholder="Supporting subheadline" />
            </div>
            <div>
              <label class="text-xs font-semibold block mb-1">Description</label>
              <textarea v-model="form.description" class="admin-input w-full" rows="3" placeholder="Campaign description..."></textarea>
            </div>
            <div class="grid grid-cols-1 md:grid-cols-2 gap-3">
              <div>
                <label class="text-xs font-semibold block mb-1">Call To Action Text</label>
                <input v-model="form.ctaText" class="admin-input w-full" placeholder="e.g. Read More, Subscribe Now" />
              </div>
              <div>
                <label class="text-xs font-semibold block mb-1">Destination URL</label>
                <input v-model="form.targetUrl" class="admin-input w-full" placeholder="https://..." />
              </div>
            </div>
          </div>

          <!-- Media -->
          <div>
            <label class="text-xs font-semibold block mb-2">🖼️ Campaign Image</label>
            <div v-if="imagePreview || form.imageUrl" class="relative rounded-xl overflow-hidden border mb-3 bg-gray-100">
              <img :src="imagePreview || form.imageUrl" class="w-full h-40 object-cover" />
              <button @click="imagePreview = null; form.imageUrl = ''; imageFile = null" class="absolute top-2 right-2 w-7 h-7 bg-red-500 text-white rounded-full flex items-center justify-center text-xs">✕</button>
            </div>
            <div v-else class="border-2 border-dashed border-gray-300 rounded-xl p-6 text-center cursor-pointer hover:border-[#1E3A8A]/50 hover:bg-blue-50/20 transition-all" @click="$refs.adImageInput.click()">
              <input ref="adImageInput" type="file" accept="image/png,image/jpeg,image/webp" class="hidden" @change="handleImageSelect" />
              <p class="text-sm font-semibold text-gray-600">Upload HD Image</p>
              <p class="text-xs text-gray-400 mt-1">PNG, JPG, WEBP — Max 10MB</p>
            </div>
            <div class="mt-2">
              <label class="text-xs text-gray-400">Or enter Image URL:</label>
              <input v-model="form.imageUrl" class="admin-input w-full mt-1" placeholder="https://..." />
            </div>
          </div>

          <!-- Scheduling -->
          <div class="bg-gray-50 rounded-xl p-4 space-y-3">
            <h4 class="font-headings font-bold text-sm text-gray-700">📅 Scheduling</h4>
            <div class="grid grid-cols-1 md:grid-cols-2 gap-3">
              <div>
                <label class="text-xs font-semibold block mb-1">Start Date</label>
                <input v-model="form.startDate" type="date" class="admin-input w-full" />
              </div>
              <div>
                <label class="text-xs font-semibold block mb-1">End Date</label>
                <input v-model="form.endDate" type="date" class="admin-input w-full" />
              </div>
            </div>
            <p class="text-xs text-gray-400">Leave End Date empty for ongoing campaigns. Scheduled campaigns auto-activate on Start Date.</p>
          </div>

          <!-- Sponsor -->
          <div class="bg-gray-50 rounded-xl p-4 space-y-3">
            <h4 class="font-headings font-bold text-sm text-gray-700">🤝 Sponsor Info (Future)</h4>
            <div class="grid grid-cols-1 md:grid-cols-2 gap-3">
              <div>
                <label class="text-xs font-semibold block mb-1">Sponsor Name</label>
                <input v-model="form.sponsorName" class="admin-input w-full" placeholder="Organization name" />
              </div>
              <div>
                <label class="text-xs font-semibold block mb-1">Sponsor Website</label>
                <input v-model="form.sponsorWebsite" class="admin-input w-full" placeholder="https://..." />
              </div>
            </div>
            <div>
              <label class="text-xs font-semibold block mb-1">Sponsor Logo URL</label>
              <input v-model="form.sponsorLogo" class="admin-input w-full" placeholder="https://..." />
            </div>
            <div>
              <label class="text-xs font-semibold block mb-1">Sponsor Notes</label>
              <textarea v-model="form.sponsorNotes" class="admin-input w-full" rows="2" placeholder="Internal notes about the sponsorship"></textarea>
            </div>
          </div>
        </div>
        <div class="admin-modal-footer sticky bottom-0 bg-white border-t pt-3 flex gap-2">
          <button @click="saveCampaign" :disabled="saving" class="admin-btn admin-btn-primary">{{ saving ? 'Saving...' : (editingId ? 'Update Campaign' : 'Create Campaign') }}</button>
          <button @click="showBuilder = false" class="admin-btn admin-btn-outline">Cancel</button>
        </div>
      </div>
    </div>

    <!-- ================================================================ -->
    <!-- PREVIEW MODAL                                                     -->
    <!-- ================================================================ -->
    <div v-if="previewAd" class="admin-modal-overlay" @click.self="previewAd = null">
      <div class="admin-modal max-w-5xl">
        <div class="admin-modal-header">
          <div><h3 class="text-lg font-headings font-bold">Preview: {{ previewAd.title }}</h3></div>
          <div class="flex gap-2">
            <button @click="previewMode = 'desktop'" class="text-xs px-2 py-1 rounded" :class="previewMode === 'desktop' ? 'bg-[#1E3A8A] text-white' : 'bg-gray-100'">🖥 Desktop</button>
            <button @click="previewMode = 'tablet'" class="text-xs px-2 py-1 rounded" :class="previewMode === 'tablet' ? 'bg-[#1E3A8A] text-white' : 'bg-gray-100'">📱 Tablet</button>
            <button @click="previewMode = 'mobile'" class="text-xs px-2 py-1 rounded" :class="previewMode === 'mobile' ? 'bg-[#1E3A8A] text-white' : 'bg-gray-100'">📱 Mobile</button>
            <button @click="previewAd = null" class="admin-btn admin-btn-outline admin-btn-sm">✕</button>
          </div>
        </div>
        <div class="admin-modal-body flex justify-center">
          <div :class="previewWrapperClass">
            <!-- Simulated campaign preview -->
            <div class="rounded-xl overflow-hidden shadow-lg border border-gray-200 bg-white">
              <div class="relative">
                <img v-if="previewAd.imageUrl" :src="previewAd.imageUrl" class="w-full object-cover" :style="{ height: previewMode === 'desktop' ? '300px' : previewMode === 'tablet' ? '200px' : '150px' }" />
                <div v-else class="w-full bg-gradient-to-br from-blue-900 to-purple-900 flex items-center justify-center text-white text-4xl" :style="{ height: previewMode === 'desktop' ? '300px' : '150px' }">📢</div>
                <div class="absolute inset-0 bg-gradient-to-t from-black/60 to-transparent flex flex-col justify-end p-6">
                  <h2 class="text-white font-headings font-bold" :class="previewMode === 'desktop' ? 'text-3xl' : 'text-xl'">{{ previewAd.headline || previewAd.title }}</h2>
                  <p v-if="previewAd.subheadline" class="text-blue-200 mt-1" :class="previewMode === 'desktop' ? 'text-lg' : 'text-sm'">{{ previewAd.subheadline }}</p>
                </div>
              </div>
              <div class="p-4">
                <p v-if="previewAd.description" class="text-sm text-gray-600 mb-3">{{ previewAd.description }}</p>
                <div class="flex items-center justify-between">
                  <span class="text-xs text-gray-400">{{ formatType(previewAd.adType) }} · {{ previewAd.placement }}</span>
                  <span v-if="previewAd.ctaText" class="inline-block px-5 py-2.5 bg-[#1E3A8A] text-white text-sm font-bold rounded-xl cursor-pointer hover:bg-[#1E40AF] transition-colors">{{ previewAd.ctaText }}</span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { adminApi } from '@/api/admin'
import AdminLayout from '@/components/layout/AdminLayout.vue'

// State
const ads = ref([])
const topCampaigns = ref([])
const filterStatus = ref('')
const filterType = ref('')
const search = ref('')
const showBuilder = ref(false)
const editingId = ref(null)
const saving = ref(false)
const previewAd = ref(null)
const previewMode = ref('desktop')
const imagePreview = ref(null)
const imageFile = ref(null)

const form = reactive({
  title: '', campaignName: '', adType: 'SIDEBAR_BANNER', headline: '', subheadline: '',
  description: '', ctaText: '', imageUrl: '', targetUrl: '', placement: 'SIDEBAR',
  startDate: null, endDate: null, sponsorName: '', sponsorLogo: '', sponsorWebsite: '', sponsorNotes: ''
})

// Stats
const statCards = computed(() => [
  { label: 'Active', value: ads.value.filter(a => a.status === 'ACTIVE').length, color: '#10B981' },
  { label: 'Scheduled', value: ads.value.filter(a => a.status === 'SCHEDULED').length, color: '#3B82F6' },
  { label: 'Expired', value: ads.value.filter(a => a.status === 'EXPIRED' || (a.endDate && new Date(a.endDate) < new Date() && a.status !== 'ARCHIVED')).length, color: '#6B7280' },
  { label: 'Total Views', value: formatNum(ads.value.reduce((s, a) => s + (a.impressionsCount || 0), 0)), color: '#1E3A8A' },
  { label: 'Total Clicks', value: formatNum(ads.value.reduce((s, a) => s + (a.clicksCount || 0), 0)), color: '#F59E0B' },
  { label: 'Campaigns', value: [...new Set(ads.value.filter(a => a.campaignName).map(a => a.campaignName))].length, color: '#8B5CF6' }
])

const filteredAds = computed(() => {
  let result = ads.value
  if (filterStatus.value) result = result.filter(a => a.status === filterStatus.value)
  if (filterType.value) result = result.filter(a => a.adType === filterType.value)
  if (search.value) {
    const q = search.value.toLowerCase()
    result = result.filter(a => (a.title || '').toLowerCase().includes(q) || (a.campaignName || '').toLowerCase().includes(q))
  }
  return result
})

const previewWrapperClass = computed(() =>
  previewMode.value === 'desktop' ? 'w-full' : previewMode.value === 'tablet' ? 'max-w-md' : 'max-w-xs'
)

// Helpers
function formatNum(n) { if (n >= 1000000) return (n/1000000).toFixed(1)+'M'; if (n >= 1000) return (n/1000).toFixed(1)+'K'; return String(n) }
function formatDate(d) { if (!d) return ''; try { return new Date(d).toLocaleDateString('en-US', { month: 'short', day: 'numeric', year: 'numeric' }) } catch { return d } }
function formatType(t) { if (!t) return ''; return t.replace(/_/g, ' ').replace(/\b\w/g, c => c.toUpperCase()) }
function statusBadge(s) { return { ACTIVE: 'badge-published', SCHEDULED: 'badge-approved', PAUSED: 'badge-pending', EXPIRED: 'badge-draft', ARCHIVED: 'badge-rejected' }[s] || 'badge-draft' }

// Data loading
async function loadAds() {
  try {
    const p = {}
    if (filterStatus.value) p.status = filterStatus.value
    const r = await adminApi.getAds(p)
    ads.value = r.data || []
    if (!Array.isArray(ads.value)) ads.value = []
  } catch {}
}

async function loadStats() {
  try {
    const [topRes] = await Promise.all([adminApi.getTopCampaigns(3)])
    topCampaigns.value = topRes.data?.data || topRes.data || []
  } catch {}
}

// Image handling
function handleImageSelect(e) {
  const file = e.target?.files?.[0]
  if (!file) return
  if (file.size > 10*1024*1024) { alert('Max 10MB'); return }
  imagePreview.value = URL.createObjectURL(file)
  imageFile.value = file
  const fd = new FormData(); fd.append('file', file); fd.append('type', 'images')
  adminApi.uploadMedia(fd).then(r => { form.imageUrl = r.data?.data?.filePath || '' }).catch(() => {})
}

// CRUD
function openCreate() { resetForm(); editingId.value = null; showBuilder.value = true }
function openEdit(ad) {
  editingId.value = ad.id
  Object.assign(form, {
    title: ad.title || '', campaignName: ad.campaignName || '', adType: ad.adType || 'SIDEBAR_BANNER',
    headline: ad.headline || '', subheadline: ad.subheadline || '', description: ad.description || '',
    ctaText: ad.ctaText || '', imageUrl: ad.imageUrl || '', targetUrl: ad.targetUrl || '',
    placement: ad.placement || 'SIDEBAR', startDate: ad.startDate || null, endDate: ad.endDate || null,
    sponsorName: ad.sponsorName || '', sponsorLogo: ad.sponsorLogo || '',
    sponsorWebsite: ad.sponsorWebsite || '', sponsorNotes: ad.sponsorNotes || ''
  })
  imagePreview.value = null; imageFile.value = null
  showBuilder.value = true
}

function resetForm() {
  Object.assign(form, { title: '', campaignName: '', adType: 'SIDEBAR_BANNER', headline: '', subheadline: '', description: '', ctaText: '', imageUrl: '', targetUrl: '', placement: 'SIDEBAR', startDate: null, endDate: null, sponsorName: '', sponsorLogo: '', sponsorWebsite: '', sponsorNotes: '' })
  imagePreview.value = null; imageFile.value = null
}

async function saveCampaign() {
  if (!form.title.trim() || !form.imageUrl.trim()) { alert('Title and image are required'); return }
  saving.value = true
  try {
    if (editingId.value) { await adminApi.updateAd(editingId.value, form) }
    else { await adminApi.createAd(form) }
    showBuilder.value = false; loadAds(); loadStats()
  } catch (e) { alert('Error: ' + (e.response?.data?.message || 'Unknown')) }
  finally { saving.value = false }
}

async function duplicateAd(ad) {
  try { await adminApi.duplicateAd(ad.id); loadAds() } catch { alert('Failed') }
}

async function changeStatus(ad, status) {
  try { await adminApi.updateAdStatus(ad.id, status); loadAds(); loadStats() } catch { alert('Failed') }
}

async function deleteAd(id) {
  if (!confirm('Permanently delete this campaign?')) return
  try { await adminApi.deleteAd(id); loadAds(); loadStats() } catch { alert('Failed') }
}

function openPreview(ad) { previewAd.value = ad; previewMode.value = 'desktop' }

async function checkExpirations() {
  try { await adminApi.checkAdExpirations(); loadAds(); loadStats() } catch { alert('Check failed') }
}

onMounted(() => { loadAds(); loadStats() })
</script>
