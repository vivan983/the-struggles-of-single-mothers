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
        <div class="absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 w-[600px] h-[600px] rounded-full bg-white/[0.03] blur-3xl" />
        <!-- Subtle grid pattern -->
        <div
          class="absolute inset-0 opacity-[0.04]"
          style="background-image: radial-gradient(circle, #fff 1px, transparent 1px); background-size: 32px 32px;"
        />
      </div>

      <div class="container-custom relative z-10 text-center">
        <!-- Badge -->
        <div class="inline-flex items-center gap-2 px-4 py-1.5 rounded-full bg-white/10 border border-white/15 text-white/90 text-sm font-medium mb-6 animate-fade-in-up backdrop-blur-sm">
          <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z" />
          </svg>
          Get in Touch
        </div>

        <h1
          id="hero-heading"
          class="text-4xl sm:text-5xl md:text-6xl font-headings font-bold text-white mb-6 leading-tight animate-fade-in-up animation-delay-200"
        >
          Contact <span class="text-[#F59E0B]">Us</span>
        </h1>
        <p
          class="text-lg md:text-xl text-blue-200 max-w-2xl mx-auto leading-relaxed animate-fade-in-up animation-delay-300"
        >
          We're here to listen, collaborate, and grow together. Whether you want to share your story,
          explore a partnership, or simply say hello — your voice matters to us.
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
    <!-- CONTACT CARDS                                                -->
    <!-- ============================================================ -->
    <section class="py-16 md:py-20 bg-gray-50" aria-labelledby="contact-channels-heading">
      <div class="container-custom">
        <div class="text-center mb-12">
          <h2 id="contact-channels-heading" class="section-title">Reach Out to Us</h2>
          <p class="section-subtitle mx-auto">Choose the channel that works best for you. We respond within 24 hours.</p>
        </div>

        <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-6 lg:gap-8">
          <!-- Email Card -->
          <a
            href="mailto:hello@ssmstories.org"
            class="group card p-6 md:p-8 text-center hover:-translate-y-1.5 focus:outline-none focus-visible:ring-2 focus-visible:ring-[#1E3A8A] focus-visible:ring-offset-4"
            aria-label="Email us at hello@ssmstories.org"
          >
            <div class="w-14 h-14 mx-auto mb-5 rounded-2xl bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF] flex items-center justify-center shadow-lg shadow-blue-200/50 group-hover:shadow-blue-300/60 group-hover:scale-110 transition-all duration-300">
              <svg class="w-6 h-6 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z" />
              </svg>
            </div>
            <h3 class="text-lg font-headings font-bold text-dark mb-2">Email</h3>
            <p class="text-gray-500 text-sm break-all">hello@ssmstories.org</p>
            <span class="inline-block mt-3 text-xs font-semibold text-[#1E3A8A] group-hover:underline">
              Send Email &rarr;
            </span>
          </a>

          <!-- WhatsApp Card -->
          <a
            href="https://wa.me/250726268780"
            target="_blank"
            rel="noopener noreferrer"
            class="group card p-6 md:p-8 text-center hover:-translate-y-1.5 focus:outline-none focus-visible:ring-2 focus-visible:ring-[#1E3A8A] focus-visible:ring-offset-4"
            aria-label="Chat with us on WhatsApp at +250 726 268 780"
          >
            <div class="w-14 h-14 mx-auto mb-5 rounded-2xl bg-gradient-to-br from-green-500 to-green-600 flex items-center justify-center shadow-lg shadow-green-200/50 group-hover:shadow-green-300/60 group-hover:scale-110 transition-all duration-300">
              <svg class="w-6 h-6 text-white" fill="currentColor" viewBox="0 0 24 24">
                <path d="M17.472 14.382c-.297-.149-1.758-.867-2.03-.967-.273-.099-.471-.148-.67.15-.197.297-.767.966-.94 1.164-.173.199-.347.223-.644.075-.297-.15-1.255-.463-2.39-1.475-.883-.788-1.48-1.761-1.653-2.059-.173-.297-.018-.458.13-.606.134-.133.298-.347.446-.52.149-.174.198-.298.298-.497.099-.198.05-.371-.025-.52-.075-.149-.669-1.612-.916-2.207-.242-.579-.487-.5-.669-.51-.173-.008-.371-.01-.57-.01-.198 0-.52.074-.792.372-.272.297-1.04 1.016-1.04 2.479 0 1.462 1.065 2.875 1.213 3.074.149.198 2.096 3.2 5.077 4.487.709.306 1.262.489 1.694.625.712.227 1.36.195 1.871.118.571-.085 1.758-.719 2.006-1.413.248-.694.248-1.289.173-1.413-.074-.124-.272-.198-.57-.347m-5.421 7.403h-.004a9.87 9.87 0 01-5.031-1.378l-.361-.214-3.741.982.998-3.648-.235-.374a9.86 9.86 0 01-1.51-5.26c.001-5.45 4.436-9.884 9.888-9.884 2.64 0 5.122 1.03 6.988 2.898a9.825 9.825 0 012.893 6.994c-.003 5.45-4.437 9.884-9.885 9.884m8.413-18.297A11.815 11.815 0 0012.05 0C5.495 0 .16 5.335.157 11.892c0 2.096.547 4.142 1.588 5.945L.057 24l6.305-1.654a11.882 11.882 0 005.683 1.448h.005c6.554 0 11.89-5.335 11.893-11.893a11.821 11.821 0 00-3.48-8.413z"/>
              </svg>
            </div>
            <h3 class="text-lg font-headings font-bold text-dark mb-2">WhatsApp</h3>
            <p class="text-gray-500 text-sm">+250 726 268 780</p>
            <span class="inline-block mt-3 text-xs font-semibold text-green-600 group-hover:underline">
              Start Chat &rarr;
            </span>
          </a>

          <!-- Instagram Card -->
          <a
            href="https://www.instagram.com/nolinda_belle"
            target="_blank"
            rel="noopener noreferrer"
            class="group card p-6 md:p-8 text-center hover:-translate-y-1.5 focus:outline-none focus-visible:ring-2 focus-visible:ring-[#1E3A8A] focus-visible:ring-offset-4"
            aria-label="Follow us on Instagram at nolinda_belle"
          >
            <div class="w-14 h-14 mx-auto mb-5 rounded-2xl bg-gradient-to-br from-pink-500 via-purple-500 to-orange-400 flex items-center justify-center shadow-lg shadow-pink-200/50 group-hover:shadow-pink-300/60 group-hover:scale-110 transition-all duration-300">
              <svg class="w-6 h-6 text-white" fill="currentColor" viewBox="0 0 24 24">
                <path d="M12 2.163c3.204 0 3.584.012 4.85.07 3.252.148 4.771 1.691 4.919 4.919.058 1.265.069 1.645.069 4.849 0 3.205-.012 3.584-.069 4.849-.149 3.225-1.664 4.771-4.919 4.919-1.266.058-1.644.07-4.85.07-3.204 0-3.584-.012-4.849-.07-3.26-.149-4.771-1.699-4.919-4.92-.058-1.265-.07-1.644-.07-4.849 0-3.204.013-3.583.07-4.849.149-3.227 1.664-4.771 4.919-4.919 1.266-.057 1.645-.069 4.849-.069zM12 0C8.741 0 8.333.014 7.053.072 2.695.272.273 2.69.073 7.052.014 8.333 0 8.741 0 12c0 3.259.014 3.668.072 4.948.2 4.358 2.618 6.78 6.98 6.98C8.333 23.986 8.741 24 12 24c3.259 0 3.668-.014 4.948-.072 4.354-.2 6.782-2.618 6.979-6.98.059-1.28.073-1.689.073-4.948 0-3.259-.014-3.667-.072-4.947-.196-4.354-2.617-6.78-6.979-6.98C15.668.014 15.259 0 12 0zm0 5.838a6.162 6.162 0 100 12.324 6.162 6.162 0 000-12.324zM12 16a4 4 0 110-8 4 4 0 010 8zm6.406-11.845a1.44 1.44 0 100 2.881 1.44 1.44 0 000-2.881z"/>
              </svg>
            </div>
            <h3 class="text-lg font-headings font-bold text-dark mb-2">Instagram</h3>
            <p class="text-gray-500 text-sm">@nolinda_belle</p>
            <span class="inline-block mt-3 text-xs font-semibold text-pink-600 group-hover:underline">
              Follow Us &rarr;
            </span>
          </a>

          <!-- X (Twitter) Card -->
          <a
            href="#"
            class="group card p-6 md:p-8 text-center hover:-translate-y-1.5 focus:outline-none focus-visible:ring-2 focus-visible:ring-primary focus-visible:ring-offset-4 opacity-75 hover:opacity-100"
            aria-label="X (Twitter) account coming soon"
            @click.prevent
          >
            <div class="w-14 h-14 mx-auto mb-5 rounded-2xl bg-gradient-to-br from-gray-700 to-gray-900 flex items-center justify-center shadow-lg shadow-gray-300/50 group-hover:shadow-gray-400/60 group-hover:scale-110 transition-all duration-300">
              <svg class="w-5 h-5 text-white" fill="currentColor" viewBox="0 0 24 24">
                <path d="M18.244 2.25h3.308l-7.227 8.26 8.502 11.24H16.17l-5.214-6.817L4.99 21.75H1.68l7.73-8.835L1.254 2.25H8.08l4.713 6.231zm-1.161 17.52h1.833L7.084 4.126H5.117z"/>
              </svg>
            </div>
            <h3 class="text-lg font-headings font-bold text-dark mb-2">X (Twitter)</h3>
            <p class="text-gray-400 text-sm italic">Coming soon</p>
            <span class="inline-block mt-3 text-xs font-semibold text-gray-400">
              Stay Tuned
            </span>
          </a>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- CONTACT FORM SECTION                                         -->
    <!-- ============================================================ -->
    <section class="py-16 md:py-20 bg-white" aria-labelledby="form-heading">
      <div class="container-custom">
        <div class="grid grid-cols-1 lg:grid-cols-5 gap-12 lg:gap-16 items-start max-w-6xl mx-auto">
          <!-- Left: Illustration / Info -->
          <div class="lg:col-span-2">
            <h2 id="form-heading" class="section-title mb-4">Send Us a Message</h2>
            <p class="text-gray-600 mb-8 leading-relaxed">
              Fill out the form and our team will get back to you within 24 hours.
              Every message is read by a real person who cares.
            </p>

            <!-- Quick info -->
            <div class="space-y-5">
              <div class="flex items-start gap-3">
                <div class="w-9 h-9 rounded-lg bg-blue-50 flex items-center justify-center flex-shrink-0 mt-0.5">
                  <svg class="w-4 h-4 text-[#1E3A8A]" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
                  </svg>
                </div>
                <div>
                  <h4 class="font-semibold text-dark text-sm">Fast Response</h4>
                  <p class="text-gray-500 text-sm">We typically reply within 24 hours on business days.</p>
                </div>
              </div>

              <div class="flex items-start gap-3">
                <div class="w-9 h-9 rounded-lg bg-green-50 flex items-center justify-center flex-shrink-0 mt-0.5">
                  <svg class="w-4 h-4 text-green-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m5.618-4.016A11.955 11.955 0 0112 2.944a11.955 11.955 0 01-8.618 3.04A12.02 12.02 0 003 9c0 5.591 3.824 10.29 9 11.622 5.176-1.332 9-6.03 9-11.622 0-1.042-.133-2.052-.382-3.016z" />
                  </svg>
                </div>
                <div>
                  <h4 class="font-semibold text-dark text-sm">100% Confidential</h4>
                  <p class="text-gray-500 text-sm">Your information is never shared without your permission.</p>
                </div>
              </div>

              <div class="flex items-start gap-3">
                <div class="w-9 h-9 rounded-lg bg-amber-50 flex items-center justify-center flex-shrink-0 mt-0.5">
                  <svg class="w-4 h-4 text-[#F59E0B]" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.656-.126-1.283-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.656.126-1.283.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0zm6 3a2 2 0 11-4 0 2 2 0 014 0zM7 10a2 2 0 11-4 0 2 2 0 014 0z" />
                  </svg>
                </div>
                <div>
                  <h4 class="font-semibold text-dark text-sm">Real Human Support</h4>
                  <p class="text-gray-500 text-sm">No bots. No auto-replies. Just real people who genuinely care.</p>
                </div>
              </div>
            </div>
          </div>

          <!-- Right: Contact Form -->
          <div class="lg:col-span-3">
            <!-- Success State -->
            <div v-if="sent" class="card p-10 text-center bg-green-50/50 border border-green-200">
              <div class="w-20 h-20 mx-auto mb-6 rounded-full bg-green-100 flex items-center justify-center">
                <svg class="w-10 h-10 text-green-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7" />
                </svg>
              </div>
              <h2 class="text-2xl font-headings font-bold text-dark mb-2">Message Sent Successfully!</h2>
              <p class="text-gray-600 mb-8 max-w-md mx-auto">
                Thank you for reaching out. We've received your message and will respond as soon as possible — usually within 24 hours.
              </p>
              <button
                type="button"
                class="inline-flex items-center justify-center gap-2 px-6 py-3 bg-[#1E3A8A] text-white font-semibold rounded-xl shadow-lg shadow-blue-900/20 hover:bg-[#1E40AF] hover:shadow-xl transition-all duration-300 active:scale-[0.97]"
                @click="resetForm"
              >
                Send Another Message
              </button>
            </div>

            <!-- Form -->
            <form
              v-else
              @submit.prevent="sendMessage"
              class="card p-6 sm:p-8 lg:p-10"
              novalidate
            >
              <div class="space-y-6">
                <!-- Full Name -->
                <div>
                  <label for="fullName" class="block text-sm font-semibold text-dark mb-2">
                    Full Name <span class="text-red-500">*</span>
                  </label>
                  <div class="relative">
                    <div class="absolute inset-y-0 left-0 pl-3.5 flex items-center pointer-events-none">
                      <svg class="w-5 h-5 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z" />
                      </svg>
                    </div>
                    <input
                      id="fullName"
                      v-model="form.fullName"
                      required
                      type="text"
                      class="w-full pl-10 pr-4 py-3 border border-gray-300 rounded-xl focus:ring-2 focus:ring-[#1E3A8A]/20 focus:border-[#1E3A8A] outline-none transition-shadow duration-200 text-dark placeholder-gray-400 bg-gray-50 focus:bg-white"
                      :class="{ 'border-red-400 focus:ring-red-400': errors.fullName }"
                      placeholder="Your full name"
                      @input="errors.fullName = ''"
                    />
                  </div>
                  <p v-if="errors.fullName" class="text-red-500 text-xs mt-1.5">{{ errors.fullName }}</p>
                </div>

                <!-- Email Address -->
                <div>
                  <label for="email" class="block text-sm font-semibold text-dark mb-2">
                    Email Address <span class="text-red-500">*</span>
                  </label>
                  <div class="relative">
                    <div class="absolute inset-y-0 left-0 pl-3.5 flex items-center pointer-events-none">
                      <svg class="w-5 h-5 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z" />
                      </svg>
                    </div>
                    <input
                      id="email"
                      v-model="form.email"
                      required
                      type="email"
                      class="w-full pl-10 pr-4 py-3 border border-gray-300 rounded-xl focus:ring-2 focus:ring-[#1E3A8A]/20 focus:border-[#1E3A8A] outline-none transition-shadow duration-200 text-dark placeholder-gray-400 bg-gray-50 focus:bg-white"
                      :class="{ 'border-red-400 focus:ring-red-400': errors.email }"
                      placeholder="your@email.com"
                      @input="errors.email = ''"
                    />
                  </div>
                  <p v-if="errors.email" class="text-red-500 text-xs mt-1.5">{{ errors.email }}</p>
                </div>

                <!-- Subject -->
                <div>
                  <label for="subject" class="block text-sm font-semibold text-dark mb-2">
                    Subject <span class="text-red-500">*</span>
                  </label>
                  <div class="relative">
                    <div class="absolute inset-y-0 left-0 pl-3.5 flex items-center pointer-events-none">
                      <svg class="w-5 h-5 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 7h.01M7 3h5c.512 0 1.024.195 1.414.586l7 7a2 2 0 010 2.828l-7 7a2 2 0 01-2.828 0l-7-7A1.994 1.994 0 013 12V7a4 4 0 014-4z" />
                      </svg>
                    </div>
                    <input
                      id="subject"
                      v-model="form.subject"
                      required
                      type="text"
                      class="w-full pl-10 pr-4 py-3 border border-gray-300 rounded-xl focus:ring-2 focus:ring-[#1E3A8A]/20 focus:border-[#1E3A8A] outline-none transition-shadow duration-200 text-dark placeholder-gray-400 bg-gray-50 focus:bg-white"
                      :class="{ 'border-red-400 focus:ring-red-400': errors.subject }"
                      placeholder="What is this about?"
                      @input="errors.subject = ''"
                    />
                  </div>
                  <p v-if="errors.subject" class="text-red-500 text-xs mt-1.5">{{ errors.subject }}</p>
                </div>

                <!-- Message -->
                <div>
                  <label for="message" class="block text-sm font-semibold text-dark mb-2">
                    Message <span class="text-red-500">*</span>
                  </label>
                  <textarea
                    id="message"
                    v-model="form.message"
                    required
                    rows="5"
                    class="w-full px-4 py-3 border border-gray-300 rounded-xl focus:ring-2 focus:ring-[#1E3A8A]/20 focus:border-[#1E3A8A] outline-none transition-shadow duration-200 text-dark placeholder-gray-400 bg-gray-50 focus:bg-white resize-y min-h-[120px]"
                    :class="{ 'border-red-400 focus:ring-red-400': errors.message }"
                    placeholder="Tell us how we can help..."
                    @input="errors.message = ''"
                  ></textarea>
                  <div class="flex justify-between items-center mt-1.5">
                    <p v-if="errors.message" class="text-red-500 text-xs">{{ errors.message }}</p>
                    <span v-else class="text-xs text-gray-400">&nbsp;</span>
                    <span class="text-xs text-gray-400">{{ form.message.length }}/2000</span>
                  </div>
                </div>

                <!-- Submit Button -->
                <button
                  type="submit"
                  :disabled="sending"
                  class="w-full py-3.5 px-6 bg-gradient-to-r from-[#F59E0B] to-[#FBBF24] text-[#1E3A8A] font-bold rounded-xl shadow-lg shadow-amber-200/50 hover:shadow-xl hover:shadow-amber-200/70 hover:from-[#FBBF24] hover:to-[#F59E0B] disabled:opacity-60 disabled:cursor-not-allowed transition-all duration-300 flex items-center justify-center gap-3 focus:outline-none focus-visible:ring-2 focus-visible:ring-[#F59E0B] focus-visible:ring-offset-2 active:scale-[0.97]"
                >
                  <svg
                    v-if="sending"
                    class="w-5 h-5 animate-spin"
                    fill="none"
                    viewBox="0 0 24 24"
                  >
                    <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4" />
                    <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z" />
                  </svg>
                  {{ sending ? 'Sending...' : 'Send Message' }}
                </button>
              </div>
            </form>
          </div>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- WHY CONTACT US                                               -->
    <!-- ============================================================ -->
    <section class="py-16 md:py-20 bg-gray-50" aria-labelledby="why-contact-heading">
      <div class="container-custom">
        <div class="text-center mb-12">
          <span class="inline-block px-4 py-1.5 rounded-full bg-blue-50 text-[#1E3A8A] text-sm font-semibold mb-4">
            Your Voice Matters
          </span>
          <h2 id="why-contact-heading" class="section-title">Why Contact Us?</h2>
          <p class="section-subtitle mx-auto">
            Every message helps us build a stronger, more supportive community for single mothers worldwide.
          </p>
        </div>

        <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-6 lg:gap-8 max-w-5xl mx-auto">
          <!-- Share Your Story -->
          <div class="card p-6 text-center sm:text-left hover:-translate-y-1">
            <div class="w-12 h-12 rounded-xl bg-blue-100 flex items-center justify-center mb-4 mx-auto sm:mx-0">
              <svg class="w-6 h-6 text-[#1E3A8A]" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z" />
              </svg>
            </div>
            <h3 class="font-headings font-bold text-dark mb-2">Share Your Story</h3>
            <p class="text-gray-500 text-sm leading-relaxed">
              Your journey matters. Share your experience as a single mother and inspire others who may be walking a similar path.
            </p>
          </div>

          <!-- Partnerships -->
          <div class="card p-6 text-center sm:text-left hover:-translate-y-1">
            <div class="w-12 h-12 rounded-xl bg-blue-100 flex items-center justify-center mb-4 mx-auto sm:mx-0">
              <svg class="w-6 h-6 text-blue-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 13.255A23.931 23.931 0 0112 15c-3.183 0-6.22-.62-9-1.745M16 6V4a2 2 0 00-2-2h-4a2 2 0 00-2 2v2m4 6h.01M5 20h14a2 2 0 002-2V8a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z" />
              </svg>
            </div>
            <h3 class="font-headings font-bold text-dark mb-2">Partnerships</h3>
            <p class="text-gray-500 text-sm leading-relaxed">
              Let's work together. We welcome NGOs, businesses, and community organizations that share our mission.
            </p>
          </div>

          <!-- Sponsorships -->
          <div class="card p-6 text-center sm:text-left hover:-translate-y-1">
            <div class="w-12 h-12 rounded-xl bg-amber-100 flex items-center justify-center mb-4 mx-auto sm:mx-0">
              <svg class="w-6 h-6 text-[#F59E0B]" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8c-1.657 0-3 .895-3 2s1.343 2 3 2 3 .895 3 2-1.343 2-3 2m0-8c1.11 0 2.08.402 2.599 1M12 8V7m0 1v8m0 0v1m0-1c-1.11 0-2.08-.402-2.599-1M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
            </div>
            <h3 class="font-headings font-bold text-dark mb-2">Sponsorships</h3>
            <p class="text-gray-500 text-sm leading-relaxed">
              Support our initiatives through sponsorship. Help us provide resources, education, and opportunities to single mothers.
            </p>
          </div>

          <!-- Media Inquiries -->
          <div class="card p-6 text-center sm:text-left hover:-translate-y-1">
            <div class="w-12 h-12 rounded-xl bg-rose-100 flex items-center justify-center mb-4 mx-auto sm:mx-0">
              <svg class="w-6 h-6 text-rose-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 20H5a2 2 0 01-2-2V6a2 2 0 012-2h10a2 2 0 012 2v1m2 13a2 2 0 01-2-2V7m2 13a2 2 0 002-2V9a2 2 0 00-2-2h-2m-4-3H9M7 16h6M7 8h6v4H7V8z" />
              </svg>
            </div>
            <h3 class="font-headings font-bold text-dark mb-2">Media Inquiries</h3>
            <p class="text-gray-500 text-sm leading-relaxed">
              Journalists and content creators: reach out for interviews, press materials, and feature opportunities.
            </p>
          </div>

          <!-- General Support -->
          <div class="card p-6 text-center sm:text-left hover:-translate-y-1">
            <div class="w-12 h-12 rounded-xl bg-emerald-100 flex items-center justify-center mb-4 mx-auto sm:mx-0">
              <svg class="w-6 h-6 text-emerald-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M18.364 5.636l-3.536 3.536m0 5.656l3.536 3.536M9.172 9.172L5.636 5.636m3.536 9.192l-3.536 3.536M21 12a9 9 0 11-18 0 9 9 0 0118 0zm-5 0a4 4 0 11-8 0 4 4 0 018 0z" />
              </svg>
            </div>
            <h3 class="font-headings font-bold text-dark mb-2">General Support</h3>
            <p class="text-gray-500 text-sm leading-relaxed">
              Questions, suggestions, or just need someone to talk to? We're here for you — no ask is too small.
            </p>
          </div>

          <!-- lg: last card centering -->
          <div class="card p-6 text-center sm:text-left hover:-translate-y-1">
            <div class="w-12 h-12 rounded-xl bg-indigo-100 flex items-center justify-center mb-4 mx-auto sm:mx-0">
              <svg class="w-6 h-6 text-indigo-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z" />
              </svg>
            </div>
            <h3 class="font-headings font-bold text-dark mb-2">Volunteer With Us</h3>
            <p class="text-gray-500 text-sm leading-relaxed">
              Join our mission as a volunteer. Contribute your skills, time, and compassion to make a lasting difference.
            </p>
          </div>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- FAQ ACCORDION                                                -->
    <!-- ============================================================ -->
    <section class="py-16 md:py-20 bg-white" aria-labelledby="faq-heading">
      <div class="container-custom max-w-3xl">
        <div class="text-center mb-12">
          <span class="inline-block px-4 py-1.5 rounded-full bg-amber-50 text-[#F59E0B] text-sm font-semibold mb-4">
            Quick Answers
          </span>
          <h2 id="faq-heading" class="section-title">Frequently Asked Questions</h2>
          <p class="section-subtitle mx-auto">
            Find answers to common questions. If you don't see what you're looking for, send us a message.
          </p>
        </div>

        <div class="space-y-3">
          <div
            v-for="(faq, index) in faqs"
            :key="index"
            class="border border-gray-200 rounded-xl overflow-hidden transition-all duration-300"
            :class="{ 'border-[#1E3A8A]/20 shadow-md shadow-[#1E3A8A]/5 bg-blue-50/20': openFaq === index }"
          >
            <button
              type="button"
              class="w-full flex items-center justify-between gap-4 px-5 py-4 sm:px-6 sm:py-5 text-left focus:outline-none focus-visible:ring-2 focus-visible:ring-[#1E3A8A] focus-visible:ring-inset rounded-xl transition-colors duration-200"
              :class="{ 'bg-blue-50/30': openFaq === index }"
              :aria-expanded="openFaq === index"
              :aria-controls="`faq-panel-${index}`"
              @click="toggleFaq(index)"
            >
              <span class="font-headings font-semibold text-dark pr-4 text-sm sm:text-base">
                {{ faq.question }}
              </span>
              <svg
                class="w-5 h-5 flex-shrink-0 text-gray-400 transition-transform duration-300"
                :class="{ 'rotate-180 text-[#1E3A8A]': openFaq === index }"
                fill="none"
                stroke="currentColor"
                viewBox="0 0 24 24"
              >
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2.5" d="M19 9l-7 7-7-7" />
              </svg>
            </button>

            <transition
              enter-active-class="transition-all duration-300 ease-out"
              enter-from-class="opacity-0 max-h-0"
              enter-to-class="opacity-100 max-h-[500px]"
              leave-active-class="transition-all duration-200 ease-in"
              leave-from-class="opacity-100 max-h-[500px]"
              leave-to-class="opacity-0 max-h-0"
            >
              <div
                v-show="openFaq === index"
                :id="`faq-panel-${index}`"
                role="region"
                :aria-labelledby="`faq-btn-${index}`"
                class="overflow-hidden"
              >
                <div class="px-5 pb-5 sm:px-6 sm:pb-6 text-gray-600 leading-relaxed text-sm sm:text-base">
                  {{ faq.answer }}
                </div>
              </div>
            </transition>
          </div>
        </div>
      </div>
    </section>

    <!-- ============================================================ -->
    <!-- SOCIAL MEDIA BAR                                             -->
    <!-- ============================================================ -->
    <section class="py-12 md:py-16 bg-gradient-to-br from-[#1E3A8A] to-[#1E40AF]" aria-labelledby="social-heading">
      <div class="container-custom text-center">
        <h2 id="social-heading" class="text-2xl md:text-3xl font-headings font-bold text-white mb-2">
          Stay Connected
        </h2>
        <p class="text-white/70 mb-10 max-w-md mx-auto">
          Follow us on social media to stay updated with the latest stories, events, and community highlights.
        </p>

        <div class="flex flex-wrap items-center justify-center gap-4">
          <!-- Instagram -->
          <a
            href="https://www.instagram.com/nolinda_belle"
            target="_blank"
            rel="noopener noreferrer"
            class="group flex items-center gap-3 px-6 py-3.5 rounded-2xl bg-white/10 backdrop-blur-sm border border-white/15 text-white hover:bg-white hover:text-pink-600 transition-all duration-300 hover:shadow-xl hover:-translate-y-1 focus:outline-none focus-visible:ring-2 focus-visible:ring-white focus-visible:ring-offset-2 focus-visible:ring-offset-[#1E3A8A]"
            aria-label="Follow us on Instagram"
          >
            <svg class="w-5 h-5 transition-colors duration-300" fill="currentColor" viewBox="0 0 24 24">
              <path d="M12 2.163c3.204 0 3.584.012 4.85.07 3.252.148 4.771 1.691 4.919 4.919.058 1.265.069 1.645.069 4.849 0 3.205-.012 3.584-.069 4.849-.149 3.225-1.664 4.771-4.919 4.919-1.266.058-1.644.07-4.85.07-3.204 0-3.584-.012-4.849-.07-3.26-.149-4.771-1.699-4.919-4.92-.058-1.265-.07-1.644-.07-4.849 0-3.204.013-3.583.07-4.849.149-3.227 1.664-4.771 4.919-4.919 1.266-.057 1.645-.069 4.849-.069zM12 0C8.741 0 8.333.014 7.053.072 2.695.272.273 2.69.073 7.052.014 8.333 0 8.741 0 12c0 3.259.014 3.668.072 4.948.2 4.358 2.618 6.78 6.98 6.98C8.333 23.986 8.741 24 12 24c3.259 0 3.668-.014 4.948-.072 4.354-.2 6.782-2.618 6.979-6.98.059-1.28.073-1.689.073-4.948 0-3.259-.014-3.667-.072-4.947-.196-4.354-2.617-6.78-6.979-6.98C15.668.014 15.259 0 12 0zm0 5.838a6.162 6.162 0 100 12.324 6.162 6.162 0 000-12.324zM12 16a4 4 0 110-8 4 4 0 010 8zm6.406-11.845a1.44 1.44 0 100 2.881 1.44 1.44 0 000-2.881z"/>
            </svg>
            <span class="font-semibold text-sm">Instagram</span>
          </a>

          <!-- WhatsApp -->
          <a
            href="https://wa.me/250726268780"
            target="_blank"
            rel="noopener noreferrer"
            class="group flex items-center gap-3 px-6 py-3.5 rounded-2xl bg-white/10 backdrop-blur-sm border border-white/15 text-white hover:bg-white hover:text-green-600 transition-all duration-300 hover:shadow-xl hover:-translate-y-1 focus:outline-none focus-visible:ring-2 focus-visible:ring-white focus-visible:ring-offset-2 focus-visible:ring-offset-[#1E3A8A]"
            aria-label="Chat with us on WhatsApp"
          >
            <svg class="w-5 h-5 transition-colors duration-300" fill="currentColor" viewBox="0 0 24 24">
              <path d="M17.472 14.382c-.297-.149-1.758-.867-2.03-.967-.273-.099-.471-.148-.67.15-.197.297-.767.966-.94 1.164-.173.199-.347.223-.644.075-.297-.15-1.255-.463-2.39-1.475-.883-.788-1.48-1.761-1.653-2.059-.173-.297-.018-.458.13-.606.134-.133.298-.347.446-.52.149-.174.198-.298.298-.497.099-.198.05-.371-.025-.52-.075-.149-.669-1.612-.916-2.207-.242-.579-.487-.5-.669-.51-.173-.008-.371-.01-.57-.01-.198 0-.52.074-.792.372-.272.297-1.04 1.016-1.04 2.479 0 1.462 1.065 2.875 1.213 3.074.149.198 2.096 3.2 5.077 4.487.709.306 1.262.489 1.694.625.712.227 1.36.195 1.871.118.571-.085 1.758-.719 2.006-1.413.248-.694.248-1.289.173-1.413-.074-.124-.272-.198-.57-.347m-5.421 7.403h-.004a9.87 9.87 0 01-5.031-1.378l-.361-.214-3.741.982.998-3.648-.235-.374a9.86 9.86 0 01-1.51-5.26c.001-5.45 4.436-9.884 9.888-9.884 2.64 0 5.122 1.03 6.988 2.898a9.825 9.825 0 012.893 6.994c-.003 5.45-4.437 9.884-9.885 9.884m8.413-18.297A11.815 11.815 0 0012.05 0C5.495 0 .16 5.335.157 11.892c0 2.096.547 4.142 1.588 5.945L.057 24l6.305-1.654a11.882 11.882 0 005.683 1.448h.005c6.554 0 11.89-5.335 11.893-11.893a11.821 11.821 0 00-3.48-8.413z"/>
            </svg>
            <span class="font-semibold text-sm">WhatsApp</span>
          </a>

          <!-- X (Twitter) -->
          <a
            href="#"
            class="group flex items-center gap-3 px-6 py-3.5 rounded-2xl bg-white/10 backdrop-blur-sm border border-white/15 text-white hover:bg-white hover:text-gray-900 transition-all duration-300 hover:shadow-xl hover:-translate-y-1 focus:outline-none focus-visible:ring-2 focus-visible:ring-white focus-visible:ring-offset-2 focus-visible:ring-offset-[#1E3A8A] opacity-70 hover:opacity-100"
            aria-label="X (Twitter) — coming soon"
            @click.prevent
          >
            <svg class="w-5 h-5 transition-colors duration-300" fill="currentColor" viewBox="0 0 24 24">
              <path d="M18.244 2.25h3.308l-7.227 8.26 8.502 11.24H16.17l-5.214-6.817L4.99 21.75H1.68l7.73-8.835L1.254 2.25H8.08l4.713 6.231zm-1.161 17.52h1.833L7.084 4.126H5.117z"/>
            </svg>
            <span class="font-semibold text-sm">X (Twitter)</span>
          </a>

          <!-- YouTube -->
          <a
            href="https://www.youtube.com/@THESTRUGGLESOFSINGLESMOTHERS"
            target="_blank"
            rel="noopener noreferrer"
            class="group flex items-center gap-3 px-6 py-3.5 rounded-2xl bg-white/10 backdrop-blur-sm border border-white/15 text-white hover:bg-white hover:text-red-600 transition-all duration-300 hover:shadow-xl hover:-translate-y-1 focus:outline-none focus-visible:ring-2 focus-visible:ring-white focus-visible:ring-offset-2 focus-visible:ring-offset-[#1E3A8A]"
            aria-label="Subscribe to our YouTube channel"
          >
            <svg class="w-5 h-5 transition-colors duration-300" fill="currentColor" viewBox="0 0 24 24">
              <path d="M23.498 6.186a3.016 3.016 0 00-2.122-2.136C19.505 3.545 12 3.545 12 3.545s-7.505 0-9.377.505A3.017 3.017 0 00.502 6.186C0 8.07 0 12 0 12s0 3.93.502 5.814a3.016 3.016 0 002.122 2.136c1.871.505 9.376.505 9.376.505s7.505 0 9.377-.505a3.015 3.015 0 002.122-2.136C24 15.93 24 12 24 12s0-3.93-.502-5.814zM9.545 15.568V8.432L15.818 12l-6.273 3.568z"/>
            </svg>
            <span class="font-semibold text-sm">YouTube</span>
          </a>
        </div>
      </div>
    </section>

    <PublicFooter />
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { contactApi } from '@/api/contact'
import PublicHeader from '@/components/layout/PublicHeader.vue'
import PublicFooter from '@/components/layout/PublicFooter.vue';


// ── Form State ──────────────────────────────────────────────────
const form = reactive({
  fullName: '',
  email: '',
  subject: '',
  message: ''
})

const errors = reactive({
  fullName: '',
  email: '',
  subject: '',
  message: ''
})

const sending = ref(false)
const sent = ref(false)

// ── FAQ State ───────────────────────────────────────────────────
const openFaq = ref(null)
const faqs = [
  {
    question: 'How quickly will I receive a response?',
    answer: 'We strive to respond to all messages within 24 hours on business days. For urgent matters, we recommend reaching out via WhatsApp for a faster response.'
  },
  {
    question: 'Can I share my story anonymously?',
    answer: 'Absolutely. We respect your privacy and can publish your story anonymously or under a pseudonym if you prefer. Just let us know in your message, and we will honor your request fully.'
  },
  {
    question: 'How can I partner with SSM?',
    answer: 'We welcome partnerships with NGOs, businesses, and community organizations. Reach out via the contact form or email us directly at hello@ssmstories.org with details about your organization and how you would like to collaborate.'
  },
  {
    question: 'Do you offer direct financial assistance to single mothers?',
    answer: 'While we are not a direct financial aid organization, we connect single mothers with resources, opportunities, and support networks. We also highlight stories that raise awareness and can lead to community-driven support.'
  },
  {
    question: 'How can I volunteer or contribute my skills?',
    answer: 'We are always looking for passionate volunteers — from writers and editors to counselors, mentors, and event organizers. Send us a message with your skills and availability, and we will find a meaningful way for you to contribute.'
  },
  {
    question: 'Is my personal information kept private?',
    answer: 'Yes. We take your privacy seriously. Your contact information is never shared with third parties without your explicit consent. Messages sent through our form are encrypted and accessible only to our core team.'
  }
]

// ── Methods ─────────────────────────────────────────────────────
function validateForm() {
  let valid = true
  errors.fullName = ''
  errors.email = ''
  errors.subject = ''
  errors.message = ''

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

  if (!form.subject.trim()) {
    errors.subject = 'Please enter a subject.'
    valid = false
  }

  if (!form.message.trim()) {
    errors.message = 'Please enter your message.'
    valid = false
  } else if (form.message.length < 10) {
    errors.message = 'Message must be at least 10 characters.'
    valid = false
  }

  return valid
}

async function sendMessage() {
  if (!validateForm()) return

  sending.value = true
  try {
    await contactApi.sendMessage({ ...form })
    sent.value = true
  } catch (e) {
    alert('Failed to send your message. Please try again or email us directly at hello@ssmstories.org.')
  } finally {
    sending.value = false
  }
}

function resetForm() {
  form.fullName = ''
  form.email = ''
  form.subject = ''
  form.message = ''
  errors.fullName = ''
  errors.email = ''
  errors.subject = ''
  errors.message = ''
  sent.value = false
}

function toggleFaq(index) {
  openFaq.value = openFaq.value === index ? null : index
}
</script>

<style scoped>
/* ========== FOCUS-VISIBLE POLYFILL ========== */
*:focus-visible {
  outline: none;
}

/* ========== SMOOTH CARDS ========== */
.card {
  @apply bg-white rounded-2xl shadow-[0_1px_3px_rgba(0,0,0,0.04),0_4px_12px_rgba(0,0,0,0.04)] border border-gray-100/80;
  @apply transition-all duration-300;
}

.card:hover {
  @apply shadow-[0_2px_6px_rgba(0,0,0,0.06),0_12px_24px_rgba(0,0,0,0.06)];
}

/* ========== FORM INPUT FOCUS ========== */
input:focus,
textarea:focus {
  @apply bg-white;
}

/* ========== ACCESSIBLE SCREEN READER ONLY ========== */
.sr-only {
  position: absolute;
  width: 1px;
  height: 1px;
  padding: 0;
  margin: -1px;
  overflow: hidden;
  clip: rect(0, 0, 0, 0);
  white-space: nowrap;
  border-width: 0;
}
</style>
