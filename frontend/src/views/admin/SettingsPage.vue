<template>
  <AdminLayout>
    <h1 class="text-2xl font-headings font-bold mb-6">Website Settings</h1>

    <div class="grid grid-cols-1 lg:grid-cols-2 gap-6">
      <!-- General -->
      <div class="admin-card">
        <h2 class="text-lg font-headings font-bold mb-4">General</h2>
        <div class="space-y-4">
          <div><label class="text-xs font-semibold block mb-1">Website Name</label><input v-model="settings.siteName" class="admin-input w-full" /></div>
          <div><label class="text-xs font-semibold block mb-1">Tagline</label><input v-model="settings.tagline" class="admin-input w-full" /></div>
          <div><label class="text-xs font-semibold block mb-1">Meta Description</label><textarea v-model="settings.metaDescription" class="admin-input w-full" rows="2" /></div>
        </div>
      </div>

      <!-- Contact Info -->
      <div class="admin-card">
        <h2 class="text-lg font-headings font-bold mb-4">Contact Information</h2>
        <div class="space-y-4">
          <div><label class="text-xs font-semibold block mb-1">Email Address</label><input v-model="settings.contactEmail" class="admin-input w-full" type="email" /></div>
          <div><label class="text-xs font-semibold block mb-1">WhatsApp Number</label><input v-model="settings.whatsappNumber" class="admin-input w-full" /></div>
          <div><label class="text-xs font-semibold block mb-1">YouTube Channel URL</label><input v-model="settings.youtubeUrl" class="admin-input w-full" /></div>
        </div>
      </div>

      <!-- Social Media -->
      <div class="admin-card">
        <h2 class="text-lg font-headings font-bold mb-4">Social Media Links</h2>
        <div class="space-y-3">
          <div v-for="sm in socialLinks" :key="sm.platform" class="flex items-center gap-3">
            <span class="text-sm font-semibold w-24">{{ sm.label }}</span>
            <input v-model="sm.url" class="admin-input flex-1" :placeholder="sm.placeholder" />
            <label class="flex items-center gap-1 text-xs"><input type="checkbox" v-model="sm.active" /> Active</label>
          </div>
        </div>
      </div>

      <!-- SEO & Analytics -->
      <div class="admin-card">
        <h2 class="text-lg font-headings font-bold mb-4">SEO & Analytics</h2>
        <div class="space-y-4">
          <div><label class="text-xs font-semibold block mb-1">Google Analytics ID</label><input v-model="settings.gaId" class="admin-input w-full" placeholder="G-XXXXXXXXXX" /></div>
          <div><label class="text-xs font-semibold block mb-1">Facebook Pixel ID</label><input v-model="settings.fbPixelId" class="admin-input w-full" /></div>
          <div><label class="text-xs font-semibold block mb-1">Google Search Console Verification</label><input v-model="settings.gscVerification" class="admin-input w-full" /></div>
          <label class="flex items-center gap-2 text-sm"><input type="checkbox" v-model="settings.enableIndexing" /> Allow search engine indexing</label>
        </div>
      </div>
    </div>

    <div class="mt-6 flex gap-3">
      <button @click="saveSettings" class="admin-btn admin-btn-primary" :disabled="saving">{{ saving ? 'Saving...' : 'Save Settings' }}</button>
      <button @click="fetchSettings" class="admin-btn admin-btn-outline">Reset</button>
    </div>
    <p v-if="saved" class="text-sm text-emerald-500 mt-2">✓ Settings saved successfully</p>
  </AdminLayout>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { adminApi } from '@/api/admin'
import AdminLayout from '@/components/layout/AdminLayout.vue'

const settings = ref({ siteName: 'SSM', tagline: '', metaDescription: '', contactEmail: 'hello@ssmstories.org', whatsappNumber: '+250726268780', youtubeUrl: '', gaId: '', fbPixelId: '', gscVerification: '', enableIndexing: true })
const socialLinks = ref([{ platform: 'instagram', label: 'Instagram', url: 'https://www.instagram.com/nolinda_belle', active: true, placeholder: 'Instagram URL' },{ platform: 'youtube', label: 'YouTube', url: 'https://www.youtube.com/@THESTRUGGLESOFSINGLESMOTHERS', active: true, placeholder: 'YouTube URL' },{ platform: 'whatsapp', label: 'WhatsApp', url: 'https://wa.me/250726268780', active: true, placeholder: 'WhatsApp URL' },{ platform: 'twitter', label: 'X (Twitter)', url: '', active: false, placeholder: 'X URL (coming soon)' }])
const saving = ref(false); const saved = ref(false)

async function fetchSettings() { try { const r = await adminApi.getSettings(); if (r.data) Object.assign(settings.value, r.data) } catch {} }
async function saveSettings() {
  saving.value = true; saved.value = false
  try { await adminApi.updateSettings({ ...settings.value, socialLinks: socialLinks.value }); saved.value = true; setTimeout(() => saved.value = false, 3000) }
  catch { alert('Failed to save') } finally { saving.value = false }
}
onMounted(fetchSettings)
</script>
