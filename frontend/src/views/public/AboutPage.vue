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
      <div class="absolute inset-0 pointer-events-none overflow-hidden" aria-hidden="true">
        <div class="absolute -top-32 -right-32 w-[500px] h-[500px] rounded-full bg-amber-500/8 blur-3xl animate-float-slow" />
        <div class="absolute -bottom-24 -left-24 w-[400px] h-[400px] rounded-full bg-purple-500/8 blur-3xl animate-float-slower" />
        <div class="absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 w-[600px] h-[600px] rounded-full bg-white/[0.03] blur-3xl" />
        <div class="absolute inset-0 opacity-[0.04]" style="background-image: radial-gradient(circle, #fff 1px, transparent 1px); background-size: 32px 32px;" />
      </div>

      <div class="container-custom relative z-10 text-center">
        <div class="inline-flex items-center gap-2 px-4 py-1.5 rounded-full bg-white/10 border border-white/15 text-white/90 text-sm font-medium mb-6 animate-fade-in-up backdrop-blur-sm">
          <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
          Our Mission &amp; Story
        </div>

        <h1
          id="hero-heading"
          class="text-4xl sm:text-5xl md:text-6xl font-headings font-bold text-white mb-6 leading-tight animate-fade-in-up animation-delay-200"
        >
          About <span class="text-[#F59E0B]">SSM</span>
        </h1>

        <p class="text-lg md:text-2xl text-blue-200 max-w-3xl mx-auto leading-relaxed mb-4 animate-fade-in-up animation-delay-300 font-headings font-medium">
          Giving a Voice to the Stories of Single Mothers
        </p>

        <p class="text-base md:text-lg text-blue-200/70 max-w-2xl mx-auto leading-relaxed animate-fade-in-up animation-delay-400">
          A global platform dedicated to amplifying the voices, experiences, and resilience
          of single mothers through authentic storytelling, community, and hope.
        </p>

        <div class="mt-12 animate-bounce-slow" aria-hidden="true">
          <svg class="w-6 h-6 text-white/40 mx-auto" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 14l-7 7m0 0l-7-7m7 7V3" />
          </svg>
        </div>
      </div>

      <div class="absolute bottom-0 left-0 right-0" aria-hidden="true">
        <svg viewBox="0 0 1440 80" fill="none" xmlns="http://www.w3.org/2000/svg" preserveAspectRatio="none" class="w-full h-12 md:h-20">
          <path d="M0 80L60 66.7C120 53.3 240 26.7 360 20C480 13.3 600 26.7 720 33.3C840 40 960 40 1080 33.3C1200 26.7 1320 13.3 1380 6.7L1440 0V80H1380C1320 80 1200 80 1080 80C960 80 840 80 720 80C600 80 480 80 360 80C240 80 120 80 60 80H0Z" fill="#F9FAFB"/>
        </svg>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- INTRODUCTION                                                 -->
    <!-- ============================================================ -->
    <section class="py-16 md:py-24 bg-gray-50" aria-labelledby="intro-heading">
      <div class="container-custom max-w-4xl">
        <div class="text-center mb-10">
          <h2 id="intro-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-6">
            A Platform Born from <span class="text-[#1E3A8A]">Real Need</span>
          </h2>
          <div class="max-w-3xl mx-auto space-y-4 text-gray-600 leading-relaxed text-base md:text-lg">
            <p>
              Around the world, millions of single mothers wake up every day to face challenges
              that often go unseen — financial struggles, emotional exhaustion, social stigma,
              and the relentless demand of raising children alone. Yet within every struggle
              lies a story of extraordinary strength.
            </p>
            <p>
              <strong class="text-gray-900">The Struggles of Single Mothers (SSM)</strong> was created to be the platform
              where those stories are not just told — they are celebrated. We believe that when
              a single mother shares her truth, she doesn't just heal herself; she lights a path
              for another mother walking in the dark.
            </p>
            <p>
              Through storytelling, podcast conversations, community engagement, and resources,
              SSM is building a world where no single mother feels alone, unseen, or unheard.
            </p>
          </div>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- OUR STORY — Timeline Layout                                  -->
    <!-- ============================================================ -->
    <section class="py-16 md:py-24 bg-white" aria-labelledby="story-heading">
      <div class="container-custom max-w-4xl">
        <div class="text-center mb-14">
          <span class="inline-block px-4 py-1.5 rounded-full bg-blue-50 text-[#1E3A8A] text-sm font-semibold mb-4">
            The Journey
          </span>
          <h2 id="story-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">
            Our Story
          </h2>
          <p class="text-gray-500 max-w-xl mx-auto">
            From a simple idea to a global movement — here's how SSM came to life.
          </p>
        </div>

        <!-- Timeline -->
        <div class="relative">
          <!-- Center line (desktop) -->
          <div class="hidden md:block absolute left-1/2 top-0 bottom-0 w-px bg-gradient-to-b from-[#1E3A8A]/20 via-[#F59E0B]/40 to-[#1E3A8A]/20" aria-hidden="true" />

          <div class="space-y-8 md:space-y-12">
            <!-- Timeline Item 1: The Spark -->
            <div class="timeline-item group">
              <div class="timeline-content md:text-right md:pr-12">
                <div class="timeline-dot md:right-[-22px] md:left-auto left-[-22px]" />
                <span class="timeline-year">2023</span>
                <h3 class="text-xl font-headings font-bold text-gray-900 mb-2">The Spark</h3>
                <p class="text-gray-500 leading-relaxed text-sm">
                  It started with a simple observation: single mothers everywhere were fighting
                  battles that deserved to be seen. The founder, having witnessed the strength
                  of single mothers firsthand, believed their stories could change lives. What
                  began as a small blog quickly grew into something much bigger.
                </p>
              </div>
              <div class="hidden md:block md:w-1/2" aria-hidden="true" />
            </div>

            <!-- Timeline Item 2: Building the Foundation -->
            <div class="timeline-item group">
              <div class="hidden md:block md:w-1/2" aria-hidden="true" />
              <div class="timeline-content md:pl-12">
                <div class="timeline-dot md:left-[-22px] md:right-auto left-[-22px]" />
                <span class="timeline-year">2024</span>
                <h3 class="text-xl font-headings font-bold text-gray-900 mb-2">Building the Foundation</h3>
                <p class="text-gray-500 leading-relaxed text-sm">
                  We launched the SSM podcast and YouTube channel, bringing real conversations
                  with single mothers to a global audience. The community grew organically as
                  mothers from Kenya to India, from the US to Nigeria, shared their journeys.
                  Stories poured in — each one a testament to resilience.
                </p>
              </div>
            </div>

            <!-- Timeline Item 3: Going Global -->
            <div class="timeline-item group">
              <div class="timeline-content md:text-right md:pr-12">
                <div class="timeline-dot md:right-[-22px] md:left-auto left-[-22px]" />
                <span class="timeline-year">2025</span>
                <h3 class="text-xl font-headings font-bold text-gray-900 mb-2">Going Global</h3>
                <p class="text-gray-500 leading-relaxed text-sm">
                  SSM transformed into a full platform — storytelling, podcast episodes,
                  community forums, and resources for single mothers in over 120 countries.
                  Partnerships with NGOs and women's organizations amplified our reach.
                  Thousands of stories became a chorus of strength heard worldwide.
                </p>
              </div>
              <div class="hidden md:block md:w-1/2" aria-hidden="true" />
            </div>

            <!-- Timeline Item 4: The Future -->
            <div class="timeline-item group">
              <div class="hidden md:block md:w-1/2" aria-hidden="true" />
              <div class="timeline-content md:pl-12">
                <div class="timeline-dot md:left-[-22px] md:right-auto left-[-22px] current-dot" />
                <span class="timeline-year text-[#F59E0B] border-[#F59E0B]">Today &amp; Beyond</span>
                <h3 class="text-xl font-headings font-bold text-gray-900 mb-2">The Future We're Building</h3>
                <p class="text-gray-500 leading-relaxed text-sm">
                  Today, SSM is more than a platform — it's a movement. We're building
                  mentorship programs, resource networks, and advocacy initiatives to
                  create lasting change for single mothers everywhere. The best stories
                  are the ones still waiting to be told — maybe yours.
                </p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- MISSION & VISION                                             -->
    <!-- ============================================================ -->
    <section class="py-16 md:py-24 bg-gray-50" aria-labelledby="mission-heading">
      <div class="container-custom max-w-5xl">
        <div class="grid grid-cols-1 md:grid-cols-2 gap-8 lg:gap-12">
          <!-- Mission Card -->
          <div class="mission-vision-card group">
            <div class="w-16 h-16 rounded-2xl bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF] flex items-center justify-center mb-6 group-hover:scale-110 transition-transform duration-300 shadow-lg shadow-blue-200/50">
              <svg class="w-8 h-8 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3.055 11H5a2 2 0 012 2v1a2 2 0 002 2 2 2 0 012 2v2.945M8 3.935V5.5A2.5 2.5 0 0010.5 8h.5a2 2 0 012 2 2 2 0 104 0 2 2 0 012-2h1.064M15 20.488V18a2 2 0 012-2h3.064M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
            </div>
            <h3 class="text-2xl font-headings font-bold text-gray-900 mb-4">Our Mission</h3>
            <p class="text-gray-600 leading-relaxed mb-4">
              To provide a safe, empowering platform where single mothers can share their
              authentic stories, find community support, and inspire others through the
              power of lived experience.
            </p>
            <ul class="space-y-2 text-sm text-gray-500">
              <li class="flex items-start gap-2">
                <svg class="w-4 h-4 text-[#1E3A8A] mt-0.5 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M5 13l4 4L19 7"/></svg>
                Amplify the voices of single mothers worldwide
              </li>
              <li class="flex items-start gap-2">
                <svg class="w-4 h-4 text-[#1E3A8A] mt-0.5 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M5 13l4 4L19 7"/></svg>
                Create a supportive, judgment-free community
              </li>
              <li class="flex items-start gap-2">
                <svg class="w-4 h-4 text-[#1E3A8A] mt-0.5 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M5 13l4 4L19 7"/></svg>
                Inspire hope through real, relatable stories
              </li>
            </ul>
          </div>

          <!-- Vision Card -->
          <div class="mission-vision-card group">
            <div class="w-16 h-16 rounded-2xl bg-gradient-to-br from-[#F59E0B] to-[#FBBF24] flex items-center justify-center mb-6 group-hover:scale-110 transition-transform duration-300 shadow-lg shadow-amber-200/50">
              <svg class="w-8 h-8 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z" />
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z" />
              </svg>
            </div>
            <h3 class="text-2xl font-headings font-bold text-gray-900 mb-4">Our Vision</h3>
            <p class="text-gray-600 leading-relaxed mb-4">
              A world where every single mother feels seen, heard, and empowered — where no
              woman faces the journey of motherhood alone, and where shared stories become
              the foundation of a global support network.
            </p>
            <ul class="space-y-2 text-sm text-gray-500">
              <li class="flex items-start gap-2">
                <svg class="w-4 h-4 text-[#F59E0B] mt-0.5 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M5 13l4 4L19 7"/></svg>
                Eliminate the stigma around single motherhood
              </li>
              <li class="flex items-start gap-2">
                <svg class="w-4 h-4 text-[#F59E0B] mt-0.5 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M5 13l4 4L19 7"/></svg>
                Build bridges across cultures and continents
              </li>
              <li class="flex items-start gap-2">
                <svg class="w-4 h-4 text-[#F59E0B] mt-0.5 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M5 13l4 4L19 7"/></svg>
                Create lasting systemic change through storytelling
              </li>
            </ul>
          </div>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- CORE VALUES                                                  -->
    <!-- ============================================================ -->
    <section class="py-16 md:py-24 bg-white" aria-labelledby="values-heading">
      <div class="container-custom">
        <div class="text-center mb-14">
          <span class="inline-block px-4 py-1.5 rounded-full bg-blue-50 text-[#1E3A8A] text-sm font-semibold mb-4">
            What We Stand For
          </span>
          <h2 id="values-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">
            Our Core Values
          </h2>
          <p class="text-gray-500 max-w-xl mx-auto">
            These principles guide everything we do — from the stories we share to the community we build.
          </p>
        </div>

        <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-6 max-w-5xl mx-auto">
          <!-- Compassion -->
          <div class="value-card group">
            <div class="w-14 h-14 rounded-2xl bg-rose-100 flex items-center justify-center mb-5 group-hover:scale-110 transition-transform duration-300">
              <svg class="w-7 h-7 text-rose-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z" />
              </svg>
            </div>
            <h3 class="text-lg font-headings font-bold text-gray-900 mb-2">Compassion</h3>
            <p class="text-gray-500 text-sm leading-relaxed">
              We lead with empathy and understanding. Every story is met with kindness, and every voice is treated with the dignity it deserves.
            </p>
          </div>

          <!-- Community -->
          <div class="value-card group">
            <div class="w-14 h-14 rounded-2xl bg-blue-100 flex items-center justify-center mb-5 group-hover:scale-110 transition-transform duration-300">
              <svg class="w-7 h-7 text-[#1E3A8A]" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.656-.126-1.283-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.656.126-1.283.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0zm6 3a2 2 0 11-4 0 2 2 0 014 0zM7 10a2 2 0 11-4 0 2 2 0 014 0z" />
              </svg>
            </div>
            <h3 class="text-lg font-headings font-bold text-gray-900 mb-2">Community</h3>
            <p class="text-gray-500 text-sm leading-relaxed">
              We believe in the power of togetherness. No mother should walk alone — our community is built on mutual support, shared wisdom, and genuine connection.
            </p>
          </div>

          <!-- Trust -->
          <div class="value-card group">
            <div class="w-14 h-14 rounded-2xl bg-emerald-100 flex items-center justify-center mb-5 group-hover:scale-110 transition-transform duration-300">
              <svg class="w-7 h-7 text-emerald-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m5.618-4.016A11.955 11.955 0 0112 2.944a11.955 11.955 0 01-8.618 3.04A12.02 12.02 0 003 9c0 5.591 3.824 10.29 9 11.622 5.176-1.332 9-6.03 9-11.622 0-1.042-.133-2.052-.382-3.016z" />
              </svg>
            </div>
            <h3 class="text-lg font-headings font-bold text-gray-900 mb-2">Trust</h3>
            <p class="text-gray-500 text-sm leading-relaxed">
              Trust is our foundation. We safeguard every story and every personal detail with the utmost care. What's shared with us stays protected.
            </p>
          </div>

          <!-- Inclusion -->
          <div class="value-card group">
            <div class="w-14 h-14 rounded-2xl bg-purple-100 flex items-center justify-center mb-5 group-hover:scale-110 transition-transform duration-300">
              <svg class="w-7 h-7 text-purple-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3.055 11H5a2 2 0 012 2v1a2 2 0 002 2 2 2 0 012 2v2.945M8 3.935V5.5A2.5 2.5 0 0010.5 8h.5a2 2 0 012 2 2 2 0 104 0 2 2 0 012-2h1.064M15 20.488V18a2 2 0 012-2h3.064M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
            </div>
            <h3 class="text-lg font-headings font-bold text-gray-900 mb-2">Inclusion</h3>
            <p class="text-gray-500 text-sm leading-relaxed">
              Every mother's story matters — regardless of race, religion, orientation, or circumstance. Our platform is a home for all voices.
            </p>
          </div>

          <!-- Inspiration -->
          <div class="value-card group">
            <div class="w-14 h-14 rounded-2xl bg-amber-100 flex items-center justify-center mb-5 group-hover:scale-110 transition-transform duration-300">
              <svg class="w-7 h-7 text-[#F59E0B]" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z" />
              </svg>
            </div>
            <h3 class="text-lg font-headings font-bold text-gray-900 mb-2">Inspiration</h3>
            <p class="text-gray-500 text-sm leading-relaxed">
              We believe stories have the power to transform lives. Every experience shared plants a seed of hope in someone who needs it most.
            </p>
          </div>

          <!-- lg: last card centering — Resilience -->
          <div class="value-card group">
            <div class="w-14 h-14 rounded-2xl bg-indigo-100 flex items-center justify-center mb-5 group-hover:scale-110 transition-transform duration-300">
              <svg class="w-7 h-7 text-indigo-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
            </div>
            <h3 class="text-lg font-headings font-bold text-gray-900 mb-2">Resilience</h3>
            <p class="text-gray-500 text-sm leading-relaxed">
              We celebrate the strength it takes to rise every day. Resilience isn't just surviving — it's growing, thriving, and lifting others as you climb.
            </p>
          </div>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- HOW OUR PLATFORM WORKS                                       -->
    <!-- ============================================================ -->
    <section class="py-16 md:py-24 bg-gray-50" aria-labelledby="platform-heading">
      <div class="container-custom max-w-5xl">
        <div class="text-center mb-14">
          <span class="inline-block px-4 py-1.5 rounded-full bg-amber-50 text-[#F59E0B] text-sm font-semibold mb-4">
            The Process
          </span>
          <h2 id="platform-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">
            How Our Platform Works
          </h2>
          <p class="text-gray-500 max-w-xl mx-auto">
            Every story goes through a careful, respectful process to ensure quality and authenticity.
          </p>
        </div>

        <div class="relative">
          <!-- Connecting line -->
          <div class="hidden md:block absolute top-1/2 left-8 right-8 h-0.5 bg-gradient-to-r from-[#1E3A8A]/30 via-[#F59E0B]/50 to-emerald-500/30 -translate-y-1/2" aria-hidden="true" />

          <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-6">
            <!-- Step 1: Share -->
            <div class="platform-step group">
              <div class="w-14 h-14 rounded-2xl bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF] flex items-center justify-center mb-5 mx-auto group-hover:scale-110 transition-transform duration-300 shadow-lg shadow-blue-200/50 relative z-10">
                <span class="text-white font-bold text-xl">1</span>
              </div>
              <h3 class="font-headings font-bold text-gray-900 text-lg mb-2">Share Your Story</h3>
              <p class="text-gray-500 text-sm leading-relaxed">
                Fill out our submission form with your experience. You control your privacy — publish with your name or anonymously.
              </p>
            </div>

            <!-- Step 2: Review -->
            <div class="platform-step group">
              <div class="w-14 h-14 rounded-2xl bg-gradient-to-br from-[#F59E0B] to-[#FBBF24] flex items-center justify-center mb-5 mx-auto group-hover:scale-110 transition-transform duration-300 shadow-lg shadow-amber-200/50 relative z-10">
                <span class="text-white font-bold text-xl">2</span>
              </div>
              <h3 class="font-headings font-bold text-gray-900 text-lg mb-2">Review Process</h3>
              <p class="text-gray-500 text-sm leading-relaxed">
                Our editorial team carefully reviews your story for clarity and alignment with our community guidelines — usually within 3–5 days.
              </p>
            </div>

            <!-- Step 3: Approval -->
            <div class="platform-step group">
              <div class="w-14 h-14 rounded-2xl bg-gradient-to-br from-purple-500 to-purple-600 flex items-center justify-center mb-5 mx-auto group-hover:scale-110 transition-transform duration-300 shadow-lg shadow-purple-200/50 relative z-10">
                <span class="text-white font-bold text-xl">3</span>
              </div>
              <h3 class="font-headings font-bold text-gray-900 text-lg mb-2">Approval</h3>
              <p class="text-gray-500 text-sm leading-relaxed">
                Once approved, you'll receive a notification via email. Your story is now ready to be shared with the world.
              </p>
            </div>

            <!-- Step 4: Publication -->
            <div class="platform-step group">
              <div class="w-14 h-14 rounded-2xl bg-gradient-to-br from-emerald-500 to-emerald-600 flex items-center justify-center mb-5 mx-auto group-hover:scale-110 transition-transform duration-300 shadow-lg shadow-emerald-200/50 relative z-10">
                <span class="text-white font-bold text-xl">4</span>
              </div>
              <h3 class="font-headings font-bold text-gray-900 text-lg mb-2">Publication</h3>
              <p class="text-gray-500 text-sm leading-relaxed">
                Your story goes live on our platform, reaching thousands of readers — inspiring, healing, and connecting mothers worldwide.
              </p>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- IMPACT — Animated Counters                                   -->
    <!-- ============================================================ -->
    <section ref="impactSection" class="py-16 md:py-24 bg-white" aria-labelledby="impact-heading">
      <div class="container-custom">
        <div class="text-center mb-14">
          <span class="inline-block px-4 py-1.5 rounded-full bg-blue-50 text-[#1E3A8A] text-sm font-semibold mb-4">
            Growing Together
          </span>
          <h2 id="impact-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">
            Our Impact
          </h2>
          <p class="text-gray-500 max-w-xl mx-auto">
            Every number represents a real mother, a real story, and real change.
          </p>
        </div>

        <div class="grid grid-cols-2 lg:grid-cols-4 gap-5 max-w-4xl mx-auto">
          <div
            v-for="(stat, i) in impactStats"
            :key="i"
            class="impact-card"
            :class="stat.bgClass"
          >
            <div class="w-12 h-12 rounded-xl flex items-center justify-center mx-auto mb-4 group-hover:scale-110 transition-transform duration-300" :class="stat.iconBg">
              <svg class="w-6 h-6" :class="stat.iconColor" fill="none" stroke="currentColor" viewBox="0 0 24 24" v-html="stat.iconPath" />
            </div>
            <div class="text-3xl md:text-4xl font-bold font-headings mb-1" :class="stat.color">
              <span v-if="countersVisible">{{ animatedCounts[i] }}+</span>
              <span v-else>0+</span>
            </div>
            <div class="text-sm text-gray-500 font-medium">{{ stat.label }}</div>
          </div>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- COMMUNITY PROMISE                                            -->
    <!-- ============================================================ -->
    <section class="py-16 md:py-24 bg-gray-50" aria-labelledby="promise-heading">
      <div class="container-custom max-w-5xl">
        <div class="text-center mb-14">
          <span class="inline-block px-4 py-1.5 rounded-full bg-green-50 text-green-600 text-sm font-semibold mb-4">
            Our Commitment
          </span>
          <h2 id="promise-heading" class="text-3xl md:text-4xl font-headings font-bold text-gray-900 mb-3">
            Our Community Promise
          </h2>
          <p class="text-gray-500 max-w-xl mx-auto">
            We don't just host stories — we steward them. Here's our promise to every single mother who trusts us with her voice.
          </p>
        </div>

        <div class="grid grid-cols-1 sm:grid-cols-2 gap-6">
          <!-- Safety -->
          <div class="promise-card group">
            <div class="flex items-start gap-4">
              <div class="w-12 h-12 rounded-xl bg-blue-100 flex items-center justify-center flex-shrink-0 group-hover:scale-110 transition-transform duration-300">
                <svg class="w-6 h-6 text-[#1E3A8A]" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m5.618-4.016A11.955 11.955 0 0112 2.944a11.955 11.955 0 01-8.618 3.04A12.02 12.02 0 003 9c0 5.591 3.824 10.29 9 11.622 5.176-1.332 9-6.03 9-11.622 0-1.042-.133-2.052-.382-3.016z" />
                </svg>
              </div>
              <div>
                <h3 class="font-headings font-bold text-gray-900 text-lg mb-1.5">Safety First</h3>
                <p class="text-gray-500 text-sm leading-relaxed">
                  We maintain a zero-tolerance policy for harassment, hate speech, and harmful content. Our platform is actively moderated to ensure a safe space for every mother.
                </p>
              </div>
            </div>
          </div>

          <!-- Respect -->
          <div class="promise-card group">
            <div class="flex items-start gap-4">
              <div class="w-12 h-12 rounded-xl bg-purple-100 flex items-center justify-center flex-shrink-0 group-hover:scale-110 transition-transform duration-300">
                <svg class="w-6 h-6 text-purple-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M14 10h4.764a2 2 0 011.789 2.894l-3.5 7A2 2 0 0115.263 21h-4.017c-.163 0-.326-.02-.485-.06L7 20m7-10V5a2 2 0 00-2-2h-.095c-.5 0-.905.405-.905.905 0 .714-.211 1.412-.608 2.006L7 11v9m7-10h-2M7 20H5a2 2 0 01-2-2v-6a2 2 0 012-2h2.5" />
                </svg>
              </div>
              <div>
                <h3 class="font-headings font-bold text-gray-900 text-lg mb-1.5">Deep Respect</h3>
                <p class="text-gray-500 text-sm leading-relaxed">
                  Every story is handled with dignity. We respect your voice, your choices, and your boundaries — always.
                </p>
              </div>
            </div>
          </div>

          <!-- Privacy -->
          <div class="promise-card group">
            <div class="flex items-start gap-4">
              <div class="w-12 h-12 rounded-xl bg-emerald-100 flex items-center justify-center flex-shrink-0 group-hover:scale-110 transition-transform duration-300">
                <svg class="w-6 h-6 text-emerald-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 15v2m-6 4h12a2 2 0 002-2v-6a2 2 0 00-2-2H6a2 2 0 00-2 2v6a2 2 0 002 2zm10-10V7a4 4 0 00-8 0v4h8z" />
                </svg>
              </div>
              <div>
                <h3 class="font-headings font-bold text-gray-900 text-lg mb-1.5">Your Privacy, Protected</h3>
                <p class="text-gray-500 text-sm leading-relaxed">
                  You control how your identity is presented. Publish with your full name, first name only, or completely anonymously — it's always your choice.
                </p>
              </div>
            </div>
          </div>

          <!-- Authenticity -->
          <div class="promise-card group">
            <div class="flex items-start gap-4">
              <div class="w-12 h-12 rounded-xl bg-amber-100 flex items-center justify-center flex-shrink-0 group-hover:scale-110 transition-transform duration-300">
                <svg class="w-6 h-6 text-[#F59E0B]" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11.049 2.927c.3-.921 1.603-.921 1.902 0l1.519 4.674a1 1 0 00.95.69h4.915c.969 0 1.371 1.24.588 1.81l-3.976 2.888a1 1 0 00-.363 1.118l1.518 4.674c.3.922-.755 1.688-1.538 1.118l-3.976-2.888a1 1 0 00-1.176 0l-3.976 2.888c-.783.57-1.838-.197-1.538-1.118l1.518-4.674a1 1 0 00-.363-1.118l-3.976-2.888c-.784-.57-.38-1.81.588-1.81h4.914a1 1 0 00.951-.69l1.519-4.674z" />
                </svg>
              </div>
              <div>
                <h3 class="font-headings font-bold text-gray-900 text-lg mb-1.5">Authenticity Above All</h3>
                <p class="text-gray-500 text-sm leading-relaxed">
                  We celebrate real, unfiltered stories. We don't sensationalize or alter your truth — your voice remains yours, always.
                </p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- CALL TO ACTION                                               -->
    <!-- ============================================================ -->
    <section class="relative py-20 md:py-28 overflow-hidden bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF]">
      <div class="absolute inset-0 pointer-events-none" aria-hidden="true">
        <div class="absolute top-10 right-10 w-80 h-80 bg-amber-500/10 rounded-full blur-3xl" />
        <div class="absolute bottom-10 left-10 w-80 h-80 bg-purple-500/10 rounded-full blur-3xl" />
      </div>

      <div class="container-custom relative z-10 text-center max-w-3xl">
        <h2 class="text-3xl md:text-5xl font-headings font-bold text-white mb-5 leading-tight">
          Your Story Could Inspire<br class="hidden sm:block" /> Someone Today
        </h2>
        <p class="text-lg md:text-xl text-blue-200 leading-relaxed mb-10 max-w-2xl mx-auto">
          Every experience matters. When you share your journey, you light the path
          for another mother walking the same road. Be the voice someone needs to hear.
        </p>
        <div class="flex flex-col sm:flex-row justify-center gap-4">
          <router-link
            to="/share-your-story"
            class="group inline-flex items-center justify-center gap-2.5 px-8 py-4 bg-gradient-to-r from-[#F59E0B] to-[#FBBF24] text-[#1E3A8A] font-bold text-base rounded-2xl shadow-xl shadow-amber-200/50 hover:shadow-2xl hover:shadow-amber-200/60 hover:from-[#FBBF24] hover:to-[#F59E0B] transition-all duration-300 active:scale-[0.97] focus:outline-none focus-visible:ring-2 focus-visible:ring-[#F59E0B] focus-visible:ring-offset-4"
          >
            <svg class="w-5 h-5 transition-transform group-hover:rotate-12" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z" />
            </svg>
            Share Your Story
          </router-link>
          <router-link
            to="/contact"
            class="inline-flex items-center justify-center gap-2 px-8 py-4 bg-white/10 backdrop-blur-sm text-white font-bold text-base rounded-2xl border border-white/20 hover:bg-white hover:text-[#1E3A8A] transition-all duration-300 active:scale-[0.97] focus:outline-none focus-visible:ring-2 focus-visible:ring-white focus-visible:ring-offset-4"
          >
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z" />
            </svg>
            Contact Us
          </router-link>
        </div>
        <p class="text-blue-200/60 text-sm mt-8">Your privacy matters. Share only what you're comfortable with.</p>
      </div>
    </section>

    <PublicFooter />
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted, nextTick } from 'vue'
import PublicHeader from '@/components/layout/PublicHeader.vue'
import PublicFooter from '@/components/layout/PublicFooter.vue';


// ── Impact Stats ────────────────────────────────────────────────
const impactStats = [
  {
    label: 'Stories Shared',
    value: 1200,
    color: 'text-[#1E3A8A]',
    bgClass: 'bg-blue-50/50',
    iconColor: 'text-[#1E3A8A]',
    iconBg: 'bg-blue-100',
    iconPath: '<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 20H5a2 2 0 01-2-2V6a2 2 0 012-2h10a2 2 0 012 2v1m2 13a2 2 0 01-2-2V7m2 13a2 2 0 002-2V9a2 2 0 00-2-2h-2m-4-3H9M7 16h6M7 8h6v4H7V8z"/>'
  },
  {
    label: 'Podcast Episodes',
    value: 55,
    color: 'text-[#F59E0B]',
    bgClass: 'bg-amber-50/50',
    iconColor: 'text-[#F59E0B]',
    iconBg: 'bg-amber-100',
    iconPath: '<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19.615 3.184c-3.604-.246-11.631-.245-15.23 0-3.897.266-4.356 2.62-4.385 8.816.029 6.185.484 8.549 4.385 8.816 3.6.245 11.626.246 15.23 0 3.897-.266 4.356-2.62 4.385-8.816-.029-6.185-.484-8.549-4.385-8.816zm-10.615 12.816v-8l8 3.993-8 4.007z"/>'
  },
  {
    label: 'Countries Reached',
    value: 120,
    color: 'text-emerald-600',
    bgClass: 'bg-emerald-50/50',
    iconColor: 'text-emerald-600',
    iconBg: 'bg-emerald-100',
    iconPath: '<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3.055 11H5a2 2 0 012 2v1a2 2 0 002 2 2 2 0 012 2v2.945M8 3.935V5.5A2.5 2.5 0 0010.5 8h.5a2 2 0 012 2 2 2 0 104 0 2 2 0 012-2h1.064M15 20.488V18a2 2 0 012-2h3.064M21 12a9 9 0 11-18 0 9 9 0 0118 0z"/>'
  },
  {
    label: 'Mothers Inspired',
    value: 5000,
    color: 'text-purple-600',
    bgClass: 'bg-purple-50/50',
    iconColor: 'text-purple-600',
    iconBg: 'bg-purple-100',
    iconPath: '<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"/><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z"/>'
  }
]

const animatedCounts = ref([0, 0, 0, 0])
const countersVisible = ref(false)
let impactObserver = null

function animateCounters() {
  countersVisible.value = true
  impactStats.forEach((stat, i) => {
    const target = stat.value
    const duration = 2000
    const steps = 50
    const increment = target / steps
    let current = 0
    const timer = setInterval(() => {
      current += increment
      if (current >= target) {
        animatedCounts.value[i] = target
        clearInterval(timer)
      } else {
        animatedCounts.value[i] = Math.floor(current)
      }
    }, duration / steps)
  })
}

onMounted(async () => {
  await nextTick()
  const el = document.querySelector('.impact-card')
  if (el) {
    impactObserver = new IntersectionObserver((entries) => {
      if (entries[0].isIntersecting) {
        animateCounters()
        impactObserver.disconnect()
      }
    }, { threshold: 0.3 })
    impactObserver.observe(el)
  }
})

onUnmounted(() => {
  if (impactObserver) impactObserver.disconnect()
})
</script>

<style scoped>
/* ========== TIMELINE ========== */
.timeline-item {
  @apply relative flex flex-col md:flex-row items-start;
}
.timeline-content {
  @apply relative md:w-1/2 bg-white rounded-2xl p-6 border border-gray-100 shadow-sm;
  @apply hover:shadow-md transition-all duration-300;
}
.timeline-dot {
  @apply absolute top-6 w-4 h-4 rounded-full bg-[#1E3A8A] border-2 border-white shadow-md;
  @apply ring-2 ring-[#1E3A8A]/20;
}
.timeline-dot.current-dot {
  @apply bg-[#F59E0B] ring-[#F59E0B]/20 animate-pulse;
}
.timeline-year {
  @apply inline-block px-3 py-1 rounded-full text-xs font-bold text-[#1E3A8A] bg-blue-50 border border-blue-200 mb-3;
}

/* ========== MISSION & VISION CARDS ========== */
.mission-vision-card {
  @apply bg-white rounded-3xl p-8 md:p-10 border border-gray-100 shadow-lg;
  @apply hover:shadow-xl hover:-translate-y-1 transition-all duration-500;
}

/* ========== CORE VALUE CARDS ========== */
.value-card {
  @apply bg-white rounded-2xl p-6 border border-gray-100 shadow-sm;
  @apply hover:shadow-lg hover:-translate-y-1 transition-all duration-300;
}

/* ========== HOW IT WORKS — PLATFORM STEPS ========== */
.platform-step {
  @apply bg-white rounded-2xl p-6 border border-gray-100 shadow-sm text-center;
  @apply hover:shadow-lg hover:-translate-y-1 transition-all duration-300;
}

/* ========== IMPACT CARDS ========== */
.impact-card {
  @apply rounded-2xl p-6 md:p-8 text-center border border-gray-100;
  @apply hover:shadow-lg hover:-translate-y-1 transition-all duration-300;
}

/* ========== COMMUNITY PROMISE CARDS ========== */
.promise-card {
  @apply bg-white rounded-2xl p-6 md:p-8 border border-gray-100 shadow-sm;
  @apply hover:shadow-lg hover:-translate-y-1 transition-all duration-300;
}

/* ========== ACCESSIBILITY ========== */
*:focus-visible {
  outline: none;
}
</style>
