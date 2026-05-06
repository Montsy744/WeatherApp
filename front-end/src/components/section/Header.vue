<template>
  <div id="header">
    <div id="header-left">
      <div class="logo-area">
        <div class="logo-icon">
          <svg
            viewBox="0 0 24 24"
            fill="none"
            stroke="#6ee7b7"
            stroke-width="1.8"
            stroke-linecap="round"
            stroke-linejoin="round"
          >
            <circle cx="12" cy="12" r="10" />
            <path d="M12 2a14 14 0 0 1 0 20" />
            <path d="M2 12h20" />
            <path d="M4.9 6.9a14 14 0 0 1 14.2 0" />
            <path d="M4.9 17.1a14 14 0 0 1 14.2 0" />
          </svg>
        </div>
        <div>
          <div class="logo-text">NEXTOO</div>
          <div class="logo-sub">{{ $t('header.subtitle') }}</div>
        </div>
      </div>
    </div>
    <div class="segmented">
      <button
        v-for="lang in langs"
        :key="lang.code"
        class="seg-btn"
        :class="{ active: locale === lang.code }"
        @click="locale = lang.code"
      >
        <span class="flag">{{ lang.flag }}</span>
        {{ lang.label }}
      </button>
    </div>
    <div id="header-right">
      <div class="weather-badge">
        <div class="sun">
          <img v-if="!fetching" :src="srcLogo" alt="logo météo" class="imgWeather" />
          <loader v-else class="imgWeather"></loader>
        </div>
        <div>
          <div class="weather-text">{{ tmp }} — {{ condition }}</div>
          <div class="city">{{ timeText }}</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { getCityRoubaix } from '../../../Constant/index.js'
import Loader from '../Loader.vue'
import { useI18n } from 'vue-i18n'
import { watch } from 'vue'

const { locale } = useI18n({ useScope: 'global' })

locale.value = localStorage.getItem('langue') || 'fr'

watch(locale, (newLocale) => {
  localStorage.setItem('langue', newLocale)
})

const langs = [
  { code: 'fr', flag: '🇫🇷', label: 'FR' },
  { code: 'en', flag: '🇬🇧', label: 'EN' },
]

const srcLogo = ref('')
const tmp = ref('')
const condition = ref('')
const timeText = ref('')
const fetching = ref(true)

const updateTime = () => {
  timeText.value =
    'Roubaix · ' +
    new Date().toLocaleTimeString('fr-FR', {
      hour: '2-digit',
      minute: '2-digit',
    })
}
const fetchApi = () => {
  fetching.value = true
  fetch(getCityRoubaix)
    .then((res) => res.json())
    .then((res) => {
      tmp.value = res.currentCondition.tmp + '°C'
      condition.value = res.currentCondition.condition
      srcLogo.value = res.currentCondition.icon
      fetching.value = false
    })
}
updateTime()
fetchApi()
setInterval(updateTime, 1000)
setInterval(fetchApi, 60000)
</script>

<style scoped>
#header {
  margin: 10px 30px 0 70px;
  background: var(--bg-header);
  border-radius: 10px;
  box-shadow: 4px 0 20px rgba(0, 0, 0, 0.5);

  display: flex;
  flex-direction: row;
  justify-content: space-between;
  align-items: center;
}

#header::after {
  content: '';
  position: absolute;
  top: -40px;
  right: 120px;
  width: 180px;
  height: 180px;
  background: radial-gradient(circle, rgba(45, 106, 79, 0.18) 0%, transparent 70%);
  pointer-events: none;
}

.segmented {
  display: flex;
  background: rgba(0, 0, 0, 0.25);
  border-radius: 8px;
  padding: 3px;
  gap: 2px;
}

.seg-btn {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 5px 11px;
  border: none;
  border-radius: 6px;
  font-size: 12px;
  font-weight: 500;
  cursor: pointer;
  background: transparent;
  color: rgba(255, 255, 255, 0.35);
  transition: all 0.15s;
}

.seg-btn:hover:not(.active) {
  color: rgba(255, 255, 255, 0.6);
}

.seg-btn.active {
  background: rgba(126, 207, 170, 0.18);
  color: #7ecfaa;
}

.flag {
  font-size: 14px;
}

#header-left,
#header-right {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  margin: 30px;
}

.logo-area {
  display: flex;
  align-items: center;
  gap: 14px;
  position: relative;
  z-index: 1;
}

.logo-icon {
  width: 44px;
  height: 44px;
  background: rgba(45, 106, 79, 0.25);
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  border: 1px solid rgba(45, 106, 79, 0.5);
  flex-shrink: 0;
}

.logo-icon svg {
  width: 24px;
  height: 24px;
}

.logo-text {
  font-size: 22px;
  font-weight: 700;
  letter-spacing: 0.06em;
  color: #e8ede9;
}

.logo-sub {
  font-size: 12px;
  color: rgba(255, 255, 255, 0.35);
  margin-top: 3px;
  font-family: sans-serif;
}

.weather-badge {
  display: flex;
  align-items: center;
  gap: 10px;
  background: rgba(255, 255, 255, 0.05);
  border: 1px solid rgba(255, 255, 255, 0.1);
  border-radius: 8px;
  padding: 8px 14px;
  position: relative;
  z-index: 1;
}

.sun {
  width: 50px;
  height: 50px;
}

.sun .imgWeather {
  width: 50px;
  height: 50px;
}

.weather-text {
  font-size: 13px;
  color: rgba(255, 255, 255, 0.85);
  font-weight: 600;
  font-family: sans-serif;
}

.city {
  font-size: 11px;
  color: rgba(255, 255, 255, 0.4);
  font-family: sans-serif;
  margin-top: 2px;
}
</style>
