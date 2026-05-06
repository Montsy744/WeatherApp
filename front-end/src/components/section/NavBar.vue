<template>
  <nav class="navbar" @mouseenter="open = true" @mouseleave="open = false">
    <div class="toggle-bar">
      <span class="nav-icon">
        <svg
          viewBox="0 0 24 24"
          fill="none"
          stroke="currentColor"
          stroke-width="1.8"
          stroke-linecap="round"
        >
          <line x1="3" y1="6" x2="21" y2="6" />
          <line x1="3" y1="12" x2="21" y2="12" />
          <line x1="3" y1="18" x2="21" y2="18" />
        </svg>
      </span>
      <span v-if="open" class="nav-label">Menu</span>
    </div>

    <hr class="nav-divider" />

    <transition name="slide">
      <ul v-if="open" class="nav-links">
        <li>
          <a href="#" :class="{ active: currentPage === 'home' }" @click.prevent="navigate('home')">
            <svg
              viewBox="0 0 24 24"
              fill="none"
              stroke="currentColor"
              stroke-width="1.8"
              stroke-linecap="round"
              stroke-linejoin="round"
            >
              <path d="M3 9l9-7 9 7v11a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z" />
              <polyline points="9 22 9 12 15 12 15 22" />
            </svg>
            <span class="link-label">Accueil</span>
          </a>
        </li>
        <li>
          <a
            href="#"
            :class="{ active: currentPage === 'sport' }"
            @click.prevent="navigate('sport')"
          >
            <svg
              viewBox="0 0 24 24"
              fill="none"
              stroke="currentColor"
              stroke-width="1.8"
              stroke-linecap="round"
              stroke-linejoin="round"
            >
              <circle cx="12" cy="12" r="10" />
              <path d="M12 2a14 14 0 0 1 0 20M2 12h20" />
            </svg>
            <span class="link-label">Sports</span>
          </a>
        </li>
        <li>
          <a
            href="#"
            :class="{ active: currentPage === 'licence' }"
            @click.prevent="navigate('licence')"
          >
            <svg
              viewBox="0 0 24 24"
              fill="none"
              stroke="currentColor"
              stroke-width="1.8"
              stroke-linecap="round"
              stroke-linejoin="round"
            >
              <rect x="3" y="4" width="18" height="18" rx="2" />
              <line x1="16" y1="2" x2="16" y2="6" />
              <line x1="8" y1="2" x2="8" y2="6" />
              <line x1="3" y1="10" x2="21" y2="10" />
            </svg>
            <span class="link-label">Licences</span>
          </a>
        </li>
      </ul>
    </transition>
  </nav>
</template>

<script>
import { ref, defineComponent } from 'vue'

export default defineComponent({
  emits: ['navigate'],
  setup(props, { emit }) {
    const open = ref(false)
    const currentPage = ref('home')

    const navigate = (page) => {
      currentPage.value = page
      emit('navigate', page)
    }

    return { open, currentPage, navigate }
  },
})
</script>

<style scoped>
.navbar {
  position: fixed;
  left: 0;
  top: 0;
  height: 100vh;
  width: 60px;
  background: #151a16;
  border-right: 1px solid rgba(255, 255, 255, 0.06);
  box-shadow: 4px 0 20px rgba(0, 0, 0, 0.5);
  display: flex;
  flex-direction: column;
  align-items: flex-start;
  padding-top: 1rem;
  transition: width 0.3s ease;
  z-index: 100;
  overflow: hidden;
}

.navbar:hover {
  width: 200px;
}

.toggle-bar {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 0.5rem 1rem;
  width: 100%;
  margin-bottom: 0.5rem;
}

.nav-icon {
  min-width: 28px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: var(--text-secondary);
  flex-shrink: 0;
}

.nav-icon svg {
  width: 18px;
  height: 18px;
}

.nav-label {
  white-space: nowrap;
  font-weight: 500;
  font-size: 11px;
  color: var(--text-muted);
  letter-spacing: 0.08em;
  text-transform: uppercase;
}

.nav-divider {
  width: calc(100% - 20px);
  margin: 0.5rem 10px;
  border: none;
  border-top: 1px solid rgba(255, 255, 255, 0.06);
}

.nav-links {
  list-style: none;
  margin: 0;
  padding: 0;
  width: 100%;
}

.nav-links li a {
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 0.7rem 1rem;
  color: var(--text-color-light);
  text-decoration: none;
  white-space: nowrap;
  font-size: 13px;
  transition:
    background 0.2s,
    color 0.2s;
  border-left: 2px solid transparent;
  cursor: pointer;
}

.nav-links li a svg {
  width: 18px;
  height: 18px;
  flex-shrink: 0;
}

.nav-links li a:hover {
  background: rgba(45, 106, 79, 0.15);
  color: #6ee7b7;
  border-left-color: #2d6a4f;
}

.nav-links li a.active {
  background: rgba(45, 106, 79, 0.2);
  color: #6ee7b7;
  border-left-color: #2d6a4f;
}

.slide-enter-active,
.slide-leave-active {
  transition: opacity 0.2s ease;
}

.slide-enter-from,
.slide-leave-to {
  opacity: 0;
}
</style>
