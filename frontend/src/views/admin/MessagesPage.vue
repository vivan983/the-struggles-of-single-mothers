<template>
  <AdminLayout>
    <div class="flex items-center justify-between mb-4">
      <div>
        <h1 class="text-2xl font-headings font-bold">Messages Center</h1>
        <p class="text-sm" style="color:var(--text-secondary)">{{ messages.length }} conversations · Support inbox</p>
      </div>
      <div class="flex gap-2">
        <select v-model="filter" class="admin-select" @change="fetchData">
          <option value="">All Messages</option>
          <option value="OPEN">Open</option>
          <option value="RESOLVED">Resolved</option>
          <option value="ARCHIVED">Archived</option>
        </select>
      </div>
    </div>

    <div class="grid grid-cols-1 lg:grid-cols-3 gap-4">
      <!-- ================================================================ -->
      <!-- LEFT: Message List                                                -->
      <!-- ================================================================ -->
      <div class="lg:col-span-1 space-y-2 max-h-[calc(100vh-180px)] overflow-y-auto">
        <div v-for="msg in messages" :key="msg.id"
          class="admin-card p-3 cursor-pointer hover:shadow-md transition-all flex items-start gap-3"
          :class="{ 'border-l-4 border-l-[#1E3A8A] bg-blue-50/30 ring-1 ring-[#1E3A8A]/20': selectedMsg?.id === msg.id, 'border-l-4 border-l-[#F59E0B]': !msg.isRead && selectedMsg?.id !== msg.id }"
          @click="openThread(msg)">
          <div class="w-10 h-10 rounded-full flex items-center justify-center font-bold text-white flex-shrink-0"
            :style="{ background: msg.status === 'RESOLVED' ? '#10B981' : msg.status === 'ARCHIVED' ? '#6B7280' : '#1E3A8A' }">
            {{ msg.fullName?.charAt(0) || '?' }}
          </div>
          <div class="min-w-0 flex-1">
            <div class="flex items-center justify-between gap-2 mb-1">
              <span class="font-semibold text-sm truncate">{{ msg.fullName }}</span>
              <span class="text-xs text-gray-400 flex-shrink-0">{{ formatTime(msg.createdAt) }}</span>
            </div>
            <div class="text-xs font-medium text-gray-700 truncate">{{ msg.subject }}</div>
            <div class="text-xs text-gray-400 truncate mt-0.5">{{ msg.message }}</div>
            <div class="flex items-center gap-2 mt-1.5">
              <span v-if="!msg.isRead" class="text-xs font-bold text-[#F59E0B]">● New</span>
              <span class="text-xs px-1.5 py-0.5 rounded-full font-semibold"
                :class="msg.status === 'RESOLVED' ? 'bg-green-100 text-green-700' : msg.status === 'ARCHIVED' ? 'bg-gray-100 text-gray-500' : 'bg-blue-100 text-blue-700'">
                {{ msg.status }}
              </span>
              <span v-if="msg.repliedAt" class="text-xs text-green-500">✓ Replied</span>
            </div>
          </div>
        </div>
        <div v-if="!messages.length" class="text-center py-12 admin-card" style="color:var(--text-secondary)">
          <div class="text-4xl mb-3">💬</div>No messages yet
        </div>
      </div>

      <!-- ================================================================ -->
      <!-- RIGHT: Conversation Thread                                        -->
      <!-- ================================================================ -->
      <div class="lg:col-span-2">
        <!-- Empty State -->
        <div v-if="!selectedMsg" class="admin-card text-center py-16" style="color:var(--text-secondary)">
          <div class="text-5xl mb-4">📨</div>
          <h3 class="text-lg font-semibold text-gray-900 mb-1">Select a Conversation</h3>
          <p class="text-sm">Click on any message on the left to view and reply</p>
        </div>

        <!-- Thread View -->
        <div v-else class="admin-card flex flex-col h-[calc(100vh-180px)] p-0 overflow-hidden">

          <!-- Thread Header (sticky) -->
          <div class="flex-shrink-0 flex items-center justify-between px-5 py-4 border-b bg-white rounded-t-xl">
            <div class="min-w-0 flex-1">
              <h3 class="font-headings font-bold text-gray-900 truncate">{{ selectedMsg.subject }}</h3>
              <div class="flex items-center gap-2 text-xs text-gray-400 mt-0.5">
                <span class="font-semibold text-gray-600">{{ selectedMsg.fullName }}</span>
                <span>·</span>
                <span>{{ selectedMsg.email }}</span>
                <span>·</span>
                <span>{{ formatDate(selectedMsg.createdAt) }}</span>
              </div>
            </div>
            <div class="flex gap-1 flex-shrink-0">
              <button v-if="selectedMsg.status === 'OPEN'" @click="updateStatus('RESOLVED')" class="text-xs px-2.5 py-1.5 bg-green-100 text-green-700 rounded-lg hover:bg-green-200 font-semibold transition-colors">✓ Resolve</button>
              <button v-if="selectedMsg.status !== 'ARCHIVED'" @click="updateStatus('ARCHIVED')" class="text-xs px-2.5 py-1.5 bg-gray-100 text-gray-600 rounded-lg hover:bg-gray-200 font-semibold transition-colors">📦 Archive</button>
              <button @click="deleteMessage" class="text-xs px-2.5 py-1.5 bg-red-50 text-red-600 rounded-lg hover:bg-red-100 font-semibold transition-colors">🗑 Delete</button>
            </div>
          </div>

          <!-- Original Message (ALWAYS VISIBLE, sticky) -->
          <div class="flex-shrink-0 px-5 py-4 bg-blue-50/50 border-b border-blue-100">
            <div class="flex gap-3">
              <div class="w-9 h-9 rounded-full bg-[#1E3A8A] flex items-center justify-center text-white text-sm font-bold flex-shrink-0">{{ selectedMsg.fullName?.charAt(0) }}</div>
              <div class="flex-1 min-w-0">
                <div class="flex items-center gap-2 mb-1">
                  <span class="text-sm font-semibold text-gray-900">{{ selectedMsg.fullName }}</span>
                  <span class="text-xs text-gray-400">{{ formatTime(selectedMsg.createdAt) }}</span>
                </div>
                <div class="text-sm text-gray-800 whitespace-pre-wrap leading-relaxed">{{ selectedMsg.message }}</div>
              </div>
            </div>
          </div>

          <!-- Replies (scrollable middle) -->
          <div class="flex-1 overflow-y-auto px-5 py-4 space-y-4" v-if="threadReplies.length">
            <div class="text-xs text-gray-400 text-center font-semibold uppercase tracking-wider mb-2">— Conversation —</div>
            <div v-for="reply in threadReplies" :key="reply.id" class="flex gap-3 justify-end">
              <div class="flex-1 max-w-[80%]">
                <div class="bg-[#1E3A8A] text-white rounded-2xl rounded-tr-sm px-4 py-3">
                  <p class="text-xs text-blue-200 mb-1">SSM Support Team</p>
                  <p class="text-sm whitespace-pre-wrap leading-relaxed">{{ reply.replyText }}</p>
                </div>
                <span class="text-xs text-gray-400 mt-1 block text-right">{{ formatTime(reply.repliedAt || reply.createdAt) }}</span>
              </div>
              <div class="w-8 h-8 rounded-full bg-[#F59E0B] flex items-center justify-center text-white text-sm font-bold flex-shrink-0">S</div>
            </div>
          </div>
          <div v-else class="flex-1 flex items-center justify-center text-sm text-gray-400">
            No replies yet — be the first to respond
          </div>

          <!-- Reply Form (always visible at bottom) -->
          <div class="flex-shrink-0 px-5 py-4 border-t bg-gray-50/50 rounded-b-xl">
            <div class="flex items-center text-xs text-gray-400 mb-2">
              <span>Replying to <strong class="text-gray-600">{{ selectedMsg.fullName }}</strong> ({{ selectedMsg.email }})</span>
            </div>
            <div class="flex gap-2">
              <textarea
                ref="replyInput"
                v-model="replyText"
                class="flex-1 px-4 py-3 border border-gray-300 rounded-xl focus:ring-2 focus:ring-[#1E3A8A]/20 focus:border-[#1E3A8A] outline-none bg-white resize-none text-sm transition-colors"
                rows="3"
                placeholder="Type your reply here... This will be emailed to the sender."
                @keydown="handleReplyKeydown"
              ></textarea>
              <button
                @click="sendReply"
                :disabled="!replyText.trim() || sending"
                class="self-end px-6 py-3 bg-[#1E3A8A] text-white font-bold rounded-xl hover:bg-[#1E40AF] disabled:opacity-50 transition-all shadow-lg active:scale-[0.97] flex-shrink-0"
              >
                <span v-if="sending" class="inline-block animate-spin">⏳</span>
                <span v-else>📧 Send Reply</span>
              </button>
            </div>
            <p class="text-xs text-gray-400 mt-1.5">Press <kbd class="px-1 py-0.5 bg-gray-200 rounded text-xs font-mono">Enter</kbd> to send · <kbd class="px-1 py-0.5 bg-gray-200 rounded text-xs font-mono">Shift+Enter</kbd> for new line</p>
          </div>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, nextTick, onMounted } from 'vue'
import { adminApi } from '@/api/admin'
import AdminLayout from '@/components/layout/AdminLayout.vue'

const messages = ref([])
const selectedMsg = ref(null)
const threadReplies = ref([])
const replyText = ref('')
const sending = ref(false)
const filter = ref('')
const replyInput = ref(null)

function formatDate(d) { if (!d) return ''; try { return new Date(d).toLocaleDateString('en-US', { month: 'short', day: 'numeric', year: 'numeric' }) } catch { return d } }
function formatTime(d) { if (!d) return ''; try { return new Date(d).toLocaleDateString('en-US', { month: 'short', day: 'numeric', hour: '2-digit', minute: '2-digit' }) } catch { return d } }

async function fetchData() {
  try {
    const p = {}
    if (filter.value) p.filter = filter.value
    const r = await adminApi.getMessages(p)
    messages.value = r.data.content || r.data || []
    if (!Array.isArray(messages.value)) messages.value = []
  } catch {}
}

async function openThread(msg) {
  selectedMsg.value = msg
  threadReplies.value = []
  replyText.value = ''
  // Focus reply input
  await nextTick()
  replyInput.value?.focus()
  // Mark as read
  if (!msg.isRead) { try { await adminApi.markMessageRead(msg.id); msg.isRead = true } catch {} }
  // Load thread
  try {
    const r = await adminApi.getMessageThread(msg.id)
    const data = r.data?.data || r.data || {}
    threadReplies.value = data.replies || []
  } catch {}
}

function handleReplyKeydown(e) {
  // Enter without Shift = send
  if (e.key === 'Enter' && !e.shiftKey) {
    e.preventDefault()
    sendReply()
  }
}

async function sendReply() {
  if (!replyText.value.trim() || !selectedMsg.value) return
  sending.value = true
  try {
    await adminApi.replyToMessage(selectedMsg.value.id, { replyText: replyText.value.trim() })
    threadReplies.value.push({
      id: Date.now(),
      replyText: replyText.value.trim(),
      repliedAt: new Date().toISOString()
    })
    replyText.value = ''
    selectedMsg.value.status = 'RESOLVED'
    selectedMsg.value.repliedAt = new Date().toISOString()
    await nextTick()
    replyInput.value?.focus()
  } catch { alert('Failed to send reply. Please try again.') }
  finally { sending.value = false }
}

async function updateStatus(status) {
  try {
    await adminApi.updateMessageStatus(selectedMsg.value.id, status)
    selectedMsg.value.status = status
  } catch { alert('Failed to update status') }
}

async function deleteMessage() {
  if (!confirm('Delete this conversation permanently?')) return
  try {
    await adminApi.updateMessageStatus(selectedMsg.value.id, 'ARCHIVED')
    selectedMsg.value = null
    fetchData()
  } catch { alert('Failed') }
}

onMounted(fetchData)
</script>
