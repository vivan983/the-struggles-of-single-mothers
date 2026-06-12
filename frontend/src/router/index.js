import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  // Public routes
  {
    path: '/',
    name: 'Home',
    component: () => import('@/views/public/HomePage.vue'),
    meta: { title: 'Home' }
  },
  {
    path: '/journeys',
    redirect: '/stories'
  },
  {
    path: '/stories',
    name: 'Stories',
    component: () => import('@/views/public/StoriesPage.vue'),
    meta: { title: 'All Stories' }
  },
  {
    path: '/stories/:slug',
    name: 'SingleStory',
    component: () => import('@/views/public/SingleStoryPage.vue'),
    meta: { title: 'Story' }
  },
  {
    path: '/success-stories',
    name: 'SuccessStories',
    component: () => import('@/views/public/SuccessStoriesPage.vue'),
    meta: { title: 'Success Stories' }
  },
  {
    path: '/challenges',
    name: 'Challenges',
    component: () => import('@/views/public/StoriesPage.vue'),
    meta: { title: 'Challenges' }
  },
  {
    path: '/community-voices',
    name: 'CommunityVoices',
    component: () => import('@/views/public/StoriesPage.vue'),
    meta: { title: 'Community Voices' }
  },
  {
    path: '/featured-stories',
    name: 'FeaturedStories',
    component: () => import('@/views/public/StoriesPage.vue'),
    meta: { title: 'Featured Stories' }
  },
  {
    path: '/podcast',
    name: 'Podcast',
    component: () => import('@/views/public/PodcastPage.vue'),
    meta: { title: 'Podcast' }
  },
  {
    path: '/help',
    name: 'Help',
    component: () => import('@/views/public/HelpSupportPage.vue'),
    meta: { title: 'Help & Support' }
  },
  {
    path: '/privacy',
    name: 'Privacy',
    component: () => import('@/views/public/PrivacyPolicyPage.vue'),
    meta: { title: 'Privacy Policy' }
  },
  {
    path: '/terms',
    name: 'Terms',
    component: () => import('@/views/public/TermsOfServicePage.vue'),
    meta: { title: 'Terms of Service' }
  },
  {
    path: '/guidelines',
    name: 'Guidelines',
    component: () => import('@/views/public/CommunityGuidelinesPage.vue'),
    meta: { title: 'Community Guidelines' }
  },
  {
    path: '/resources',
    name: 'Resources',
    component: () => import('@/views/public/StoriesPage.vue'),
    meta: { title: 'Resources' }
  },
  {
    path: '/share-your-story',
    name: 'ShareStory',
    component: () => import('@/views/public/ShareStoryPage.vue'),
    meta: { title: 'Share Your Story' }
  },
  {
    path: '/track-story/:storyId?',
    name: 'TrackStory',
    component: () => import('@/views/public/TrackStoryPage.vue'),
    meta: { title: 'Track Your Story' }
  },
  {
    path: '/about',
    name: 'About',
    component: () => import('@/views/public/AboutPage.vue'),
    meta: { title: 'About Us' }
  },
  {
    path: '/contact',
    name: 'Contact',
    component: () => import('@/views/public/ContactPage.vue'),
    meta: { title: 'Contact Us' }
  },
  // Admin routes
  {
    path: '/admin/login',
    name: 'AdminLogin',
    component: () => import('@/views/admin/LoginPage.vue'),
    meta: { title: 'Admin Login', layout: 'admin' }
  },
  {
    path: '/admin',
    name: 'Dashboard',
    component: () => import('@/views/admin/DashboardPage.vue'),
    meta: { title: 'Dashboard', requiresAuth: true, layout: 'admin' }
  },
  {
    path: '/admin/stories',
    name: 'AdminStories',
    component: () => import('@/views/admin/StoriesManage.vue'),
    meta: { title: 'Manage Stories', requiresAuth: true, layout: 'admin' }
  },
  {
    path: '/admin/published',
    name: 'AdminPublished',
    component: () => import('@/views/admin/PublishedStoriesManage.vue'),
    meta: { title: 'Published Stories', requiresAuth: true, layout: 'admin' }
  },
  {
    path: '/admin/stories/create',
    name: 'AdminStoryCreate',
    component: () => import('@/views/admin/StoryEdit.vue'),
    meta: { title: 'Create Story', requiresAuth: true, layout: 'admin' }
  },
  {
    path: '/admin/stories/:id/edit',
    name: 'AdminStoryEdit',
    component: () => import('@/views/admin/StoryEdit.vue'),
    meta: { title: 'Edit Story', requiresAuth: true, layout: 'admin' }
  },
  {
    path: '/admin/submissions',
    name: 'AdminSubmissions',
    component: () => import('@/views/admin/SubmissionsManage.vue'),
    meta: { title: 'Story Review Center', requiresAuth: true, layout: 'admin' }
  },
  {
    path: '/admin/notifications',
    name: 'AdminNotifications',
    component: () => import('@/views/admin/NotificationsPage.vue'),
    meta: { title: 'Notifications', requiresAuth: true, layout: 'admin' }
  },
  {
    path: '/admin/email-templates',
    name: 'AdminEmailTemplates',
    component: () => import('@/views/admin/EmailTemplatesPage.vue'),
    meta: { title: 'Email Templates', requiresAuth: true, layout: 'admin' }
  },
  {
    path: '/admin/podcast',
    name: 'AdminPodcast',
    component: () => import('@/views/admin/PodcastManage.vue'),
    meta: { title: 'Podcast Management', requiresAuth: true, layout: 'admin' }
  },
  {
    path: '/admin/media',
    name: 'AdminMedia',
    component: () => import('@/views/admin/MediaLibrary.vue'),
    meta: { title: 'Media Library', requiresAuth: true, layout: 'admin' }
  },
  {
    path: '/admin/advertisements',
    name: 'AdminAds',
    component: () => import('@/views/admin/AdvertisementsManage.vue'),
    meta: { title: 'Advertisements', requiresAuth: true, layout: 'admin' }
  },
  {
    path: '/admin/newsletter',
    name: 'AdminNewsletter',
    component: () => import('@/views/admin/NewsletterManage.vue'),
    meta: { title: 'Newsletter', requiresAuth: true, layout: 'admin' }
  },
  {
    path: '/admin/messages',
    name: 'AdminMessages',
    component: () => import('@/views/admin/MessagesPage.vue'),
    meta: { title: 'Messages', requiresAuth: true, layout: 'admin' }
  },
  {
    path: '/admin/settings',
    name: 'AdminSettings',
    component: () => import('@/views/admin/SettingsPage.vue'),
    meta: { title: 'Settings', requiresAuth: true, layout: 'admin' }
  },
  {
    path: '/admin/users',
    name: 'AdminUsers',
    component: () => import('@/views/admin/UsersPage.vue'),
    meta: { title: 'User Management', requiresAuth: true, layout: 'admin' }
  },
  {
    path: '/admin/audit',
    name: 'AdminAudit',
    component: () => import('@/views/admin/AuditLogPage.vue'),
    meta: { title: 'Audit Logs', requiresAuth: true, layout: 'admin' }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior(to, from, savedPosition) {
    if (to.name === 'Resources' || to.name === 'Stories' || to.name === 'Challenges' ||
        to.name === 'CommunityVoices' || to.name === 'FeaturedStories' || to.name === 'SuccessStories') {
      const saved = sessionStorage.getItem(`ssm_scroll_${to.name}`)
      if (saved) {
        setTimeout(() => { sessionStorage.removeItem(`ssm_scroll_${to.name}`) }, 100)
        return { top: parseInt(saved, 10), behavior: 'smooth' }
      }
      if (savedPosition) return savedPosition
      return { top: 0 }
    }
    return { top: 0 }
  }
})

router.beforeEach((to, from, next) => {
  document.title = to.meta.title ? `${to.meta.title} - SSM` : 'SSM - Struggles of Single Mothers'

  if (to.meta.requiresAuth) {
    const token = localStorage.getItem('token')
    if (!token) {
      next({ name: 'AdminLogin', query: { redirect: to.fullPath } })
    } else {
      next()
    }
  } else {
    next()
  }
})

export default router
