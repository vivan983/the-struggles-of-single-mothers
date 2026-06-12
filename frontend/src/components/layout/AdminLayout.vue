<template>
  <div class="admin-root" :class="{ dark: isDark }">
    <!-- Sidebar -->
    <aside class="admin-sidebar" :class="{ open: sidebarOpen }">
      <div class="sidebar-header">
        <router-link to="/admin" class="sidebar-logo">
          <img src="@/assets/images/logo-white.svg" alt="SSM Admin" class="h-8 w-auto" />
        </router-link>
        <button class="sidebar-toggle" @click.stop="sidebarOpen = !sidebarOpen" aria-label="Toggle sidebar">
          <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6h16M4 12h16M4 18h16"/></svg>
        </button>
      </div>

      <nav class="sidebar-nav">
        <!-- Dashboard -->
        <router-link to="/admin" class="nav-item" exact-active-class="active">
          <svg class="nav-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 12l2-2m0 0l7-7 7 7M5 10v10a1 1 0 001 1h3m10-11l2 2m-2-2v10a1 1 0 01-1 1h-3m-6 0a1 1 0 001-1v-4a1 1 0 011-1h2a1 1 0 011 1v4a1 1 0 001 1m-6 0h6"/></svg>
          <span class="nav-label">Dashboard</span>
        </router-link>

        <!-- Content Management -->
        <div class="nav-section">Content</div>

        <router-link to="/admin/submissions" class="nav-item" active-class="active">
          <svg class="nav-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2m-6 9l2 2 4-4"/></svg>
          <span class="nav-label">Review Center</span>
          <span v-if="pendingCount" class="nav-badge">{{ pendingCount }}</span>
        </router-link>

        <router-link to="/admin/stories" class="nav-item" active-class="active">
          <svg class="nav-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 20H5a2 2 0 01-2-2V6a2 2 0 012-2h10a2 2 0 012 2v1m2 13a2 2 0 01-2-2V7m2 13a2 2 0 002-2V9a2 2 0 00-2-2h-2m-4-3H9M7 16h6M7 8h6v4H7V8z"/></svg>
          <span class="nav-label">Stories</span>
        </router-link>

        <router-link to="/admin/podcast" class="nav-item" active-class="active">
          <svg class="nav-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15.536 8.464a5 5 0 010 7.072m2.828-9.9a9 9 0 010 12.728M5.586 15H4a1 1 0 01-1-1v-4a1 1 0 011-1h1.586l4.707-4.707C10.923 3.663 12 4.109 12 5v14c0 .891-1.077 1.337-1.707.707L5.586 15z"/></svg>
          <span class="nav-label">Podcast</span>
        </router-link>

        <!-- Communication -->
        <div class="nav-section">Communication</div>

        <router-link to="/admin/messages" class="nav-item" active-class="active">
          <svg class="nav-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"/></svg>
          <span class="nav-label">Messages</span>
          <span v-if="unreadCount" class="nav-badge nav-badge-red">{{ unreadCount }}</span>
        </router-link>

        <router-link to="/admin/newsletter" class="nav-item" active-class="active">
          <svg class="nav-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 3.055A9.001 9.001 0 1020.945 13H11V3.055z"/><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M20.488 9H15V3.512A9.025 9.025 0 0120.488 9z"/></svg>
          <span class="nav-label">Newsletter</span>
        </router-link>

        <!-- Assets -->
        <div class="nav-section">Assets</div>

        <router-link to="/admin/media" class="nav-item" active-class="active">
          <svg class="nav-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z"/></svg>
          <span class="nav-label">Media Library</span>
        </router-link>

        <router-link to="/admin/advertisements" class="nav-item" active-class="active">
          <svg class="nav-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5.882V19.24a1.76 1.76 0 01-3.417.592l-2.147-6.15M18 13a3 3 0 100-6M5.436 13.683A4.001 4.001 0 017 6h1.832c4.1 0 7.625-1.234 9.168-3v14c-1.543-1.766-5.067-3-9.168-3H7a3.988 3.988 0 01-1.564-.317z"/></svg>
          <span class="nav-label">Advertisements</span>
        </router-link>

        <!-- Administration (Super Admin only) -->
        <div v-if="isSuperAdmin" class="nav-section">Administration</div>

        <router-link v-if="isSuperAdmin" to="/admin/users" class="nav-item" active-class="active">
          <svg class="nav-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4.354a4 4 0 110 5.292M15 21H3v-1a6 6 0 0112 0v1zm0 0h6v-1a6 6 0 00-9-5.197M13 7a4 4 0 11-8 0 4 4 0 018 0z"/></svg>
          <span class="nav-label">Users</span>
        </router-link>

        <router-link v-if="isSuperAdmin" to="/admin/audit" class="nav-item" active-class="active">
          <svg class="nav-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2m-3 7h3m-3 4h3m-6-4h.01M9 16h.01"/></svg>
          <span class="nav-label">Audit Logs</span>
        </router-link>

        <!-- Settings -->
        <div class="nav-section">System</div>

        <router-link to="/admin/settings" class="nav-item" active-class="active">
          <svg class="nav-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10.325 4.317c.426-1.756 2.924-1.756 3.35 0a1.724 1.724 0 002.573 1.066c1.543-.94 3.31.826 2.37 2.37a1.724 1.724 0 001.066 2.573c1.756.426 1.756 2.924 0 3.35a1.724 1.724 0 00-1.066 2.573c.94 1.543-.826 3.31-2.37 2.37a1.724 1.724 0 00-2.573 1.066c-.426 1.756-2.924 1.756-3.35 0a1.724 1.724 0 00-2.573-1.066c-1.543.94-3.31-.826-2.37-2.37a1.724 1.724 0 00-1.066-2.573c-1.756-.426-1.756-2.924 0-3.35a1.724 1.724 0 001.066-2.573c-.94-1.543.826-3.31 2.37-2.37.996.608 2.296.07 2.572-1.065z"/><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"/></svg>
          <span class="nav-label">Settings</span>
        </router-link>
      </nav>

      <!-- Sidebar footer -->
      <div class="sidebar-footer">
        <div class="sidebar-user">
          <div class="user-avatar">{{ user?.name?.charAt(0) || 'A' }}</div>
          <div class="user-info">
            <div class="user-name">{{ user?.name || 'Admin' }}</div>
            <div class="user-role">{{ user?.role || '—' }}</div>
          </div>
        </div>
        <div class="sidebar-actions">
          <button @click="toggleDark" class="sidebar-action-btn" :title="isDark ? 'Light mode' : 'Dark mode'">
            <svg v-if="isDark" class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 3v1m0 16v1m9-9h-1M4 12H3m15.364 6.364l-.707-.707M6.343 6.343l-.707-.707m12.728 0l-.707.707M6.343 17.657l-.707.707M16 12a4 4 0 11-8 0 4 4 0 018 0z"/></svg>
            <svg v-else class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M20.354 15.354A9 9 0 018.646 3.646 9.003 9.003 0 0012 21a9.003 9.003 0 008.354-5.646z"/></svg>
          </button>
          <router-link to="/" class="sidebar-action-btn" title="View website">
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10 6H6a2 2 0 00-2 2v10a2 2 0 002 2h10a2 2 0 002-2v-4M14 4h6m0 0v6m0-6L10 14"/></svg>
          </router-link>
          <button @click="handleLogout" class="sidebar-action-btn text-red-400 hover:text-red-300" title="Logout">
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 16l4-4m0 0l-4-4m4 4H7m6 4v1a3 3 0 01-3 3H6a3 3 0 01-3-3V7a3 3 0 013-3h4a3 3 0 013 3v1"/></svg>
          </button>
        </div>
      </div>
    </aside>

    <!-- Mobile backdrop (click to close sidebar) -->
    <div v-if="sidebarOpen" class="sidebar-backdrop" @click="sidebarOpen = false" />

    <!-- Main Content Area -->
    <div class="admin-main" :class="{ 'sidebar-open': sidebarOpen }" @click="closeSidebarOnMobile">
      <header class="admin-topbar">
        <button class="topbar-hamburger" @click.stop="sidebarOpen = !sidebarOpen" aria-label="Toggle menu" style="display:none;background:none;border:none;cursor:pointer;padding:6px;border-radius:6px;color:var(--text)">
          <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6h16M4 12h16M4 18h16"/></svg>
        </button>
        <h1 class="topbar-title">{{ pageTitle }}</h1>
        <div class="topbar-actions">
          <span class="text-sm" style="color:var(--text-secondary)">{{ formattedDate }}</span>
        </div>
      </header>
      <main class="admin-content">
        <slot />
      </main>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, provide, watch } from 'vue'
import { useRoute } from 'vue-router'
import { useAuthStore } from '@/stores/auth'
import { adminApi } from '@/api/admin'

const route = useRoute()
const auth = useAuthStore()
const user = computed(() => auth.user)
const isSuperAdmin = computed(() => user.value?.role === 'SUPER_ADMIN')
const sidebarOpen = ref(window.innerWidth >= 1025) // Desktop: open by default, Mobile: closed
const isDark = ref(localStorage.getItem('admin-dark') === 'true')
const pendingCount = ref(0)
const unreadCount = ref(0)

const pageTitle = computed(() => route.meta?.title || 'Dashboard')
const formattedDate = computed(() => new Date().toLocaleDateString('en-US', { weekday: 'long', year: 'numeric', month: 'long', day: 'numeric' }))

function toggleDark() {
  isDark.value = !isDark.value
  localStorage.setItem('admin-dark', isDark.value)
}

function handleLogout() {
  auth.logout()
}

async function fetchCounts() {
  try {
    const r = await adminApi.getStats()
    const s = r.data.data || r.data || {}
    pendingCount.value = s.pendingSubmissions || 0
    unreadCount.value = s.unreadMessages || 0
  } catch {}
}

function closeSidebarOnMobile() {
  // Close sidebar when tapping content area on mobile/tablet
  if (window.innerWidth < 1025 && sidebarOpen.value) {
    sidebarOpen.value = false
  }
}

// Auto-close sidebar on route change (mobile/tablet only)
watch(() => route.path, () => {
  if (window.innerWidth < 1025) sidebarOpen.value = false
})

// Handle window resize — open sidebar on desktop, close on mobile
onMounted(() => {
  fetchCounts()
  window.addEventListener('resize', () => {
    if (window.innerWidth >= 1025) {
      sidebarOpen.value = true
    } else {
      sidebarOpen.value = false
    }
  })
})

provide('isDark', isDark)
provide('pendingCount', pendingCount)
</script>

<style>
/* ========== CSS VARIABLES ========== */
.admin-root {
  --bg: #F1F5F9; --surface: #FFFFFF; --border: #E2E8F0;
  --text: #1E293B; --text-secondary: #64748B;
  --sidebar-bg: #0F172A; --sidebar-text: #CBD5E1; --sidebar-active: #1E3A8A;
  --primary: #1E3A8A; --primary-light: #DBEAFE;
  --danger: #EF4444; --success: #10B981; --warning: #F59E0B;
  display: flex; min-height: 100vh; background: var(--bg); color: var(--text);
  font-family: 'Open Sans', sans-serif;
}
.admin-root.dark {
  --bg: #0F172A; --surface: #1E293B; --border: #334155;
  --text: #F1F5F9; --text-secondary: #94A3B8;
}

/* Mobile backdrop */
.sidebar-backdrop { display: none; }

/* ========== SIDEBAR ========== */
.admin-sidebar {
  width: 260px; min-height: 100vh; background: var(--sidebar-bg); color: var(--sidebar-text);
  position: fixed; left: 0; top: 0; bottom: 0; z-index: 40;
  display: flex; flex-direction: column; transition: transform 0.3s;
  overflow-y: auto;
}
.admin-sidebar.open { /* Desktop: always visible. Mobile: shown via media query */ }
.sidebar-header { display: flex; align-items: center; justify-content: space-between; padding: 1.25rem; border-bottom: 1px solid rgba(255,255,255,0.08); }
.sidebar-toggle { display: none; background: none; border: none; color: inherit; cursor: pointer; padding: 4px; border-radius: 6px; }
.sidebar-toggle:hover { background: rgba(255,255,255,0.1); }
.sidebar-nav { flex: 1; padding: 1rem 0.75rem; overflow-y: auto; }

.nav-section { padding: 0.75rem 0.75rem 0.25rem; font-size: 0.675rem; font-weight: 700; text-transform: uppercase; letter-spacing: 0.1em; color: rgba(255,255,255,0.3); }

.nav-item {
  display: flex; align-items: center; gap: 0.75rem; padding: 0.625rem 0.75rem; margin-bottom: 2px;
  border-radius: 0.5rem; color: inherit; text-decoration: none; font-size: 0.875rem; font-weight: 500;
  transition: all 0.15s; position: relative;
}
.nav-item:hover { background: rgba(255,255,255,0.08); color: #fff; }
.nav-item.active { background: var(--sidebar-active); color: #fff; }
.nav-icon { width: 1.25rem; height: 1.25rem; flex-shrink: 0; }
.nav-label { white-space: nowrap; }
.nav-badge { margin-left: auto; background: var(--warning); color: #000; font-size: 0.675rem; font-weight: 700; padding: 0.125rem 0.5rem; border-radius: 999px; }
.nav-badge-red { background: var(--danger); color: #fff; }

.sidebar-footer { border-top: 1px solid rgba(255,255,255,0.08); padding: 0.75rem; }
.sidebar-user { display: flex; align-items: center; gap: 0.625rem; margin-bottom: 0.5rem; }
.user-avatar { width: 2rem; height: 2rem; border-radius: 0.5rem; background: var(--sidebar-active); display: flex; align-items: center; justify-content: center; font-weight: 700; font-size: 0.875rem; color: #fff; }
.user-info { flex: 1; min-width: 0; }
.user-name { font-size: 0.8125rem; font-weight: 600; color: #fff; white-space: nowrap; overflow: hidden; text-overflow: ellipsis; }
.user-role { font-size: 0.6875rem; color: rgba(255,255,255,0.5); }
.sidebar-actions { display: flex; gap: 0.25rem; }
.sidebar-action-btn { display: flex; align-items: center; justify-content: center; width: 2rem; height: 2rem; border-radius: 0.5rem; border: none; background: none; color: rgba(255,255,255,0.5); cursor: pointer; transition: all 0.15s; }
.sidebar-action-btn:hover { background: rgba(255,255,255,0.1); color: #fff; }

/* ========== MAIN CONTENT ========== */
.admin-main { flex: 1; margin-left: 0; min-height: 100vh; transition: margin-left 0.3s; display: flex; flex-direction: column; }
@media (min-width: 1025px) { .admin-main { margin-left: 260px; } }
.admin-topbar { padding: 1rem 2rem; background: var(--surface); border-bottom: 1px solid var(--border); display: flex; align-items: center; justify-content: space-between; position: sticky; top: 0; z-index: 30; }
.topbar-title { font-family: 'Poppins', sans-serif; font-size: 1.25rem; font-weight: 700; margin: 0; }
.admin-content { padding: 1.5rem 2rem; flex: 1; }

/* ========== RESPONSIVE — TABLET + MOBILE ========== */
@media (max-width: 1024px) {
  /* Sidebar overlay drawer */
  .admin-sidebar {
    transform: translateX(-100%);
    box-shadow: none;
  }
  .admin-sidebar.open {
    transform: translateX(0);
  }
  /* Show backdrop when sidebar is open */
  .sidebar-backdrop {
    display: block;
    position: fixed; inset: 0; background: rgba(0,0,0,0.5); z-index: 39;
  }
  /* Show hamburger toggle */
  .sidebar-toggle { display: flex !important; }
  .sidebar-header { padding: 1rem; }
  /* Main content always full width on mobile */
  .admin-main { margin-left: 0 !important; }
  .admin-main.expanded { margin-left: 0 !important; }
  /* Compact topbar with hamburger */
  .topbar-hamburger { display: flex !important; }
  .admin-topbar { padding: 0.75rem 1rem; gap: 0.75rem; }
  .topbar-title { font-size: 1.1rem; }
  .admin-content { padding: 1rem; }
  /* Tables: keep scrollable, shrink text */
  .admin-table th, .admin-table td { padding: 0.5rem 0.625rem; font-size: 0.75rem; white-space: nowrap; }
  /* Cards stack single column */
  .admin-card { padding: 1rem; }
  /* Modals full-screen on mobile */
  .admin-modal { max-width: 100% !important; max-height: 100vh !important; border-radius: 0 !important; margin: 0 !important; }
  .admin-modal-overlay { padding: 0 !important; align-items: stretch !important; }
  .admin-modal-body { padding: 1rem !important; max-height: calc(100vh - 130px); overflow-y: auto; }
  /* Grid forced to 1 column on small phones */
  @media (max-width: 640px) {
    .admin-root .grid { grid-template-columns: 1fr !important; }
    .topbar-title { display: none; }
    .admin-search { max-width: 100% !important; }
  }
}

/* Desktop: sidebar always visible unless toggled */
@media (min-width: 1025px) {
  .topbar-hamburger { display: none !important; }
}

/* ========== SHARED ADMIN STYLES ========== */
.admin-card { background: var(--surface); border: 1px solid var(--border); border-radius: 1rem; padding: 1.5rem; box-shadow: 0 1px 3px rgba(0,0,0,0.04); }
.admin-table { width: 100%; border-collapse: collapse; }
.admin-table th { text-align: left; padding: 0.75rem 1rem; font-size: 0.75rem; font-weight: 600; text-transform: uppercase; letter-spacing: 0.05em; color: var(--text-secondary); border-bottom: 2px solid var(--border); }
.admin-table td { padding: 0.75rem 1rem; font-size: 0.875rem; border-bottom: 1px solid var(--border); }
.admin-table tr:hover td { background: rgba(0,0,0,0.02); }
.admin-btn {
  display: inline-flex; align-items: center; gap: 0.5rem; padding: 0.5rem 1rem;
  border-radius: 0.5rem; font-size: 0.8125rem; font-weight: 600; cursor: pointer;
  border: 1px solid transparent; transition: all 0.15s; text-decoration: none;
}
.admin-btn-primary { background: var(--primary); color: #fff; }
.admin-btn-primary:hover { filter: brightness(1.1); }
.admin-btn-outline { border-color: var(--border); color: var(--text); background: transparent; }
.admin-btn-outline:hover { background: var(--bg); }
.admin-btn-success { background: var(--success); color: #fff; }
.admin-btn-danger { background: var(--danger); color: #fff; }
.admin-btn-sm { padding: 0.25rem 0.625rem; font-size: 0.75rem; }
.admin-badge {
  display: inline-flex; align-items: center; padding: 0.125rem 0.5rem;
  border-radius: 999px; font-size: 0.675rem; font-weight: 700; text-transform: uppercase; letter-spacing: 0.05em;
}
.badge-pending { background: #FEF3C7; color: #92400E; }
.badge-approved { background: #D1FAE5; color: #065F46; }
.badge-rejected { background: #FEE2E2; color: #991B1B; }
.badge-published { background: #DBEAFE; color: #1E40AF; }
.badge-draft { background: #F1F5F9; color: #475569; }
.admin-search {
  padding: 0.5rem 0.75rem 0.5rem 2.25rem; border: 1px solid var(--border); border-radius: 0.5rem;
  font-size: 0.875rem; background: var(--bg); color: var(--text); outline: none; width: 100%; max-width: 320px;
}
.admin-search:focus { border-color: var(--primary); box-shadow: 0 0 0 3px rgba(30,58,138,0.1); }
.admin-input {
  padding: 0.5rem 0.75rem; border: 1px solid var(--border); border-radius: 0.5rem;
  font-size: 0.875rem; background: var(--bg); color: var(--text); outline: none;
}
.admin-input:focus { border-color: var(--primary); }
.admin-select { padding: 0.5rem 0.75rem; border: 1px solid var(--border); border-radius: 0.5rem; font-size: 0.875rem; background: var(--bg); color: var(--text); outline: none; }
.admin-select:focus { border-color: var(--primary); }
.admin-modal-overlay { position: fixed; inset: 0; background: rgba(0,0,0,0.5); display: flex; align-items: center; justify-content: center; z-index: 100; padding: 1rem; }
.admin-modal { background: var(--surface); border-radius: 1rem; max-width: 640px; width: 100%; max-height: 85vh; overflow-y: auto; box-shadow: 0 20px 60px rgba(0,0,0,0.2); }
.admin-modal-header { padding: 1.25rem 1.5rem; border-bottom: 1px solid var(--border); display: flex; align-items: center; justify-content: space-between; }
.admin-modal-body { padding: 1.5rem; }
.admin-modal-footer { padding: 1rem 1.5rem; border-top: 1px solid var(--border); display: flex; justify-content: flex-end; gap: 0.5rem; }
.adm-spinner { width: 1rem; height: 1rem; border: 2px solid transparent; border-top-color: currentColor; border-radius: 50%; animation: spin 0.6s linear infinite; display: inline-block; }
@keyframes spin { to { transform: rotate(360deg); } }
</style>
