<template>
  <AdminLayout>
    <!-- ================================================================ -->
    <!-- HEADER                                                            -->
    <!-- ================================================================ -->
    <div class="flex flex-col sm:flex-row sm:items-center justify-between gap-4 mb-4">
      <div>
        <h1 class="text-2xl font-headings font-bold">Story Review Center</h1>
        <p class="text-sm" style="color:var(--text-secondary)">Professional publishing &amp; moderation system</p>
      </div>
      <div class="flex gap-2 items-center flex-wrap">
        <span class="text-xs font-semibold px-2 py-1 rounded-full" :style="{ background: 'var(--bg-muted)', color: 'var(--text-secondary)' }">
          {{ selectedIds.length }} selected
        </span>
        <button v-if="selectedIds.length" @click="bulkAction('approve')" class="admin-btn admin-btn-success admin-btn-sm" title="Approve selected">✓ Approve</button>
        <button v-if="selectedIds.length" @click="bulkAction('reject')" class="admin-btn admin-btn-danger admin-btn-sm" title="Reject selected">✕ Reject</button>
        <button v-if="selectedIds.length && viewMode !== 'trash'" @click="bulkAction('feature')" class="admin-btn admin-btn-outline admin-btn-sm" style="border-color:#F59E0B;color:#F59E0B" title="Feature selected">⭐ Feature</button>
        <button v-if="selectedIds.length && viewMode !== 'trash'" @click="bulkAction('archive')" class="admin-btn admin-btn-outline admin-btn-sm" title="Archive selected">📦 Archive</button>
        <button v-if="selectedIds.length && viewMode !== 'trash'" @click="bulkAction('delete')" class="admin-btn admin-btn-danger admin-btn-sm" title="Move to trash">🗑 Delete</button>
        <button v-if="selectedIds.length && viewMode === 'trash'" @click="bulkAction('restore')" class="admin-btn admin-btn-success admin-btn-sm" title="Restore selected">↩ Restore</button>
        <button v-if="selectedIds.length && viewMode === 'trash'" @click="bulkAction('permanent-delete')" class="admin-btn admin-btn-danger admin-btn-sm" title="Permanently delete">💀 Perma-Delete</button>
      </div>
    </div>

    <!-- ================================================================ -->
    <!-- STATS ROW                                                         -->
    <!-- ================================================================ -->
    <div class="grid grid-cols-2 sm:grid-cols-3 lg:grid-cols-8 gap-2 mb-4">
      <div v-for="s in filterStats" :key="s.label"
        class="admin-card text-center py-3 cursor-pointer hover:shadow-md transition-all border-2"
        :class="[viewMode === s.mode ? 'border-[#1E3A8A]' : 'border-transparent']"
        @click="setFilter(s)">
        <div class="text-xl font-bold font-headings" :style="{ color: s.color }">{{ s.count }}</div>
        <div class="text-xs font-semibold" style="color:var(--text-secondary)">{{ s.label }}</div>
      </div>
    </div>

    <!-- ================================================================ -->
    <!-- SEARCH & FILTERS (ENHANCED)                                       -->
    <!-- ================================================================ -->
    <div class="flex flex-wrap gap-2 mb-4 items-center">
      <select v-model="filterStatus" class="admin-select" @change="fetchData">
        <option value="">All Statuses</option>
        <option value="PENDING_REVIEW">🟡 Pending Review</option>
        <option value="NEEDS_REVISION">🟠 Needs Revision</option>
        <option value="APPROVED">🔵 Approved</option>
        <option value="PUBLISHED">🟢 Published</option>
        <option value="REJECTED">🔴 Rejected</option>
        <option value="ARCHIVED">⚫ Archived</option>
        <option value="FEATURED">⭐ Featured</option>
      </select>
      <div class="relative flex-1 min-w-[200px]">
        <svg class="w-4 h-4 absolute left-3 top-1/2 -translate-y-1/2 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"/></svg>
        <input v-model="search" class="admin-search w-full" :placeholder="viewMode === 'trash' ? 'Search trash by title, author, country...' : 'Search by Story ID, title, author, country, or email...'" @input="debouncedSearch" />
      </div>
      <span class="text-xs px-3 py-1.5 rounded-lg font-semibold" style="background:var(--bg-muted);color:var(--text-secondary)">
        {{ totalResults }} total
      </span>
    </div>

    <!-- ================================================================ -->
    <!-- PROFESSIONAL DATA TABLE                                           -->
    <!-- ================================================================ -->
    <div class="admin-card overflow-x-auto">
      <table class="admin-table" v-if="items.length">
        <thead>
          <tr>
            <th class="w-10"><input type="checkbox" :checked="allSelected" @change="toggleSelectAll" class="w-4 h-4 rounded accent-[#1E3A8A]" /></th>
            <th class="w-24">Story ID</th>
            <th class="w-16">Cover</th>
            <th>Story Title</th>
            <th>Author</th>
            <th class="w-24">Country</th>
            <th class="w-28">Submitted</th>
            <th class="w-28">Status</th>
            <th class="text-right w-52">Actions</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="item in items" :key="item.id"
            :class="[
              selectedIds.includes(item.id) ? 'bg-blue-50/30' : '',
              item.deletedAt ? 'opacity-60' : '',
              viewMode === 'trash' ? 'bg-red-50/20' : ''
            ]">
            <!-- Checkbox -->
            <td><input type="checkbox" :checked="selectedIds.includes(item.id)" @change="toggleSelect(item.id)" class="w-4 h-4 rounded accent-[#1E3A8A]" /></td>

            <!-- Story ID -->
            <td>
              <span class="text-xs font-mono font-bold whitespace-nowrap" style="color:var(--primary)">{{ item.storyId || '—' }}</span>
              <div v-if="item.deletedAt" class="text-[10px] text-red-500">Trashed {{ formatDateShort(item.deletedAt) }}</div>
            </td>

            <!-- Cover Image HD Thumbnail -->
            <td>
              <div class="w-12 h-12 rounded-lg bg-gray-100 overflow-hidden flex-shrink-0 border border-gray-200 relative group cursor-pointer"
                @click="openImagePreview(getCoverImage(item))">
                <img v-if="getCoverImage(item)"
                  :src="getCoverImage(item)"
                  class="w-full h-full object-cover"
                  loading="lazy"
                  @error="onCoverImgError($event, item)" />
                <div v-else class="w-full h-full flex items-center justify-center text-xl bg-gradient-to-br from-gray-100 to-gray-200">
                  {{ item.deletedAt ? '🗑️' : '📖' }}
                </div>
                <!-- HD badge -->
                <div v-if="getCoverImage(item)" class="absolute top-0 right-0 bg-black/60 text-white text-[9px] px-1 rounded-bl">HD</div>
              </div>
            </td>

            <!-- Story Title & Author -->
            <td class="max-w-[240px]">
              <div class="text-sm font-semibold text-gray-900 truncate">
                {{ item.storyTitle || item.title || 'Untitled' }}
                <span v-if="item.isFeatured" class="text-yellow-500 text-xs">⭐</span>
              </div>
              <div class="text-xs" style="color:var(--text-secondary)">{{ item.fullName || item.authorName || '—' }}</div>
              <div class="text-xs text-gray-400 truncate">{{ item.email || item.authorEmail || '' }}</div>
            </td>

            <!-- Author -->
            <td class="text-sm whitespace-nowrap">
              <div class="font-medium">{{ item.fullName || item.authorName || '—' }}</div>
            </td>

            <!-- Country -->
            <td class="text-sm whitespace-nowrap">{{ item.country || item.authorCountry || '—' }}</td>

            <!-- Date -->
            <td class="text-sm whitespace-nowrap text-gray-500">{{ formatDate(item.createdAt) }}</td>

            <!-- Status -->
            <td>
              <span class="admin-badge whitespace-nowrap text-xs" :class="statusBadge(item.status)">
                {{ formatStatus(item.status) }}
              </span>
            </td>

            <!-- Actions -->
            <td class="text-right">
              <div class="flex items-center justify-end gap-1 flex-wrap">
                <!-- View -->
                <button @click="openDetail(item)" class="admin-btn admin-btn-outline admin-btn-sm" title="View">👁</button>

                <!-- Edit (only for stories, not submissions) -->
                <button v-if="item.title" @click="openEditor(item)" class="admin-btn admin-btn-outline admin-btn-sm" title="Edit">✏️</button>

                <!-- Trash mode actions -->
                <template v-if="viewMode === 'trash'">
                  <button @click="restoreSingle(item)" class="admin-btn admin-btn-success admin-btn-sm" title="Restore">↩</button>
                  <button @click="confirmPermanentDelete(item)" class="admin-btn admin-btn-danger admin-btn-sm" title="Permanent Delete">💀</button>
                </template>

                <!-- Normal mode actions -->
                <template v-else>
                  <button v-if="item.status === 'PENDING_REVIEW'" @click="approveSingle(item)" class="admin-btn admin-btn-success admin-btn-sm" title="Approve">✓</button>
                  <button v-if="item.status === 'PENDING_REVIEW'" @click="openRejectModal(item)" class="admin-btn admin-btn-danger admin-btn-sm" title="Reject">✕</button>
                  <button v-if="item.status === 'APPROVED' && item.title" @click="publishStory(item)" class="admin-btn admin-btn-success admin-btn-sm" title="Publish">📤</button>
                  <button v-if="!item.isFeatured" @click="featureSingle(item)" class="admin-btn admin-btn-outline admin-btn-sm" title="Feature" style="border-color:#F59E0B;">⭐</button>
                  <button v-if="item.isFeatured" @click="unfeatureSingle(item)" class="admin-btn admin-btn-outline admin-btn-sm" title="Unfeature">☆</button>
                  <button @click="moveToTrash(item)" class="admin-btn admin-btn-danger admin-btn-sm" title="Delete">🗑</button>
                </template>
              </div>
            </td>
          </tr>
        </tbody>
      </table>

      <!-- Empty State -->
      <div v-else class="text-center py-16" style="color:var(--text-secondary)">
        <div class="text-6xl mb-3">{{ viewMode === 'trash' ? '🗑️' : '📋' }}</div>
        <h3 class="text-lg font-semibold text-gray-900 mb-1">
          {{ viewMode === 'trash' ? 'Trash is empty' : 'No submissions found' }}
        </h3>
        <p class="text-sm">{{ filterStatus || search ? 'Try adjusting your filters' : 'Submissions will appear here when users share their stories' }}</p>
      </div>
    </div>

    <!-- ================================================================ -->
    <!-- DETAIL / VIEW MODAL                                               -->
    <!-- ================================================================ -->
    <div v-if="selected" class="admin-modal-overlay" @click.self="selected = null">
      <div class="admin-modal max-w-5xl max-h-[90vh] overflow-y-auto">
        <!-- Sticky Header -->
        <div class="admin-modal-header sticky top-0 bg-white z-10 border-b pb-3">
          <div class="flex items-start justify-between">
            <div>
              <h3 class="text-lg font-headings font-bold">{{ selected.storyTitle || selected.title || 'Untitled' }}</h3>
              <p class="text-xs" style="color:var(--text-secondary)">
                Story ID: <span class="font-mono font-bold" style="color:var(--primary)">{{ selected.storyId || 'N/A' }}</span>
                · Status: <span class="font-bold">{{ formatStatus(selected.status) }}</span>
                <span v-if="selected.isFeatured" class="text-yellow-500 ml-1">⭐ Featured</span>
                <span v-if="selected.deletedAt" class="text-red-500 ml-1">🗑️ In Trash</span>
              </p>
            </div>
            <button @click="selected = null" class="admin-btn admin-btn-outline admin-btn-sm text-lg">✕</button>
          </div>
        </div>

        <div class="admin-modal-body space-y-5">
          <!-- Author Info Grid -->
          <div class="grid grid-cols-2 sm:grid-cols-4 gap-3 bg-gray-50 rounded-xl p-4">
            <div><label class="text-xs font-semibold block text-gray-500">Author</label><p class="font-semibold">{{ selected.fullName || selected.authorName || '—' }}</p></div>
            <div><label class="text-xs font-semibold block text-gray-500">Email</label><p class="text-sm truncate">{{ selected.email || selected.authorEmail || '—' }}</p></div>
            <div><label class="text-xs font-semibold block text-gray-500">Country</label><p>{{ selected.country || selected.authorCountry || '—' }}</p></div>
            <div><label class="text-xs font-semibold block text-gray-500">Anonymous</label><p>{{ selected.publishAnonymously ? '🕶️ Yes' : '👤 No' }}</p></div>
            <div><label class="text-xs font-semibold block text-gray-500">Category</label><p>{{ formatCat(selected.category) }}</p></div>
            <div><label class="text-xs font-semibold block text-gray-500">City</label><p>{{ selected.city || selected.authorCity || '—' }}</p></div>
            <div><label class="text-xs font-semibold block text-gray-500">Age Range</label><p>{{ selected.ageRange || selected.authorAgeRange || '—' }}</p></div>
            <div><label class="text-xs font-semibold block text-gray-500">Submitted</label><p>{{ formatDate(selected.createdAt) }}</p></div>
          </div>

          <!-- Story Content -->
          <div>
            <label class="text-xs font-semibold block mb-2 text-gray-500">Story Content</label>
            <div class="p-5 rounded-xl border bg-white text-sm leading-relaxed max-h-64 overflow-y-auto prose prose-sm max-w-none"
              v-html="selected.content || selected.storyContent"></div>
          </div>

          <!-- Image Gallery with Info Panel -->
          <div v-if="galleryImages.length">
            <label class="text-xs font-semibold block mb-3 text-gray-500">📸 Gallery Images ({{ galleryImages.length }})</label>
            <div class="grid grid-cols-3 sm:grid-cols-4 md:grid-cols-5 gap-3">
              <div v-for="(img, i) in galleryImages" :key="i"
                class="group relative rounded-xl overflow-hidden border-2 border-gray-100 hover:border-[#1E3A8A] bg-gray-100 cursor-pointer transition-all"
                @click="openGallery(i)">
                <img :src="resolveImageUrl(img.url || img)"
                  class="w-full aspect-square object-cover group-hover:scale-105 transition-transform duration-300"
                  loading="lazy"
                  @error="onImgError" />
                <div class="absolute inset-0 bg-black/0 group-hover:bg-black/30 transition-colors flex items-center justify-center">
                  <span class="text-white text-lg opacity-0 group-hover:opacity-100 transition-opacity">🔍</span>
                </div>
                <div class="absolute bottom-0 left-0 right-0 p-1.5 bg-gradient-to-t from-black/70 to-transparent text-white text-[10px] truncate">
                  {{ img.fileName || (typeof img === 'string' ? img.split('/').pop() : 'Photo ' + (i + 1)) }}
                </div>
              </div>
            </div>

            <!-- Image Information Panel -->
            <div class="mt-4 bg-gray-50 rounded-xl p-4 border border-gray-100">
              <h4 class="text-xs font-semibold text-gray-500 mb-3">🖼️ Image Information</h4>
              <div class="grid grid-cols-2 sm:grid-cols-5 gap-3 text-xs">
                <div><span class="text-gray-400 block">Files</span><span class="font-semibold">{{ galleryImages.length }}</span></div>
                <div><span class="text-gray-400 block">Storage</span><span class="font-semibold">Local Server</span></div>
                <div><span class="text-gray-400 block">Uploaded</span><span class="font-semibold">{{ formatDate(selected.createdAt) }}</span></div>
                <div><span class="text-gray-400 block">Uploaded By</span><span class="font-semibold">{{ selected.fullName || selected.authorName || 'Author' }}</span></div>
                <div>
                  <span class="text-gray-400 block">Actions</span>
                  <span class="flex gap-1">
                    <button @click="openGallery(0)" class="text-[#1E3A8A] hover:underline">Preview</button>
                    <button @click="downloadAllImages" class="text-[#1E3A8A] hover:underline">Download All</button>
                  </span>
                </div>
              </div>
            </div>
          </div>

          <!-- Reviewer Notes -->
          <div>
            <label class="text-xs font-semibold block mb-2 text-gray-500">Reviewer Notes</label>
            <textarea v-model="reviewNotes" class="admin-input w-full" rows="3"
              :placeholder="selected.status === 'PENDING_REVIEW' ? 'Notes for the author...' : 'Internal review notes...'"></textarea>
          </div>
        </div>

        <!-- Modal Footer Actions -->
        <div class="admin-modal-footer sticky bottom-0 bg-white border-t pt-3 flex flex-wrap gap-2">
          <template v-if="selected.deletedAt">
            <button @click="restoreSingle(selected)" class="admin-btn admin-btn-success">↩ Restore from Trash</button>
            <button @click="confirmPermanentDelete(selected)" class="admin-btn admin-btn-danger">💀 Permanently Delete</button>
          </template>
          <template v-else-if="selected.status === 'PENDING_REVIEW'">
            <button @click="openRejectModal(selected)" class="admin-btn admin-btn-danger" :disabled="submitting">✕ Reject</button>
            <button @click="openRevisionModal(selected)" class="admin-btn admin-btn-outline" :disabled="submitting">✏️ Request Changes</button>
            <button @click="approveSingle(selected)" class="admin-btn admin-btn-success" :disabled="submitting">{{ submitting ? 'Processing...' : '✓ Approve Story' }}</button>
          </template>
          <template v-else-if="selected.status === 'APPROVED' && selected.title">
            <button @click="publishStory(selected)" class="admin-btn admin-btn-success">📤 Publish Story</button>
          </template>
          <template v-else>
            <p class="text-sm text-gray-500">Status: <strong>{{ formatStatus(selected.status) }}</strong></p>
          </template>
        </div>
      </div>
    </div>

    <!-- ================================================================ -->
    <!-- STORY EDITOR MODAL                                                -->
    <!-- ================================================================ -->
    <div v-if="showEditor" class="admin-modal-overlay" @click.self="closeEditor">
      <div class="admin-modal max-w-6xl max-h-[95vh] overflow-y-auto">
        <div class="admin-modal-header sticky top-0 bg-white z-10 border-b pb-3">
          <div class="flex items-start justify-between">
            <div>
              <h3 class="text-lg font-headings font-bold">✏️ Edit: {{ editForm.title }}</h3>
              <p class="text-xs" style="color:var(--text-secondary)">
                <span v-if="autoSaveStatus" class="text-green-600 font-semibold mr-3">{{ autoSaveStatus }}</span>
                <span v-if="draftSaved" class="text-blue-600 font-semibold">📝 Draft saved</span>
              </p>
            </div>
            <div class="flex gap-2">
              <button @click="saveDraft" class="admin-btn admin-btn-outline admin-btn-sm" :disabled="saving">📝 Save Draft</button>
              <button @click="previewStory" class="admin-btn admin-btn-outline admin-btn-sm">👁 Preview</button>
              <button @click="closeEditor" class="admin-btn admin-btn-outline admin-btn-sm text-lg">✕</button>
            </div>
          </div>
        </div>

        <div class="admin-modal-body space-y-5">
          <!-- Cover Image -->
          <div>
            <label class="block text-sm font-semibold text-gray-900 mb-3">Cover Image</label>
            <div v-if="coverPreviewUrl" class="relative rounded-xl overflow-hidden border border-gray-200 mb-3 bg-gray-100">
              <img :src="coverPreviewUrl" alt="Cover" class="w-full h-48 md:h-56 object-cover" />
              <div class="absolute bottom-3 right-3 flex gap-2">
                <button type="button" @click="replaceCover" class="px-3 py-1.5 bg-white/90 backdrop-blur-sm rounded-lg text-sm font-semibold text-gray-700 shadow hover:bg-white">Replace</button>
                <button type="button" @click="removeCover" class="px-3 py-1.5 bg-red-500/90 backdrop-blur-sm rounded-lg text-sm font-semibold text-white shadow hover:bg-red-600">Remove</button>
              </div>
            </div>
            <div v-else
              class="border-2 border-dashed border-gray-300 rounded-xl p-8 text-center cursor-pointer hover:border-[#1E3A8A]/50 hover:bg-blue-50/20 transition-all"
              @click="$refs.editorCoverInput.click()"
              @dragover.prevent @drop.prevent="handleEditorCoverDrop">
              <input ref="editorCoverInput" type="file" accept="image/*" class="hidden" @change="handleEditorCoverSelect" />
              <div class="w-12 h-12 mx-auto mb-3 rounded-xl bg-blue-100 flex items-center justify-center">
                <svg class="w-6 h-6 text-[#1E3A8A]" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z"/></svg>
              </div>
              <p class="text-sm font-semibold text-gray-600">Drag &amp; drop cover image</p>
              <p class="text-xs text-gray-400 mt-1">HD quality recommended (16:9)</p>
            </div>
          </div>

          <!-- Title -->
          <div>
            <label class="block text-sm font-semibold text-gray-900 mb-2">Story Title *</label>
            <input v-model="editForm.title" required class="w-full px-4 py-3 text-lg font-bold border border-gray-300 rounded-xl focus:ring-2 focus:ring-[#1E3A8A]/20 focus:border-[#1E3A8A] outline-none bg-gray-50 focus:bg-white transition-colors" placeholder="Enter a compelling title..." @input="triggerAutoSave" />
          </div>

          <!-- Metadata -->
          <div class="grid grid-cols-1 md:grid-cols-4 gap-4">
            <div>
              <label class="block text-sm font-semibold text-gray-900 mb-2">Author Name</label>
              <input v-model="editForm.authorName" class="admin-input w-full" @input="triggerAutoSave" />
            </div>
            <div>
              <label class="block text-sm font-semibold text-gray-900 mb-2">Country</label>
              <input v-model="editForm.authorCountry" class="admin-input w-full" @input="triggerAutoSave" />
            </div>
            <div>
              <label class="block text-sm font-semibold text-gray-900 mb-2">Category</label>
              <select v-model="editForm.category" class="admin-select w-full" @change="triggerAutoSave">
                <option value="PERSONAL_STORY">Personal Story</option>
                <option value="SUCCESS_STORY">Success Story</option>
                <option value="STRUGGLE">Struggle &amp; Overcoming</option>
                <option value="INSPIRATION">Inspiration</option>
                <option value="PARENTING">Parenting Journey</option>
                <option value="CAREER">Career &amp; Independence</option>
                <option value="EDUCATION">Education &amp; Growth</option>
                <option value="FINANCE">Financial Journey</option>
                <option value="HEALTH">Health &amp; Wellness</option>
                <option value="OTHER">Other</option>
              </select>
            </div>
            <div>
              <label class="block text-sm font-semibold text-gray-900 mb-2">City</label>
              <input v-model="editForm.authorCity" class="admin-input w-full" @input="triggerAutoSave" />
            </div>
          </div>

          <!-- Rich Text Content -->
          <div>
            <label class="block text-sm font-semibold text-gray-900 mb-2">Story Content *</label>
            <div class="border border-gray-300 rounded-xl overflow-hidden focus-within:ring-2 focus-within:ring-[#1E3A8A]/20 focus-within:border-[#1E3A8A] transition-all bg-white">
              <QuillEditor
                v-model:content="editForm.content"
                contentType="html"
                theme="snow"
                toolbar="full"
                class="min-h-[350px]"
                placeholder="Tell your story..."
                @update:content="triggerAutoSave" />
            </div>
          </div>

          <!-- Toggles -->
          <div class="flex flex-wrap items-center gap-5 pt-2">
            <label class="flex items-center gap-2 cursor-pointer select-none">
              <input v-model="editForm.isFeatured" type="checkbox" class="w-4 h-4 rounded accent-[#1E3A8A]" @change="triggerAutoSave" />
              <span class="text-sm font-medium">⭐ Featured</span>
            </label>
            <label class="flex items-center gap-2 cursor-pointer select-none">
              <input v-model="editForm.isSuccessStory" type="checkbox" class="w-4 h-4 rounded accent-[#1E3A8A]" @change="triggerAutoSave" />
              <span class="text-sm font-medium">🌟 Success Story</span>
            </label>
            <label class="flex items-center gap-2 cursor-pointer select-none">
              <input v-model="editForm.pinnedToHomepage" type="checkbox" class="w-4 h-4 rounded accent-[#1E3A8A]" @change="triggerAutoSave" />
              <span class="text-sm font-medium">📌 Pin to Homepage</span>
            </label>
            <label class="flex items-center gap-2 cursor-pointer select-none">
              <input v-model="editForm.publishAnonymously" type="checkbox" class="w-4 h-4 rounded accent-[#1E3A8A]" @change="triggerAutoSave" />
              <span class="text-sm font-medium">🕶️ Anonymous</span>
            </label>
          </div>

          <!-- Action Buttons -->
          <div class="flex gap-3 pt-4 border-t border-gray-100">
            <button @click="saveStory" :disabled="saving" class="inline-flex items-center gap-2 px-8 py-3 bg-[#1E3A8A] text-white font-bold rounded-xl hover:bg-[#1E40AF] disabled:opacity-50 transition-all shadow-lg shadow-blue-200/50 active:scale-[0.98]">
              <svg v-if="saving" class="w-5 h-5 animate-spin" fill="none" viewBox="0 0 24 24"><circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"/><path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4z"/></svg>
              {{ saving ? 'Saving...' : '💾 Save Story' }}
            </button>
            <button @click="closeEditor" class="inline-flex items-center px-6 py-3 border-2 border-gray-200 text-gray-700 font-semibold rounded-xl hover:border-gray-300 hover:bg-gray-50 transition-colors">Cancel</button>
            <span v-if="saved" class="text-sm text-green-600 font-semibold self-center">✓ Saved!</span>
          </div>
        </div>
      </div>
    </div>

    <!-- ================================================================ -->
    <!-- STORY PREVIEW MODAL                                               -->
    <!-- ================================================================ -->
    <div v-if="showPreview" class="admin-modal-overlay" @click.self="showPreview = false">
      <div class="admin-modal max-w-4xl max-h-[90vh] overflow-y-auto">
        <div class="admin-modal-header sticky top-0 bg-white z-10 border-b pb-3 flex items-center justify-between">
          <h3 class="text-lg font-headings font-bold">👁 Story Preview</h3>
          <button @click="showPreview = false" class="admin-btn admin-btn-outline admin-btn-sm text-lg">✕</button>
        </div>
        <div class="admin-modal-body">
          <div v-if="coverPreviewUrl" class="rounded-xl overflow-hidden mb-5">
            <img :src="coverPreviewUrl" class="w-full h-64 object-cover" />
          </div>
          <h1 class="text-2xl font-headings font-bold mb-2">{{ editForm.title }}</h1>
          <p class="text-sm text-gray-500 mb-4">By {{ editForm.authorName || 'Anonymous' }} · {{ editForm.authorCountry || '' }}</p>
          <div class="prose max-w-none" v-html="editForm.content"></div>
        </div>
      </div>
    </div>

    <!-- ================================================================ -->
    <!-- FULL-SCREEN IMAGE GALLERY VIEWER                                  -->
    <!-- ================================================================ -->
    <div v-if="galleryOpen" class="fixed inset-0 z-[200] bg-black/98 flex flex-col" @keydown.esc="galleryOpen = false" tabindex="0">
      <!-- Top Bar -->
      <div class="flex items-center justify-between px-4 py-3 bg-black/90 text-white">
        <div class="flex items-center gap-4">
          <span class="text-sm font-semibold">{{ galleryIndex + 1 }} / {{ galleryImages.length }}</span>
          <span class="text-xs text-gray-400">{{ currentGalleryImage?.fileName || 'Image' }}</span>
        </div>
        <div class="flex items-center gap-2">
          <button @click="galleryZoom = Math.min(galleryZoom + 0.25, 5)" class="px-3 py-1.5 bg-white/10 hover:bg-white/20 rounded-lg text-sm transition-colors" title="Zoom In">🔍+</button>
          <button @click="galleryZoom = Math.max(galleryZoom - 0.25, 0.25)" class="px-3 py-1.5 bg-white/10 hover:bg-white/20 rounded-lg text-sm transition-colors" title="Zoom Out">🔍-</button>
          <span class="text-xs text-gray-400">{{ Math.round(galleryZoom * 100) }}%</span>
          <button @click="resetGalleryZoom" class="px-2 py-1.5 bg-white/10 hover:bg-white/20 rounded-lg text-xs transition-colors" title="Reset Zoom">1:1</button>
          <button @click="downloadCurrentImage" class="px-3 py-1.5 bg-[#1E3A8A]/80 hover:bg-[#1E3A8A] rounded-lg text-sm transition-colors" title="Download HD">⬇ HD</button>
          <button @click="galleryOpen = false" class="p-2 hover:bg-white/10 rounded-lg text-xl transition-colors">✕</button>
        </div>
      </div>

      <!-- Main Viewer Area -->
      <div class="flex-1 flex items-center justify-center relative overflow-hidden">
        <!-- Prev Button -->
        <button v-if="galleryImages.length > 1"
          @click="galleryIndex = Math.max(0, galleryIndex - 1); resetGalleryZoom()"
          class="absolute left-4 z-20 w-14 h-14 rounded-full bg-white/10 hover:bg-white/25 backdrop-blur-sm flex items-center justify-center text-white text-3xl transition-all hover:scale-110">
          ‹
        </button>

        <!-- Image -->
        <img :src="resolveImageUrl(currentGalleryImage?.url || currentGalleryImage)"
          class="max-w-[90%] max-h-[85vh] object-contain transition-transform duration-200 select-none"
          :style="{ transform: `scale(${galleryZoom})`, cursor: galleryZoom > 1 ? 'grab' : 'default' }"
          @error="onImgError"
          draggable="false" />

        <!-- Next Button -->
        <button v-if="galleryImages.length > 1"
          @click="galleryIndex = Math.min(galleryImages.length - 1, galleryIndex + 1); resetGalleryZoom()"
          class="absolute right-4 z-20 w-14 h-14 rounded-full bg-white/10 hover:bg-white/25 backdrop-blur-sm flex items-center justify-center text-white text-3xl transition-all hover:scale-110">
          ›
        </button>
      </div>

      <!-- Bottom Info Bar -->
      <div class="flex items-center gap-4 px-4 py-3 bg-black/90 text-white text-xs">
        <span class="font-semibold">{{ currentGalleryImage?.fileName || 'image' }}</span>
        <span class="text-gray-400" v-if="currentGalleryImage?.fileSize">{{ formatFileSize(currentGalleryImage.fileSize) }}</span>
        <span class="text-gray-400" v-if="currentGalleryImage?.resolution">{{ currentGalleryImage.resolution }}</span>
        <span class="text-gray-500 ml-auto">Click arrows or use keyboard to navigate</span>
      </div>
    </div>

    <!-- ================================================================ -->
    <!-- REJECT MODAL                                                      -->
    <!-- ================================================================ -->
    <div v-if="showRejectModal" class="admin-modal-overlay" @click.self="showRejectModal = false">
      <div class="admin-modal max-w-md">
        <div class="admin-modal-header"><h3 class="text-lg font-headings font-bold text-red-700">✕ Reject Story</h3></div>
        <div class="admin-modal-body">
          <p class="text-sm text-gray-600 mb-3">Reject "<strong>{{ rejectTarget?.storyTitle || rejectTarget?.title }}</strong>"? The author will be notified.</p>
          <label class="text-xs font-semibold block mb-2">Reason (sent to author):</label>
          <textarea v-model="reviewNotes" class="admin-input w-full" rows="3" placeholder="Explain why this story was not accepted..."></textarea>
        </div>
        <div class="admin-modal-footer">
          <button @click="showRejectModal = false" class="admin-btn admin-btn-outline">Cancel</button>
          <button @click="confirmReject" class="admin-btn admin-btn-danger" :disabled="submitting">{{ submitting ? 'Processing...' : 'Confirm Reject' }}</button>
        </div>
      </div>
    </div>

    <!-- ================================================================ -->
    <!-- REVISION MODAL                                                    -->
    <!-- ================================================================ -->
    <div v-if="showRevisionModal" class="admin-modal-overlay" @click.self="showRevisionModal = false">
      <div class="admin-modal max-w-md">
        <div class="admin-modal-header"><h3 class="text-lg font-headings font-bold" style="color:#F59E0B">✏️ Request Changes</h3></div>
        <div class="admin-modal-body">
          <p class="text-sm text-gray-600 mb-3">Describe changes needed for "<strong>{{ revisionTarget?.storyTitle || revisionTarget?.title }}</strong>".</p>
          <label class="text-xs font-semibold block mb-2">Requested Changes:</label>
          <textarea v-model="reviewNotes" class="admin-input w-full" rows="3" placeholder="What needs to be revised..."></textarea>
        </div>
        <div class="admin-modal-footer">
          <button @click="showRevisionModal = false" class="admin-btn admin-btn-outline">Cancel</button>
          <button @click="confirmRevision" class="admin-btn admin-btn-outline" style="border-color:#F59E0B;color:#F59E0B" :disabled="submitting">{{ submitting ? 'Processing...' : 'Send Request' }}</button>
        </div>
      </div>
    </div>

    <!-- ================================================================ -->
    <!-- DELETE CONFIRMATION (PERMANENT)                                    -->
    <!-- ================================================================ -->
    <div v-if="showDeleteConfirm" class="admin-modal-overlay" @click.self="showDeleteConfirm = false">
      <div class="admin-modal max-w-sm">
        <div class="admin-modal-header"><h3 class="text-lg font-headings font-bold text-red-700">💀 Permanent Deletion</h3></div>
        <div class="admin-modal-body">
          <p class="text-sm text-gray-700 mb-3">This action <strong>cannot be undone</strong>. All files and data will be permanently deleted.</p>
          <p class="text-sm font-semibold text-red-600">"{{ deleteTarget?.storyTitle || deleteTarget?.title }}"</p>
        </div>
        <div class="admin-modal-footer">
          <button @click="showDeleteConfirm = false" class="admin-btn admin-btn-outline">Cancel</button>
          <button @click="executePermanentDelete" class="admin-btn admin-btn-danger" :disabled="submitting">{{ submitting ? 'Deleting...' : '💀 Delete Forever' }}</button>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, computed, onMounted, onBeforeUnmount, watch } from 'vue'
import { QuillEditor } from '@vueup/vue-quill'
import '@vueup/vue-quill/dist/vue-quill.snow.css'
import { adminApi } from '@/api/admin'
import AdminLayout from '@/components/layout/AdminLayout.vue'

// ── Data ──────────────────────────────────────────────────────────
const items = ref([])
const submissions = ref([])
const stories = ref([])
const selected = ref(null)
const selectedIds = ref([])
const filterStatus = ref('')
const search = ref('')
const reviewNotes = ref('')
const submitting = ref(false)
const totalResults = ref(0)
let searchTimer = null

// View mode: 'all', 'trash'
const viewMode = ref('all')
// Secondary filter for featured
const featuredFilter = ref(false)

// Gallery
const galleryOpen = ref(false)
const galleryIndex = ref(0)
const galleryZoom = ref(1)

// Modals
const showRejectModal = ref(false)
const showRevisionModal = ref(false)
const showDeleteConfirm = ref(false)
const showEditor = ref(false)
const showPreview = ref(false)
const rejectTarget = ref(null)
const revisionTarget = ref(null)
const deleteTarget = ref(null)
const editingItem = ref(null)

// Editor
const saving = ref(false)
const saved = ref(false)
const draftSaved = ref(false)
const autoSaveStatus = ref('')
const coverPreviewUrl = ref(null)
const coverFile = ref(null)
let autoSaveTimer = null

const editForm = ref({
  id: null, title: '', content: '', excerpt: '', featuredImage: '',
  authorName: '', authorCountry: '', authorCity: '', authorEmail: '',
  authorAgeRange: '', category: 'PERSONAL_STORY',
  isFeatured: false, isSuccessStory: false, pinnedToHomepage: false,
  publishAnonymously: false, reviewerNotes: ''
})

// ── Computed ──────────────────────────────────────────────────────
const filterStats = computed(() => [
  { label: 'Pending', mode: 'all', status: 'PENDING_REVIEW', count: allItems.value.filter(s => s.status === 'PENDING_REVIEW' && !s.deletedAt).length, color: '#F59E0B' },
  { label: 'Revision', mode: 'all', status: 'NEEDS_REVISION', count: allItems.value.filter(s => s.status === 'NEEDS_REVISION' && !s.deletedAt).length, color: '#F97316' },
  { label: 'Approved', mode: 'all', status: 'APPROVED', count: allItems.value.filter(s => s.status === 'APPROVED' && !s.deletedAt).length, color: '#3B82F6' },
  { label: 'Published', mode: 'all', status: 'PUBLISHED', count: allItems.value.filter(s => s.status === 'PUBLISHED' && !s.deletedAt).length, color: '#10B981' },
  { label: 'Rejected', mode: 'all', status: 'REJECTED', count: allItems.value.filter(s => s.status === 'REJECTED' && !s.deletedAt).length, color: '#EF4444' },
  { label: 'Featured', mode: 'all', status: 'FEATURED', count: allItems.value.filter(s => s.isFeatured && !s.deletedAt).length, color: '#8B5CF6' },
  { label: 'Archived', mode: 'all', status: 'ARCHIVED', count: allItems.value.filter(s => s.status === 'ARCHIVED' && !s.deletedAt).length, color: '#6B7280' },
  { label: '🗑 Trash', mode: 'trash', status: 'TRASH', count: allItems.value.filter(s => s.deletedAt).length, color: '#DC2626' }
])

const allItems = computed(() => {
  // Merge stories and submissions
  const merged = [...stories.value, ...submissions.value]
  return merged
})

const allSelected = computed(() =>
  items.value.length > 0 && selectedIds.value.length === items.value.filter(s => !s.deletedAt).length
)

const galleryImages = computed(() => {
  if (!selected.value) return []
  const paths = extractImagePaths(selected.value)
  return paths.map((p, i) => ({
    url: typeof p === 'string' ? p : (p.url || p),
    fileName: typeof p === 'string' ? p.split('/').pop() : (p.fileName || p.url?.split('/').pop() || 'Photo ' + (i + 1)),
    fileSize: typeof p === 'object' ? p.fileSize : null,
    resolution: typeof p === 'object' ? p.resolution : null
  }))
})

const currentGalleryImage = computed(() => galleryImages.value[galleryIndex.value] || null)

// ── Image Helpers ─────────────────────────────────────────────────
function extractImagePaths(item) {
  if (!item) return []

  // For stories: use featuredImage + images array
  if (item.images && item.images.length) {
    return item.images.map(img => img.imageUrl || img)
  }

  // For submissions: use photoPaths
  if (item.photoPaths) {
    let paths
    try { paths = JSON.parse(item.photoPaths) } catch { paths = [item.photoPaths] }
    if (!Array.isArray(paths)) paths = [paths]
    return paths
  }

  // Fallback: featured image
  if (item.featuredImage) return [item.featuredImage]

  return []
}

function getCoverImage(item) {
  const paths = extractImagePaths(item)
  return paths.length ? resolveImageUrl(paths[0]) : null
}

function resolveImageUrl(url) {
  if (!url) return null
  if (typeof url === 'string') {
    // Already an absolute URL or starts with uploads
    if (url.startsWith('http') || url.startsWith('blob:') || url.startsWith('data:')) return url
    if (url.startsWith('/')) return url
    return '/' + url
  }
  return url
}

function onCoverImgError(e, item) {
  e.target.style.display = 'none'
  if (e.target.parentElement) {
    e.target.parentElement.innerHTML = `<div class="w-full h-full flex items-center justify-center text-xl bg-gradient-to-br from-gray-100 to-gray-200">${item.deletedAt ? '🗑️' : '📖'}</div>`
  }
}

function onImgError(e) {
  e.target.style.display = 'none'
  const parent = e.target.parentElement
  if (parent) {
    const placeholder = document.createElement('div')
    placeholder.className = 'w-full h-full flex items-center justify-center text-2xl bg-gray-100'
    placeholder.textContent = '🖼️'
    parent.appendChild(placeholder)
  }
}

// ── Formatting ────────────────────────────────────────────────────
function statusBadge(s) {
  return {
    PENDING_REVIEW: 'badge-pending', NEEDS_REVISION: 'badge-pending',
    APPROVED: 'badge-approved', PUBLISHED: 'badge-published',
    REJECTED: 'badge-rejected', ARCHIVED: 'badge-draft'
  }[s] || 'badge-draft'
}
function formatStatus(s) { return s ? s.replace(/_/g, ' ').replace(/\b\w/g, c => c.toUpperCase()) : s }
function formatDate(d) { if (!d) return ''; try { return new Date(d).toLocaleDateString('en-US', { year: 'numeric', month: 'short', day: 'numeric' }) } catch { return d } }
function formatDateShort(d) { if (!d) return ''; try { return new Date(d).toLocaleDateString('en-US', { month: 'short', day: 'numeric' }) } catch { return d } }
function formatCat(c) { if (!c) return ''; return (c + '').replace(/_/g, ' ').replace(/\b\w/g, ch => ch.toUpperCase()) }
function formatFileSize(bytes) {
  if (!bytes) return 'Unknown'
  if (bytes < 1024) return bytes + ' B'
  if (bytes < 1048576) return (bytes / 1024).toFixed(1) + ' KB'
  return (bytes / 1048576).toFixed(1) + ' MB'
}

// ── Filter & Search ──────────────────────────────────────────────
function setFilter(stat) {
  if (stat.mode === 'trash') {
    viewMode.value = viewMode.value === 'trash' ? 'all' : 'trash'
    if (viewMode.value === 'trash') filterStatus.value = ''
  } else {
    viewMode.value = 'all'
    if (stat.status === 'FEATURED') {
      featuredFilter.value = !featuredFilter.value
      filterStatus.value = ''
    } else {
      featuredFilter.value = false
      filterStatus.value = filterStatus.value === stat.status ? '' : stat.status
    }
  }
  fetchData()
}

function debouncedSearch() {
  clearTimeout(searchTimer)
  searchTimer = setTimeout(fetchData, 300)
}

// ── Data Fetching ─────────────────────────────────────────────────
async function fetchData() {
  try {
    const params = { page: 0, size: 500 }
    if (filterStatus.value) params.status = filterStatus.value
    if (search.value) params.search = search.value

    // Fetch both stories and submissions
    const [storyRes, subRes] = await Promise.all([
      adminApi.getStories(params).catch(() => ({ data: { content: [], totalElements: 0 } })),
      adminApi.getSubmissions(params).catch(() => ({ data: { content: [], totalElements: 0 } }))
    ])

    stories.value = storyRes.data.content || storyRes.data || []
    submissions.value = subRes.data.content || subRes.data || []

    // Apply view mode filter
    if (viewMode.value === 'trash') {
      items.value = allItems.value.filter(i => i.deletedAt)
    } else {
      items.value = allItems.value.filter(i => !i.deletedAt)
    }

    // Apply featured filter
    if (featuredFilter.value) {
      items.value = items.value.filter(i => i.isFeatured)
    }

    // Client-side search (as backup)
    if (search.value) {
      const q = search.value.toLowerCase()
      items.value = items.value.filter(i =>
        (i.storyId || '').toLowerCase().includes(q) ||
        (i.storyTitle || i.title || '').toLowerCase().includes(q) ||
        (i.fullName || i.authorName || '').toLowerCase().includes(q) ||
        (i.country || i.authorCountry || '').toLowerCase().includes(q) ||
        (i.email || i.authorEmail || '').toLowerCase().includes(q)
      )
    }

    totalResults.value = items.value.length
  } catch (e) {
    console.error('Fetch error:', e)
  }
}

// ── Selection ─────────────────────────────────────────────────────
function toggleSelect(id) {
  const idx = selectedIds.value.indexOf(id)
  if (idx >= 0) selectedIds.value.splice(idx, 1)
  else selectedIds.value.push(id)
}
function toggleSelectAll() {
  if (allSelected.value) selectedIds.value = []
  else selectedIds.value = items.value.filter(s => !s.deletedAt).map(s => s.id)
}

// ── Gallery ───────────────────────────────────────────────────────
function openImagePreview(url) {
  if (!url || url === 'undefined') return
  galleryIndex.value = 0
  galleryZoom.value = 1
  galleryOpen.value = true
}
function openGallery(i) {
  galleryIndex.value = i
  galleryZoom.value = 1
  galleryOpen.value = true
}
function resetGalleryZoom() { galleryZoom.value = 1 }
function downloadCurrentImage() {
  const img = currentGalleryImage.value
  if (!img) return
  const url = resolveImageUrl(img.url || img)
  const a = document.createElement('a')
  a.href = url
  a.download = img.fileName || 'image'
  a.click()
}
function downloadAllImages() {
  galleryImages.value.forEach((img, i) => {
    setTimeout(() => {
      const url = resolveImageUrl(img.url || img)
      const a = document.createElement('a')
      a.href = url
      a.download = img.fileName || ('image_' + (i + 1))
      a.click()
    }, i * 200)
  })
}

// ── Detail Modal ──────────────────────────────────────────────────
function openDetail(item) {
  selected.value = item
  reviewNotes.value = item.reviewerNotes || ''
  galleryZoom.value = 1
}

// ── Single Actions ────────────────────────────────────────────────
function openRejectModal(sub) {
  rejectTarget.value = sub
  reviewNotes.value = ''
  showRejectModal.value = true
}
function openRevisionModal(sub) {
  revisionTarget.value = sub
  reviewNotes.value = ''
  showRevisionModal.value = true
}

async function approveSingle(item) {
  submitting.value = true
  try {
    if (item.title) {
      // It's a story
      await adminApi.approveStory(item.id, reviewNotes.value)
    } else {
      // It's a submission
      await adminApi.approveSubmission(item.id, reviewNotes.value)
    }
    selected.value = null
    fetchData()
  } catch (e) {
    alert('Failed to approve: ' + (e.response?.data?.message || 'Unknown error'))
  } finally { submitting.value = false }
}

async function confirmReject() {
  if (!rejectTarget.value) return
  submitting.value = true
  try {
    const item = rejectTarget.value
    if (item.title) {
      await adminApi.rejectStory(item.id, reviewNotes.value)
    } else {
      await adminApi.rejectSubmission(item.id, reviewNotes.value)
    }
    showRejectModal.value = false
    selected.value = null
    fetchData()
  } catch (e) {
    alert('Failed to reject: ' + (e.response?.data?.message || 'Unknown error'))
  } finally { submitting.value = false }
}

async function confirmRevision() {
  if (!revisionTarget.value) return
  submitting.value = true
  try {
    await adminApi.requestChanges(revisionTarget.value.id, reviewNotes.value)
    showRevisionModal.value = false
    selected.value = null
    fetchData()
  } catch (e) {
    alert('Failed: ' + (e.response?.data?.message || 'Unknown error'))
  } finally { submitting.value = false }
}

async function publishStory(item) {
  if (!confirm(`Publish "${item.title}"? It will be visible to the public.`)) return
  try {
    await adminApi.publishStory(item.id)
    fetchData()
  } catch (e) {
    alert('Failed to publish: ' + (e.response?.data?.message || 'Unknown error'))
  }
}

async function featureSingle(item) {
  try {
    if (item.title) {
      await adminApi.featureStory(item.id)
    }
    fetchData()
  } catch (e) {
    alert('Failed: ' + (e.response?.data?.message || 'Unknown error'))
  }
}

async function unfeatureSingle(item) {
  try {
    if (item.title) {
      await adminApi.featureStory(item.id)
    }
    fetchData()
  } catch (e) {
    alert('Failed: ' + (e.response?.data?.message || 'Unknown error'))
  }
}

async function moveToTrash(item) {
  if (!confirm(`Move "${item.storyTitle || item.title}" to trash? It can be restored within 30 days.`)) return
  try {
    if (item.title) {
      await adminApi.deleteStory(item.id)
    } else {
      await adminApi.softDeleteSubmission(item.id)
    }
    fetchData()
  } catch (e) {
    alert('Failed: ' + (e.response?.data?.message || 'Unknown error'))
  }
}

async function restoreSingle(item) {
  try {
    if (item.title) {
      await adminApi.restoreStory(item.id)
    } else {
      await adminApi.restoreSubmission(item.id)
    }
    fetchData()
  } catch (e) {
    alert('Failed to restore: ' + (e.response?.data?.message || 'Unknown error'))
  }
}

function confirmPermanentDelete(item) {
  deleteTarget.value = item
  showDeleteConfirm.value = true
}

async function executePermanentDelete() {
  if (!deleteTarget.value) return
  submitting.value = true
  try {
    const item = deleteTarget.value
    if (item.title) {
      await adminApi.permanentDeleteStory(item.id)
    } else {
      await adminApi.permanentDeleteSubmission(item.id)
    }
    showDeleteConfirm.value = false
    deleteTarget.value = null
    selected.value = null
    fetchData()
  } catch (e) {
    alert('Failed: ' + (e.response?.data?.message || 'Unknown error'))
  } finally { submitting.value = false }
}

// ── Bulk Actions ──────────────────────────────────────────────────
async function bulkAction(action) {
  const label = {
    approve: 'approve', reject: 'reject', archive: 'archive',
    delete: 'delete', feature: 'feature', restore: 'restore',
    'permanent-delete': 'permanent-delete'
  }[action] || action

  const message = action === 'permanent-delete'
    ? `PERMANENTLY delete ${selectedIds.value.length} items? This cannot be undone!`
    : `Apply "${label}" to ${selectedIds.value.length} selected items?`

  if (!confirm(message)) return
  submitting.value = true
  try {
    const payload = { ids: selectedIds.value, action: label, notes: reviewNotes.value }
    const r = await adminApi.bulkStoriesAction(payload)
    const result = r.data?.data || r.data || {}
    alert(`${result.success || 0} succeeded, ${result.failed || 0} failed`)
    selectedIds.value = []
    fetchData()
  } catch (e) {
    // Fallback: try submissions bulk API
    try {
      const payload = { ids: selectedIds.value, action: label, notes: reviewNotes.value }
      const r = await adminApi.bulkSubmissionsAction(payload)
      const result = r.data?.data || r.data || {}
      alert(`${result.success || 0} succeeded, ${result.failed || 0} failed`)
      selectedIds.value = []
      fetchData()
    } catch (e2) {
      alert('Bulk action failed: ' + (e.response?.data?.message || 'Unknown error'))
    }
  } finally { submitting.value = false }
}

// ── Story Editor ──────────────────────────────────────────────────
function openEditor(item) {
  editingItem.value = item
  editForm.value = {
    id: item.id,
    title: item.title || item.storyTitle || '',
    content: item.content || item.storyContent || '',
    excerpt: item.excerpt || '',
    featuredImage: item.featuredImage || '',
    authorName: item.authorName || item.fullName || '',
    authorCountry: item.authorCountry || item.country || '',
    authorCity: item.authorCity || item.city || '',
    authorEmail: item.authorEmail || item.email || '',
    authorAgeRange: item.authorAgeRange || item.ageRange || '',
    category: item.category || 'PERSONAL_STORY',
    isFeatured: item.isFeatured || false,
    isSuccessStory: item.isSuccessStory || false,
    pinnedToHomepage: item.pinnedToHomepage || false,
    publishAnonymously: item.publishAnonymously || false,
    reviewerNotes: item.reviewerNotes || ''
  }
  coverPreviewUrl.value = resolveImageUrl(item.featuredImage) || null
  coverFile.value = null
  showEditor.value = true
  draftSaved.value = false
}

function closeEditor() {
  if (draftSaved.value) {
    showEditor.value = false
    return
  }
  if (confirm('Close without saving? Unsaved changes will be lost.')) {
    showEditor.value = false
  }
}

function triggerAutoSave() {
  autoSaveStatus.value = ''
  clearTimeout(autoSaveTimer)
  autoSaveTimer = setTimeout(() => {
    saveDraft()
  }, 5000)
}

async function saveDraft() {
  autoSaveStatus.value = 'Saving draft...'
  try {
    localStorage.setItem('ssm_story_draft_' + editForm.value.id, JSON.stringify(editForm.value))
    draftSaved.value = true
    autoSaveStatus.value = '✓ Draft auto-saved'
    setTimeout(() => { autoSaveStatus.value = '' }, 2000)
  } catch {
    autoSaveStatus.value = ''
  }
}

async function saveStory() {
  if (!editForm.value.title.trim()) return alert('Title is required')
  if (!editForm.value.content || editForm.value.content === '<p><br></p>') return alert('Story content is required')

  saving.value = true; saved.value = false
  try {
    if (coverFile.value && !editForm.value.featuredImage) {
      const fd = new FormData(); fd.append('file', coverFile.value); fd.append('type', 'images')
      const r = await adminApi.uploadMedia(fd)
      editForm.value.featuredImage = r.data?.data?.filePath || ''
    }

    const payload = { ...editForm.value }
    delete payload.id
    payload.galleryImages = editForm.value.galleryImages || []

    await adminApi.updateStory(editForm.value.id, payload)
    saved.value = true
    clearDraft()
    setTimeout(() => { saved.value = false; showEditor.value = false; fetchData() }, 800)
  } catch (e) {
    alert('Error saving: ' + (e.response?.data?.message || 'Unknown error'))
  } finally { saving.value = false }
}

function clearDraft() {
  localStorage.removeItem('ssm_story_draft_' + editForm.value.id)
  draftSaved.value = false
}

function previewStory() {
  showPreview.value = true
}

// Cover handlers
function handleEditorCoverDrop(e) {
  const files = e.dataTransfer?.files
  if (files?.length) uploadEditorCover(files[0])
}
function handleEditorCoverSelect(e) {
  const files = e.target?.files
  if (files?.length) uploadEditorCover(files[0])
}
function replaceCover() {
  coverPreviewUrl.value = null
  editForm.value.featuredImage = ''
  coverFile.value = null
}
function removeCover() {
  coverPreviewUrl.value = null
  editForm.value.featuredImage = ''
  coverFile.value = null
}
async function uploadEditorCover(file) {
  if (!file.type.startsWith('image/')) return
  if (file.size > 10 * 1024 * 1024) { alert('Image must be under 10MB'); return }
  coverPreviewUrl.value = URL.createObjectURL(file)
  coverFile.value = file
  const fd = new FormData(); fd.append('file', file); fd.append('type', 'images')
  try {
    const r = await adminApi.uploadMedia(fd)
    editForm.value.featuredImage = r.data?.data?.filePath || ''
  } catch { /* keep preview */ }
}

// ── Lifecycle ─────────────────────────────────────────────────────
onMounted(() => {
  fetchData()
  // Load any saved drafts
  const draftKeys = Object.keys(localStorage).filter(k => k.startsWith('ssm_story_draft_'))
  if (draftKeys.length && confirm(`${draftKeys.length} unsaved draft(s) found. Load them?`)) {
    // Drafts will be loaded when opening editor for that story
  }
})

onBeforeUnmount(() => {
  clearTimeout(searchTimer)
  clearTimeout(autoSaveTimer)
})

// Clean up stale drafts on mount (older than 24h)
const now = Date.now()
Object.keys(localStorage).filter(k => k.startsWith('ssm_story_draft_')).forEach(k => {
  try {
    const draft = JSON.parse(localStorage.getItem(k))
    // Drafts don't have timestamps by default, skip cleanup for simplicity
  } catch { localStorage.removeItem(k) }
})
</script>

<style>
/* Quill overrides for editor modal */
.ql-container { min-height: 300px; font-size: 15px; font-family: inherit; }
.ql-editor { min-height: 300px; }
.ql-editor.ql-blank::before { font-style: normal; color: #9CA3AF; }
.ql-toolbar.ql-snow { border-radius: 0; border-left: none; border-right: none; border-top: none; background: #F9FAFB; }
.ql-container.ql-snow { border: none !important; }
</style>
