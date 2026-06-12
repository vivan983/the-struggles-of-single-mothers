<template>
  <div>
    <PublicHeader />

    <!-- ============================================================ -->
    <!-- HERO SECTION                                                 -->
    <!-- ============================================================ -->
    <section
      class="relative pt-28 pb-20 md:pt-40 md:pb-28 overflow-hidden bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF]"
      aria-labelledby="hero-heading"
    >
      <!-- Decorative background blobs -->
      <div class="absolute inset-0 pointer-events-none overflow-hidden" aria-hidden="true">
        <div class="absolute -top-32 -right-32 w-[500px] h-[500px] rounded-full bg-amber-500/8 blur-3xl animate-float-slow" />
        <div class="absolute -bottom-24 -left-24 w-[400px] h-[400px] rounded-full bg-purple-500/8 blur-3xl animate-float-slower" />
        <div class="absolute top-1/3 left-1/3 w-[300px] h-[300px] rounded-full bg-white/[0.04] blur-3xl" />
        <!-- Grid pattern -->
        <div
          class="absolute inset-0 opacity-[0.04]"
          style="background-image: radial-gradient(circle, #fff 1px, transparent 1px); background-size: 32px 32px;"
        />
      </div>

      <div class="container-custom relative z-10 text-center">
        <!-- Badge -->
        <div class="inline-flex items-center gap-2 px-4 py-1.5 rounded-full bg-white/10 border border-white/15 text-white/90 text-sm font-medium mb-6 animate-fade-in-up backdrop-blur-sm">
          <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z" />
          </svg>
          Your Voice Matters
        </div>

        <h1
          id="hero-heading"
          class="text-4xl sm:text-5xl md:text-6xl font-headings font-bold text-white mb-6 leading-tight animate-fade-in-up animation-delay-200"
        >
          Share <span class="text-[#F59E0B]">Your</span> Story
        </h1>
        <p
          class="text-lg md:text-xl text-blue-200 max-w-2xl mx-auto leading-relaxed animate-fade-in-up animation-delay-300"
        >
          Your journey has the power to inspire, heal, and empower another mother walking a similar path.
          Every story shared is a light for someone in the dark.
        </p>

        <!-- Scroll indicator -->
        <div class="mt-12 animate-bounce-slow" aria-hidden="true">
          <svg class="w-6 h-6 text-white/40 mx-auto" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 14l-7 7m0 0l-7-7m7 7V3" />
          </svg>
        </div>
      </div>

      <!-- Bottom wave divider -->
      <div class="absolute bottom-0 left-0 right-0" aria-hidden="true">
        <svg viewBox="0 0 1440 80" fill="none" xmlns="http://www.w3.org/2000/svg" preserveAspectRatio="none" class="w-full h-12 md:h-20">
          <path d="M0 80L60 66.7C120 53.3 240 26.7 360 20C480 13.3 600 26.7 720 33.3C840 40 960 40 1080 33.3C1200 26.7 1320 13.3 1380 6.7L1440 0V80H1380C1320 80 1200 80 1080 80C960 80 840 80 720 80C600 80 480 80 360 80C240 80 120 80 60 80H0Z" fill="#F9FAFB"/>
        </svg>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- SUCCESS CONFIRMATION SCREEN                                  -->
    <!-- ============================================================ -->
    <section v-if="submitted" class="py-20 md:py-28 bg-gray-50 min-h-[70vh] flex items-center">
      <div class="container-custom max-w-2xl">
        <div class="bg-white rounded-3xl shadow-xl shadow-gray-200/50 border border-gray-100 p-8 md:p-14 text-center">
          <!-- Success icon -->
          <div class="w-24 h-24 mx-auto mb-8 rounded-full bg-green-100 flex items-center justify-center animate-float">
            <svg class="w-12 h-12 text-green-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
            </svg>
          </div>

          <h2 class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-4">
            Thank You for Sharing! 🎉
          </h2>
          <p class="text-gray-600 text-lg leading-relaxed mb-4">
            Your story has been submitted and is now in <strong class="text-[#1E3A8A]">Pending Review</strong> status.
          </p>

          <!-- Story ID Badge -->
          <div v-if="submittedStoryId" class="inline-flex flex-col items-center mb-8 p-6 bg-blue-50 rounded-2xl border-2 border-[#1E3A8A]/20">
            <span class="text-xs font-semibold text-[#1E3A8A] uppercase tracking-wider mb-1">Your Story ID</span>
            <span class="text-3xl font-bold font-mono text-[#1E3A8A] tracking-wider">{{ submittedStoryId }}</span>
            <span class="text-xs text-gray-500 mt-2">Save this ID to track your story's progress</span>
          </div>

          <p class="text-gray-500 leading-relaxed mb-8">
            Our editorial team will carefully review your submission within 3–5 business days.
            We'll notify you at <strong>{{ form.email }}</strong> once your story is approved and published.
          </p>

          <!-- Timeline -->
          <div class="flex flex-col sm:flex-row items-center justify-center gap-4 sm:gap-6 mb-10">
            <div class="flex items-center gap-2 text-sm font-semibold text-[#1E3A8A] bg-blue-50 px-4 py-2 rounded-full">
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2" />
              </svg>
              Submitted
            </div>
            <svg class="w-4 h-4 text-gray-300 hidden sm:block" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 8l4 4m0 0l-4 4m4-4H3" />
            </svg>
            <div class="flex items-center gap-2 text-sm font-semibold text-[#F59E0B] bg-amber-50 px-4 py-2 rounded-full">
              <svg class="w-4 h-4 animate-spin" fill="none" viewBox="0 0 24 24">
                <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4" />
                <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4z" />
              </svg>
              In Review
            </div>
            <svg class="w-4 h-4 text-gray-300 hidden sm:block" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 8l4 4m0 0l-4 4m4-4H3" />
            </svg>
            <div class="flex items-center gap-2 text-sm font-semibold text-gray-400 bg-gray-50 px-4 py-2 rounded-full">
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5.882V19.24a1.76 1.76 0 01-3.417.592l-2.147-6.15M18 13a3 3 0 100-6M5.436 13.683A4.001 4.001 0 017 6h1.832c4.1 0 7.625-1.234 9.168-3v14c-1.543-1.766-5.067-3-9.168-3H7a3.988 3.988 0 01-1.564-.317z" />
              </svg>
              Published
            </div>
          </div>

          <div class="flex flex-col sm:flex-row justify-center gap-4">
            <router-link
              v-if="submittedStoryId"
              :to="`/track-story/${submittedStoryId}`"
              class="inline-flex items-center justify-center gap-2 px-6 py-3 bg-gradient-to-r from-[#1E3A8A] to-[#1E40AF] text-white font-bold rounded-xl shadow-lg shadow-blue-200/50 hover:shadow-xl hover:from-[#1E40AF] hover:to-[#1E3A8A] transition-all duration-300 active:scale-[0.97]"
            >
              <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2m-6 9l2 2 4-4" />
              </svg>
              Track Your Story
            </router-link>
            <router-link
              to="/stories"
              class="inline-flex items-center justify-center gap-2 px-6 py-3 bg-gradient-to-r from-[#F59E0B] to-[#FBBF24] text-[#1E3A8A] font-bold rounded-xl shadow-lg shadow-amber-200/50 hover:shadow-xl hover:from-[#FBBF24] hover:to-[#F59E0B] transition-all duration-300 active:scale-[0.97]"
            >
              Browse Stories
            </router-link>
            <button
              type="button"
              class="inline-flex items-center justify-center gap-2 px-6 py-3 bg-[#1E3A8A] text-white font-semibold rounded-xl shadow-lg shadow-blue-900/20 hover:bg-[#1E40AF] transition-all duration-300 active:scale-[0.97]"
              @click="resetForm"
            >
              Share Another Story
            </button>
          </div>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- MAIN FORM CONTENT (when not submitted)                       -->
    <!-- ============================================================ -->
    <template v-else>
      <!-- ============================================================ -->
      <!-- HOW IT WORKS                                                 -->
      <!-- ============================================================ -->
      <section class="py-16 md:py-20 bg-gray-50" aria-labelledby="how-it-works-heading">
        <div class="container-custom">
          <div class="text-center mb-12">
            <span class="inline-block px-4 py-1.5 rounded-full bg-blue-50 text-[#1E3A8A] text-sm font-semibold mb-4">
              Simple Process
            </span>
            <h2 id="how-it-works-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">
              How It Works
            </h2>
            <p class="text-gray-500 max-w-xl mx-auto">
              Sharing your story is easy. Here's what happens after you press submit.
            </p>
          </div>

          <div class="grid grid-cols-1 md:grid-cols-3 gap-6 lg:gap-8 max-w-4xl mx-auto">
            <!-- Step 1 -->
            <div class="step-card group text-center">
              <div class="relative mb-5 mx-auto w-16 h-16">
                <div class="absolute inset-0 rounded-2xl bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF] group-hover:scale-110 transition-transform duration-300 shadow-lg shadow-blue-200/50" />
                <div class="absolute inset-0 flex items-center justify-center text-white font-bold text-2xl">1</div>
              </div>
              <h3 class="font-headings font-bold text-gray-900 text-lg mb-2">Submit Your Story</h3>
              <p class="text-gray-500 text-sm leading-relaxed">
                Fill out the form below with your details and story. You can upload photos and choose your privacy preferences.
              </p>
            </div>

            <!-- Step 2 -->
            <div class="step-card group text-center relative">
              <!-- Connector line (desktop) -->
              <div class="hidden md:block absolute top-8 -left-4 w-8 h-0.5 bg-gray-200" aria-hidden="true" />
              <div class="hidden md:block absolute top-8 -right-4 w-8 h-0.5 bg-gray-200" aria-hidden="true" />
              <div class="relative mb-5 mx-auto w-16 h-16">
                <div class="absolute inset-0 rounded-2xl bg-gradient-to-br from-[#F59E0B] to-[#FBBF24] group-hover:scale-110 transition-transform duration-300 shadow-lg shadow-amber-200/50" />
                <div class="absolute inset-0 flex items-center justify-center text-white font-bold text-2xl">2</div>
              </div>
              <h3 class="font-headings font-bold text-gray-900 text-lg mb-2">Editorial Review</h3>
              <p class="text-gray-500 text-sm leading-relaxed">
                Our team reviews your story for clarity, safety, and alignment with our guidelines — usually within 3–5 days.
              </p>
            </div>

            <!-- Step 3 -->
            <div class="step-card group text-center">
              <div class="relative mb-5 mx-auto w-16 h-16">
                <div class="absolute inset-0 rounded-2xl bg-gradient-to-br from-emerald-500 to-emerald-600 group-hover:scale-110 transition-transform duration-300 shadow-lg shadow-emerald-200/50" />
                <div class="absolute inset-0 flex items-center justify-center text-white font-bold text-2xl">3</div>
              </div>
              <h3 class="font-headings font-bold text-gray-900 text-lg mb-2">Publish &amp; Inspire</h3>
              <p class="text-gray-500 text-sm leading-relaxed">
                Once approved, your story goes live on our platform — reaching and inspiring single mothers worldwide.
              </p>
            </div>
          </div>
        </div>
      </section>

      <!-- ============================================================ -->
      <!-- STORY SUBMISSION FORM                                        -->
      <!-- ============================================================ -->
      <section class="py-16 md:py-20 bg-white" aria-labelledby="form-heading">
        <div class="container-custom max-w-4xl">
          <div class="text-center mb-12">
            <span class="inline-block px-4 py-1.5 rounded-full bg-blue-50 text-[#1E3A8A] text-sm font-semibold mb-4">
              Tell Your Story
            </span>
            <h2 id="form-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">
              Your Story Matters
            </h2>
            <p class="text-gray-500 max-w-xl mx-auto">
              Every detail you share helps others connect with your journey. Take your time — there's no rush.
            </p>
          </div>

          <form @submit.prevent="submitStory" novalidate class="space-y-10">
            <!-- ========== SECTION 1: PERSONAL INFO ========== -->
            <div class="bg-white rounded-2xl border border-gray-200 shadow-sm overflow-hidden">
              <div class="flex items-center gap-3 px-6 py-4 bg-gray-50 border-b border-gray-200">
                <div class="w-9 h-9 rounded-lg bg-blue-100 flex items-center justify-center flex-shrink-0">
                  <svg class="w-5 h-5 text-[#1E3A8A]" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z" />
                  </svg>
                </div>
                <h3 class="font-headings font-bold text-gray-900 text-lg">About You</h3>
              </div>

              <div class="p-6 space-y-5">
                <div class="grid grid-cols-1 md:grid-cols-2 gap-5">
                  <!-- Full Name -->
                  <div>
                    <label for="fullName" class="field-label">
                      Full Name <span class="text-red-500">*</span>
                    </label>
                    <input
                      id="fullName"
                      v-model="form.fullName"
                      required
                      type="text"
                      class="field-input"
                      :class="{ 'field-input-error': errors.fullName }"
                      placeholder="Your full name"
                      @input="errors.fullName = ''"
                    />
                    <p v-if="errors.fullName" class="field-error">{{ errors.fullName }}</p>
                  </div>

                  <!-- Email -->
                  <div>
                    <label for="email" class="field-label">
                      Email Address <span class="text-red-500">*</span>
                    </label>
                    <input
                      id="email"
                      v-model="form.email"
                      required
                      type="email"
                      class="field-input"
                      :class="{ 'field-input-error': errors.email }"
                      placeholder="your@email.com"
                      @input="errors.email = ''"
                    />
                    <p v-if="errors.email" class="field-error">{{ errors.email }}</p>
                  </div>

                  <!-- Country -->
                  <div>
                    <label for="country" class="field-label">Country <span class="text-red-500">*</span></label>
                    <input
                      id="country"
                      v-model="form.country"
                      required
                      type="text"
                      class="field-input"
                      :class="{ 'field-input-error': errors.country }"
                      placeholder="Your country"
                      @input="errors.country = ''"
                    />
                    <p v-if="errors.country" class="field-error">{{ errors.country }}</p>
                  </div>

                  <!-- City (Optional) -->
                  <div>
                    <label for="city" class="field-label">City <span class="text-gray-400 font-normal">(Optional)</span></label>
                    <input
                      id="city"
                      v-model="form.city"
                      type="text"
                      class="field-input"
                      placeholder="Your city"
                    />
                  </div>

                  <!-- Age Range (Optional) -->
                  <div>
                    <label for="ageRange" class="field-label">Age Range <span class="text-gray-400 font-normal">(Optional)</span></label>
                    <select
                      id="ageRange"
                      v-model="form.ageRange"
                      class="field-input appearance-none bg-no-repeat"
                      style="background-image: url('data:image/svg+xml,%3Csvg xmlns=%27http://www.w3.org/2000/svg%27 fill=%27none%27 stroke=%27%239CA3AF%27 viewBox=%270 0 24 24%27%3E%3Cpath stroke-linecap=%27round%27 stroke-linejoin=%27round%27 stroke-width=%272%27 d=%27M19 9l-7 7-7-7%27/%3E%3C/svg%3E'); background-position: right 12px center; background-size: 18px;"
                    >
                      <option value="">Prefer not to say</option>
                      <option value="18-24">18 – 24</option>
                      <option value="25-34">25 – 34</option>
                      <option value="35-44">35 – 44</option>
                      <option value="45-54">45 – 54</option>
                      <option value="55-64">55 – 64</option>
                      <option value="65+">65+</option>
                    </select>
                  </div>
                </div>
              </div>
            </div>

            <!-- ========== SECTION 2: STORY DETAILS ========== -->
            <div class="bg-white rounded-2xl border border-gray-200 shadow-sm overflow-hidden">
              <div class="flex items-center gap-3 px-6 py-4 bg-gray-50 border-b border-gray-200">
                <div class="w-9 h-9 rounded-lg bg-amber-100 flex items-center justify-center flex-shrink-0">
                  <svg class="w-5 h-5 text-[#F59E0B]" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z" />
                  </svg>
                </div>
                <h3 class="font-headings font-bold text-gray-900 text-lg">Your Story</h3>
              </div>

              <div class="p-6 space-y-5">
                <!-- Story Title -->
                <div>
                  <label for="storyTitle" class="field-label">
                    Story Title <span class="text-red-500">*</span>
                  </label>
                  <input
                    id="storyTitle"
                    v-model="form.storyTitle"
                    required
                    type="text"
                    class="field-input"
                    :class="{ 'field-input-error': errors.storyTitle }"
                    placeholder="Give your story a compelling title..."
                    maxlength="200"
                    @input="errors.storyTitle = ''"
                  />
                  <div class="flex justify-between mt-1">
                    <p v-if="errors.storyTitle" class="field-error">{{ errors.storyTitle }}</p>
                    <span v-else class="text-xs text-gray-400">&nbsp;</span>
                    <span class="text-xs text-gray-400">{{ form.storyTitle.length }}/200</span>
                  </div>
                </div>

                <!-- Story Category -->
                <div>
                  <label for="category" class="field-label">
                    Story Category <span class="text-red-500">*</span>
                  </label>
                  <select
                    id="category"
                    v-model="form.category"
                    required
                    class="field-input appearance-none bg-no-repeat"
                    :class="{ 'field-input-error': errors.category }"
                    style="background-image: url('data:image/svg+xml,%3Csvg xmlns=%27http://www.w3.org/2000/svg%27 fill=%27none%27 stroke=%27%239CA3AF%27 viewBox=%270 0 24 24%27%3E%3Cpath stroke-linecap=%27round%27 stroke-linejoin=%27round%27 stroke-width=%272%27 d=%27M19 9l-7 7-7-7%27/%3E%3C/svg%3E'); background-position: right 12px center; background-size: 18px;"
                    @change="errors.category = ''"
                  >
                    <option value="">Select a category...</option>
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
                  <p v-if="errors.category" class="field-error">{{ errors.category }}</p>
                </div>

                <!-- Story Content -->
                <div>
                  <label for="storyContent" class="field-label">
                    Your Story <span class="text-red-500">*</span>
                  </label>
                  <textarea
                    id="storyContent"
                    v-model="form.storyContent"
                    required
                    rows="14"
                    class="field-input resize-y min-h-[280px]"
                    :class="{ 'field-input-error': errors.storyContent }"
                    placeholder="Tell your story... What challenges did you face? How did you overcome them? What would you tell other single mothers walking a similar journey? Be as detailed as you're comfortable with — your words could change someone's life."
                    @input="errors.storyContent = ''"
                  ></textarea>
                  <div class="flex justify-between mt-1.5">
                    <p v-if="errors.storyContent" class="field-error">{{ errors.storyContent }}</p>
                    <span v-else class="text-xs text-gray-400">&nbsp;</span>
                    <span class="text-xs text-gray-400">{{ form.storyContent.length }}/10,000</span>
                  </div>
                </div>
              </div>
            </div>

            <!-- ========== SECTION 3: PHOTO UPLOAD ========== -->
            <div class="bg-white rounded-2xl border border-gray-200 shadow-sm overflow-hidden">
              <div class="flex items-center gap-3 px-6 py-4 bg-gray-50 border-b border-gray-200">
                <div class="w-9 h-9 rounded-lg bg-purple-100 flex items-center justify-center flex-shrink-0">
                  <svg class="w-5 h-5 text-purple-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z" />
                  </svg>
                </div>
                <h3 class="font-headings font-bold text-gray-900 text-lg">
                  Photos <span class="text-gray-400 font-normal text-sm">(Optional — up to 5 images)</span>
                </h3>
              </div>

              <div class="p-6">
                <!-- Drag & Drop Upload Zone -->
                <div
                  v-if="images.length < maxImages"
                  class="relative border-2 border-dashed border-gray-300 rounded-2xl p-10 text-center transition-all duration-300 cursor-pointer group"
                  :class="{ 'border-[#1E3A8A] bg-blue-50/30': isDragging, 'hover:border-[#1E3A8A]/50 hover:bg-blue-50/20': !isDragging }"
                  @dragover.prevent="isDragging = true"
                  @dragleave.prevent="isDragging = false"
                  @drop.prevent="handleDrop"
                  @click="$refs.fileInput.click()"
                >
                  <input
                    ref="fileInput"
                    type="file"
                    multiple
                    accept="image/jpeg,image/png,image/webp,image/heic,image/heif"
                    class="hidden"
                    @change="handleFileSelect"
                  />
                  <div class="w-14 h-14 mx-auto mb-4 rounded-2xl bg-purple-100 flex items-center justify-center group-hover:scale-110 transition-transform duration-300">
                    <svg class="w-7 h-7 text-purple-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 16a4 4 0 01-.88-7.903A5 5 0 1115.9 6L16 6a5 5 0 011 9.9M15 13l-3-3m0 0l-3 3m3-3v12" />
                    </svg>
                  </div>
                  <p class="text-gray-600 font-semibold mb-1">
                    Drag &amp; drop your photos here
                  </p>
                  <p class="text-gray-400 text-sm mb-3">
                    or <span class="text-[#1E3A8A] font-semibold">browse files</span>
                  </p>
                  <p class="text-xs text-gray-400">
                    JPEG, PNG, WebP, HEIC — Max 10 MB each
                  </p>
                </div>

                <!-- Image Previews -->
                <div v-if="images.length" class="mt-6 grid grid-cols-2 sm:grid-cols-3 md:grid-cols-5 gap-4">
                  <div
                    v-for="(img, i) in images"
                    :key="i"
                    class="relative group rounded-xl overflow-hidden border border-gray-200 bg-gray-100 aspect-square"
                  >
                    <img
                      :src="img.preview"
                      :alt="`Photo ${i + 1}`"
                      class="w-full h-full object-cover"
                    />
                    <!-- Remove button -->
                    <button
                      type="button"
                      class="absolute top-2 right-2 w-7 h-7 rounded-full bg-red-500 text-white flex items-center justify-center opacity-0 group-hover:opacity-100 transition-opacity shadow-lg hover:bg-red-600 focus:outline-none focus-visible:ring-2 focus-visible:ring-red-500 focus-visible:ring-offset-2"
                      :aria-label="`Remove photo ${i + 1}`"
                      @click="removeImage(i)"
                    >
                      <svg class="w-3.5 h-3.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2.5" d="M6 18L18 6M6 6l12 12" />
                      </svg>
                    </button>
                    <!-- Number badge -->
                    <span class="absolute bottom-2 left-2 w-6 h-6 rounded-full bg-black/60 text-white text-xs flex items-center justify-center backdrop-blur-sm">
                      {{ i + 1 }}
                    </span>
                    <!-- Error overlay -->
                    <div v-if="img.error" class="absolute inset-0 bg-red-500/80 flex items-center justify-center p-2">
                      <p class="text-white text-xs text-center">{{ img.error }}</p>
                    </div>
                  </div>
                </div>

                <p v-if="images.length >= maxImages" class="mt-4 text-sm text-gray-400 text-center">
                  Maximum {{ maxImages }} photos reached. Remove one to add another.
                </p>
              </div>
            </div>

            <!-- ========== SECTION 4: PRIVACY CONTROLS ========== -->
            <div class="bg-white rounded-2xl border border-gray-200 shadow-sm overflow-hidden">
              <div class="flex items-center gap-3 px-6 py-4 bg-gray-50 border-b border-gray-200">
                <div class="w-9 h-9 rounded-lg bg-green-100 flex items-center justify-center flex-shrink-0">
                  <svg class="w-5 h-5 text-green-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m5.618-4.016A11.955 11.955 0 0112 2.944a11.955 11.955 0 01-8.618 3.04A12.02 12.02 0 003 9c0 5.591 3.824 10.29 9 11.622 5.176-1.332 9-6.03 9-11.622 0-1.042-.133-2.052-.382-3.016z" />
                  </svg>
                </div>
                <h3 class="font-headings font-bold text-gray-900 text-lg">Privacy &amp; Consent</h3>
              </div>

              <div class="p-6 space-y-4">
                <!-- Publish Name Choice -->
                <fieldset class="space-y-3">
                  <legend class="text-sm font-semibold text-gray-900 mb-3">How would you like your name displayed?</legend>
                  <label class="privacy-option" :class="{ 'privacy-option-active': form.publishPreference === 'full' }">
                    <input
                      v-model="form.publishPreference"
                      type="radio"
                      value="full"
                      class="sr-only"
                    />
                    <div class="flex items-start gap-3">
                      <div class="w-5 h-5 rounded-full border-2 flex-shrink-0 mt-0.5 flex items-center justify-center transition-colors"
                           :class="form.publishPreference === 'full' ? 'border-[#1E3A8A] bg-[#1E3A8A]' : 'border-gray-300'">
                        <div v-if="form.publishPreference === 'full'" class="w-2 h-2 rounded-full bg-white" />
                      </div>
                      <div>
                        <span class="font-semibold text-gray-900 text-sm">Publish with My Full Name</span>
                        <p class="text-gray-500 text-xs mt-0.5">Your real name will appear on your published story.</p>
                      </div>
                    </div>
                  </label>
                  <label class="privacy-option" :class="{ 'privacy-option-active': form.publishPreference === 'anonymous' }">
                    <input
                      v-model="form.publishPreference"
                      type="radio"
                      value="anonymous"
                      class="sr-only"
                    />
                    <div class="flex items-start gap-3">
                      <div class="w-5 h-5 rounded-full border-2 flex-shrink-0 mt-0.5 flex items-center justify-center transition-colors"
                           :class="form.publishPreference === 'anonymous' ? 'border-[#1E3A8A] bg-[#1E3A8A]' : 'border-gray-300'">
                        <div v-if="form.publishPreference === 'anonymous'" class="w-2 h-2 rounded-full bg-white" />
                      </div>
                      <div>
                        <span class="font-semibold text-gray-900 text-sm">Publish Anonymously</span>
                        <p class="text-gray-500 text-xs mt-0.5">Your name will appear as "Anonymous" or a pseudonym of your choice.</p>
                      </div>
                    </div>
                  </label>
                </fieldset>

                <hr class="border-gray-100" />

                <!-- Additional Consents -->
                <div class="space-y-3">
                  <label class="flex items-start gap-3 cursor-pointer group">
                    <input
                      v-model="form.allowEdits"
                      type="checkbox"
                      class="checkbox-input mt-0.5"
                    />
                    <div>
                      <span class="font-medium text-gray-900 text-sm group-hover:text-[#1E3A8A] transition-colors">Allow Editorial Corrections</span>
                      <p class="text-gray-500 text-xs mt-0.5">Our team may make minor edits for clarity, grammar, and length while preserving your voice.</p>
                    </div>
                  </label>

                  <label class="flex items-start gap-3 cursor-pointer group">
                    <input
                      v-model="form.consentGiven"
                      type="checkbox"
                      class="checkbox-input mt-0.5"
                    />
                    <div>
                      <span class="font-medium text-gray-900 text-sm group-hover:text-[#1E3A8A] transition-colors">
                        Confirm Story Ownership <span class="text-red-500">*</span>
                      </span>
                      <p class="text-gray-500 text-xs mt-0.5">I confirm this is my own story and I have the right to share it. I understand my story may be published on the SSM platform.</p>
                    </div>
                  </label>
                  <p v-if="errors.consentGiven" class="text-red-500 text-xs pl-7">{{ errors.consentGiven }}</p>
                </div>
              </div>
            </div>

            <!-- ========== REVIEW PROCESS NOTICE ========== -->
            <div class="flex items-start gap-4 p-5 rounded-2xl bg-amber-50 border border-amber-200">
              <div class="w-9 h-9 rounded-lg bg-amber-200 flex items-center justify-center flex-shrink-0 mt-0.5">
                <svg class="w-5 h-5 text-amber-700" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
                </svg>
              </div>
              <div>
                <h4 class="font-headings font-bold text-amber-900 text-sm mb-1">Review Process</h4>
                <p class="text-amber-800 text-sm leading-relaxed">
                  All stories are reviewed by our editorial team before publication. This ensures quality, authenticity,
                  and alignment with our community guidelines. You will be notified by email within <strong>3–5 business days</strong>
                  once a decision has been made. Stories may be edited for clarity while preserving your authentic voice.
                </p>
              </div>
            </div>

            <!-- ========== SUBMIT BUTTON ========== -->
            <div class="text-center pb-4">
              <button
                type="submit"
                :disabled="submitting"
                class="inline-flex items-center justify-center gap-3 px-10 py-4 bg-gradient-to-r from-[#F59E0B] to-[#FBBF24] text-[#1E3A8A] font-bold text-lg rounded-2xl shadow-xl shadow-amber-200/50 hover:shadow-2xl hover:shadow-amber-200/70 hover:from-[#FBBF24] hover:to-[#F59E0B] disabled:opacity-60 disabled:cursor-not-allowed transition-all duration-300 focus:outline-none focus-visible:ring-2 focus-visible:ring-[#F59E0B] focus-visible:ring-offset-4 active:scale-[0.97]"
              >
                <svg
                  v-if="submitting"
                  class="w-5 h-5 animate-spin"
                  fill="none"
                  viewBox="0 0 24 24"
                >
                  <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4" />
                  <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z" />
                </svg>
                <svg v-else class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z" />
                </svg>
                {{ submitting ? 'Submitting...' : 'Submit Your Story' }}
              </button>
              <p class="text-gray-400 text-xs mt-4">
                By submitting, you agree to our Terms of Service and Privacy Policy.
              </p>
            </div>
          </form>
        </div>
      </section>

      <!-- ============================================================ -->
      <!-- COMMUNITY GUIDELINES                                         -->
      <!-- ============================================================ -->
      <section class="py-16 md:py-20 bg-gray-50" aria-labelledby="guidelines-heading">
        <div class="container-custom max-w-5xl">
          <div class="text-center mb-12">
            <span class="inline-block px-4 py-1.5 rounded-full bg-blue-50 text-[#1E3A8A] text-sm font-semibold mb-4">
              Our Values
            </span>
            <h2 id="guidelines-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">
              Community Guidelines
            </h2>
            <p class="text-gray-500 max-w-xl mx-auto">
              We're building a safe, respectful, and empowering space. Here's what we stand for.
            </p>
          </div>

          <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-5">
            <div class="guideline-card">
              <div class="w-10 h-10 rounded-xl bg-blue-100 flex items-center justify-center mb-4">
                <svg class="w-5 h-5 text-[#1E3A8A]" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z" />
                </svg>
              </div>
              <h4 class="font-headings font-bold text-gray-900 mb-1.5">Be Authentic</h4>
              <p class="text-gray-500 text-sm leading-relaxed">Share your real experiences. Authenticity creates the deepest connections and inspires genuine hope.</p>
            </div>

            <div class="guideline-card">
              <div class="w-10 h-10 rounded-xl bg-green-100 flex items-center justify-center mb-4">
                <svg class="w-5 h-5 text-green-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m5.618-4.016A11.955 11.955 0 0112 2.944a11.955 11.955 0 01-8.618 3.04A12.02 12.02 0 003 9c0 5.591 3.824 10.29 9 11.622 5.176-1.332 9-6.03 9-11.622 0-1.042-.133-2.052-.382-3.016z" />
                </svg>
              </div>
              <h4 class="font-headings font-bold text-gray-900 mb-1.5">Be Respectful</h4>
              <p class="text-gray-500 text-sm leading-relaxed">Treat every story and community member with kindness. We have zero tolerance for hate, harassment, or judgment.</p>
            </div>

            <div class="guideline-card">
              <div class="w-10 h-10 rounded-xl bg-purple-100 flex items-center justify-center mb-4">
                <svg class="w-5 h-5 text-purple-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M18.364 5.636l-3.536 3.536m0 5.656l3.536 3.536M9.172 9.172L5.636 5.636m3.536 9.192l-3.536 3.536M21 12a9 9 0 11-18 0 9 9 0 0118 0zm-5 0a4 4 0 11-8 0 4 4 0 018 0z" />
                </svg>
              </div>
              <h4 class="font-headings font-bold text-gray-900 mb-1.5">Protect Privacy</h4>
              <p class="text-gray-500 text-sm leading-relaxed">Don't share identifying details of others without consent. You control how your own identity is presented.</p>
            </div>

            <div class="guideline-card">
              <div class="w-10 h-10 rounded-xl bg-amber-100 flex items-center justify-center mb-4">
                <svg class="w-5 h-5 text-[#F59E0B]" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z" />
                </svg>
              </div>
              <h4 class="font-headings font-bold text-gray-900 mb-1.5">Empower Others</h4>
              <p class="text-gray-500 text-sm leading-relaxed">Share with the intention of lifting others up. Your story should offer hope, insight, or solidarity.</p>
            </div>

            <div class="guideline-card">
              <div class="w-10 h-10 rounded-xl bg-rose-100 flex items-center justify-center mb-4">
                <svg class="w-5 h-5 text-rose-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 15v2m-6 4h12a2 2 0 002-2v-6a2 2 0 00-2-2H6a2 2 0 00-2 2v6a2 2 0 002 2zm10-10V7a4 4 0 00-8 0v4h8z" />
                </svg>
              </div>
              <h4 class="font-headings font-bold text-gray-900 mb-1.5">No Harmful Content</h4>
              <p class="text-gray-500 text-sm leading-relaxed">Content promoting self-harm, violence, or illegal activities is strictly prohibited and will be removed.</p>
            </div>

            <div class="guideline-card">
              <div class="w-10 h-10 rounded-xl bg-emerald-100 flex items-center justify-center mb-4">
                <svg class="w-5 h-5 text-emerald-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.656-.126-1.283-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.656.126-1.283.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0zm6 3a2 2 0 11-4 0 2 2 0 014 0zM7 10a2 2 0 11-4 0 2 2 0 014 0z" />
                </svg>
              </div>
              <h4 class="font-headings font-bold text-gray-900 mb-1.5">We're Here for You</h4>
              <p class="text-gray-500 text-sm leading-relaxed">If you need support or have concerns, reach out anytime. You're never alone in this community.</p>
            </div>
          </div>
        </div>
      </section>
    </template>

    <PublicFooter />
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { submissionsApi } from '@/api/submissions'
import PublicHeader from '@/components/layout/PublicHeader.vue'
import PublicFooter from '@/components/layout/PublicFooter.vue';


// ── Form State ──────────────────────────────────────────────────
const form = reactive({
  fullName: '',
  email: '',
  country: '',
  city: '',
  ageRange: '',
  storyTitle: '',
  category: '',
  storyContent: '',
  publishPreference: 'full',   // 'full' | 'anonymous'
  allowEdits: true,
  consentGiven: false
})

const errors = reactive({
  fullName: '',
  email: '',
  country: '',
  storyTitle: '',
  category: '',
  storyContent: '',
  consentGiven: ''
})

const submitting = ref(false)
const submitted = ref(false)
const submittedStoryId = ref('')

// ── Image Upload State ──────────────────────────────────────────
const images = ref([])
const maxImages = 5
const maxFileSize = 10 * 1024 * 1024 // 10 MB
const isDragging = ref(false)

// ── Validation ──────────────────────────────────────────────────
function validateForm() {
  let valid = true
  // Clear all errors
  Object.keys(errors).forEach(k => errors[k] = '')

  if (!form.fullName.trim()) {
    errors.fullName = 'Please enter your full name.'
    valid = false
  }

  if (!form.email.trim()) {
    errors.email = 'Please enter your email address.'
    valid = false
  } else if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(form.email)) {
    errors.email = 'Please enter a valid email address.'
    valid = false
  }

  if (!form.country.trim()) {
    errors.country = 'Please enter your country.'
    valid = false
  }

  if (!form.storyTitle.trim()) {
    errors.storyTitle = 'Please enter a story title.'
    valid = false
  } else if (form.storyTitle.trim().length < 5) {
    errors.storyTitle = 'Title must be at least 5 characters.'
    valid = false
  }

  if (!form.category) {
    errors.category = 'Please select a category for your story.'
    valid = false
  }

  if (!form.storyContent.trim()) {
    errors.storyContent = 'Please share your story.'
    valid = false
  } else if (form.storyContent.trim().length < 50) {
    errors.storyContent = 'Your story should be at least 50 characters. Take your time — share as much as you feel comfortable with.'
    valid = false
  }

  if (!form.consentGiven) {
    errors.consentGiven = 'You must confirm that this is your own story to proceed.'
    valid = false
  }

  return valid
}

// ── Image Handling ──────────────────────────────────────────────
function handleDrop(e) {
  isDragging.value = false
  const files = e.dataTransfer?.files
  if (files) addFiles(files)
}

function handleFileSelect(e) {
  const files = e.target?.files
  if (files) addFiles(files)
  // Reset input so the same file can be re-selected
  e.target.value = ''
}

function addFiles(fileList) {
  const remaining = maxImages - images.value.length
  if (remaining <= 0) return

  const validFiles = []
  for (const file of Array.from(fileList).slice(0, remaining)) {
    // Validate type
    if (!['image/jpeg', 'image/png', 'image/webp', 'image/heic', 'image/heif'].includes(file.type)) {
      validFiles.push({ file: null, preview: '', error: 'Unsupported format' })
      continue
    }
    // Validate size
    if (file.size > maxFileSize) {
      validFiles.push({ file: null, preview: '', error: 'Too large (>10MB)' })
      continue
    }
    validFiles.push({
      file,
      preview: URL.createObjectURL(file),
      error: null
    })
  }

  images.value = [...images.value, ...validFiles].slice(0, maxImages)
}

function removeImage(index) {
  const img = images.value[index]
  if (img?.preview) URL.revokeObjectURL(img.preview)
  images.value.splice(index, 1)
}

// ── Form Submission ─────────────────────────────────────────────
async function submitStory() {
  if (!validateForm()) {
    // Scroll to first error
    const firstError = document.querySelector('.field-input-error, .text-red-500')
    if (firstError) {
      firstError.scrollIntoView({ behavior: 'smooth', block: 'center' })
      firstError.focus?.()
    }
    return
  }

  submitting.value = true

  try {
    // Build FormData for multipart upload
    const payload = new FormData()
    payload.append('fullName', form.fullName.trim())
    payload.append('email', form.email.trim())
    payload.append('country', form.country.trim())
    if (form.city.trim()) payload.append('city', form.city.trim())
    if (form.ageRange) payload.append('ageRange', form.ageRange)
    payload.append('storyTitle', form.storyTitle.trim())
    payload.append('category', form.category)
    payload.append('storyContent', form.storyContent.trim())
    payload.append('publishPreference', form.publishPreference)
    payload.append('allowEdits', form.allowEdits)
    payload.append('consentGiven', form.consentGiven)

    // Append valid image files
    images.value
      .filter(img => img.file !== null)
      .forEach((img, i) => {
        payload.append('images', img.file, img.file.name || `photo-${i + 1}`)
      })

    const response = await submissionsApi.submitStory(payload)
    if (response.data?.data?.storyId) {
      submittedStoryId.value = response.data.data.storyId
    }
    submitted.value = true

    // Scroll to top to see success screen
    window.scrollTo({ top: 0, behavior: 'smooth' })
  } catch (e) {
    alert(
      'We couldn\'t submit your story right now. Please check your connection and try again.\n\n' +
      'If the problem persists, email us at hello@ssmstories.org.'
    )
  } finally {
    submitting.value = false
  }
}

function resetForm() {
  form.fullName = ''
  form.email = ''
  form.country = ''
  form.city = ''
  form.ageRange = ''
  form.storyTitle = ''
  form.category = ''
  form.storyContent = ''
  form.publishPreference = 'full'
  form.allowEdits = true
  form.consentGiven = false
  Object.keys(errors).forEach(k => errors[k] = '')
  // Clean up image previews
  images.value.forEach(img => { if (img?.preview) URL.revokeObjectURL(img.preview) })
  images.value = []
  submittedStoryId.value = ''
  submitted.value = false
}
</script>

<style scoped>
/* ========== FORM FIELD LABEL ========== */
.field-label {
  @apply block text-sm font-semibold text-gray-900 mb-2;
}

/* ========== FORM FIELD INPUT ========== */
.field-input {
  @apply w-full px-4 py-3 border border-gray-300 rounded-xl outline-none transition-all duration-200;
  @apply text-gray-900 placeholder-gray-400 bg-gray-50 focus:bg-white;
  @apply focus:ring-2 focus:ring-[#1E3A8A]/20 focus:border-[#1E3A8A];
}

.field-input-error {
  @apply border-red-400 focus:ring-red-400/20 focus:border-red-400 bg-red-50/30;
}

.field-error {
  @apply text-red-500 text-xs mt-1.5;
}

/* ========== PRIVACY OPTION ========== */
.privacy-option {
  @apply block p-4 rounded-xl border-2 border-gray-200 cursor-pointer transition-all duration-200;
}
.privacy-option:hover {
  @apply border-gray-300 bg-gray-50;
}
.privacy-option-active {
  @apply border-[#1E3A8A] bg-blue-50/30;
}

/* ========== CUSTOM CHECKBOX ========== */
.checkbox-input {
  @apply w-4 h-4 rounded border-gray-300 text-[#1E3A8A];
  @apply focus:ring-2 focus:ring-[#1E3A8A]/20 focus:ring-offset-1;
  accent-color: #1E3A8A;
}

/* ========== HOW IT WORKS — STEP CARDS ========== */
.step-card {
  @apply bg-white rounded-2xl p-6 md:p-8 border border-gray-100 shadow-md;
  @apply hover:shadow-lg hover:-translate-y-1 transition-all duration-300;
}

/* ========== COMMUNITY GUIDELINES CARDS ========== */
.guideline-card {
  @apply bg-white rounded-2xl p-6 border border-gray-100 shadow-sm;
  @apply hover:shadow-md hover:-translate-y-1 transition-all duration-300;
}

/* ========== FOCUS UTILITY ========== */
*:focus-visible {
  outline: none;
}
</style>
