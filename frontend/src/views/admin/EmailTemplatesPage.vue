<template>
  <AdminLayout>
    <div class="flex items-center justify-between mb-6">
      <div>
        <h1 class="text-2xl font-headings font-bold">Email Templates</h1>
        <p class="text-sm" style="color:var(--text-secondary)">Customize notification emails sent to story authors</p>
      </div>
    </div>

    <div class="grid grid-cols-1 lg:grid-cols-2 gap-6">
      <div v-for="tpl in templates" :key="tpl.id" class="admin-card">
        <div class="flex items-center justify-between mb-4">
          <div>
            <h3 class="font-headings font-bold text-gray-900">{{ tpl.name }}</h3>
            <p class="text-xs" style="color:var(--text-secondary)">{{ tpl.description }}</p>
          </div>
          <span class="text-xs font-mono px-2 py-1 rounded bg-gray-100">{{ tpl.templateKey }}</span>
        </div>

        <div class="space-y-3">
          <div>
            <label class="text-xs font-semibold block mb-1">Subject Line</label>
            <input v-model="tpl.subject" class="admin-input w-full text-sm" />
          </div>
          <div>
            <label class="text-xs font-semibold block mb-1">HTML Body</label>
            <textarea v-model="tpl.body" class="admin-input w-full text-xs font-mono" rows="8"></textarea>
          </div>
          <div class="flex gap-2">
            <button @click="saveTemplate(tpl)" :disabled="saving === tpl.id" class="admin-btn admin-btn-primary admin-btn-sm">
              {{ saving === tpl.id ? 'Saving...' : 'Save Template' }}
            </button>
            <button @click="previewTemplate(tpl)" class="admin-btn admin-btn-outline admin-btn-sm">Preview</button>
          </div>
        </div>
        <p v-if="saveMsg[tpl.id]" class="text-xs mt-2" :class="saveMsg[tpl.id] === 'Saved!' ? 'text-green-600' : 'text-red-500'">{{ saveMsg[tpl.id] }}</p>
      </div>
    </div>

    <!-- Preview Modal -->
    <div v-if="preview" class="admin-modal-overlay" @click.self="preview = null">
      <div class="admin-modal max-w-2xl">
        <div class="admin-modal-header">
          <h3 class="text-lg font-headings font-bold">Template Preview</h3>
          <button @click="preview = null" class="admin-btn admin-btn-outline admin-btn-sm">✕</button>
        </div>
        <div class="admin-modal-body">
          <div class="mb-3">
            <span class="text-xs font-semibold" style="color:var(--text-secondary)">Subject:</span>
            <p class="text-sm font-bold">{{ preview.subject }}</p>
          </div>
          <div class="border rounded-lg p-4 bg-white" v-html="preview.body"></div>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { adminApi } from '@/api/admin'
import AdminLayout from '@/components/layout/AdminLayout.vue'

const templates = ref([])
const saving = ref(null)
const saveMsg = ref({})
const preview = ref(null)

async function fetchTemplates() {
  try {
    const r = await adminApi.getEmailTemplates()
    templates.value = r.data.data || r.data || []
  } catch {}
}

async function saveTemplate(tpl) {
  saving.value = tpl.id
  saveMsg.value[tpl.id] = ''
  try {
    await adminApi.updateEmailTemplate(tpl.id, { subject: tpl.subject, body: tpl.body })
    saveMsg.value[tpl.id] = 'Saved!'
    setTimeout(() => { saveMsg.value[tpl.id] = '' }, 2000)
  } catch {
    saveMsg.value[tpl.id] = 'Failed to save'
  } finally {
    saving.value = null
  }
}

function previewTemplate(tpl) {
  // Replace placeholders with sample data
  const body = tpl.body
    .replace(/{authorName}/g, 'Jane Doe')
    .replace(/{storyTitle}/g, 'My Journey as a Single Mother')
    .replace(/{storyId}/g, 'SSM-2026-0042')
    .replace(/{reviewerNotes}/g, 'Please add more detail about how you overcame your challenges.')
    .replace(/{storyUrl}/g, 'https://ssmstories.org/stories/my-journey')
  preview.value = { subject: tpl.subject, body }
}

onMounted(fetchTemplates)
</script>