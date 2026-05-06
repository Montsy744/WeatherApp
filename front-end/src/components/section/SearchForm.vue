<template>
  <div id="searchForm-container">
    <div id="search-form-left">
      <div class="licence-status-select filter-group">
        <div class="form-select">
          <select id="search-select" v-model="actifChoix">
            <option value="">{{ $t('Search-Form.select.placeholder') }}</option>
            <option value="true">{{ $t('Search-Form.select.status.actif') }}</option>
            <option value="false">{{ $t('Search-Form.select.status.inactif') }}</option>
          </select>
          <label for="search-select" class="filter-label">
            {{ $t('Search-Form.select.label.status') }}
          </label>
        </div>
      </div>
      <div class="sport-select filter-group">
        <SportSelect v-model="sportChoix" />
      </div>
      <div class="weather-type-select filter-group">
        <div class="form-select">
          <WeatherSelect v-model="selectedWeather" />
        </div>
      </div>
    </div>
    <div id="search-form-center">
      <div class="filter-label">{{ $t('Search-Form.check.title') }}</div>
      <div class="checkboxes">
        <div class="checkbox-form">
          <input type="checkbox" id="checkbox-1" v-model="isIndoor" />
          <label for="checkbox-1" class="check-row"> {{ $t('Search-Form.check.indoor') }}</label>
        </div>
        <div class="checkbox-form">
          <input type="checkbox" id="checkbox-2" v-model="isOutdoor" />
          <label for="checkbox-2" class="check-row"> {{ $t('Search-Form.check.outdoor') }}</label>
        </div>
      </div>
    </div>

    <div id="search-form-right">
      <p v-if="error" class="error">{{ error }}</p>
      <button :disabled="isLoading" @click="handleSubmit" id="search-button">
        {{ isLoading ? $t('Search-Form.btn.load') : $t('Search-Form.btn.search') }}
      </button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { getAllLicence, getLicenceCriteriaBase } from '../../../Constant/index.js'
import { buildUrl } from '@/utils/builder/builder.js'
import WeatherSelect from '../WeatherSelect.vue'
import { fetchGetByUrl } from '@/api/ApiGet.js'
import SportSelect from '@/components/SportSelect.vue'
import { useSearchStore } from '../../utils/stores/SearchStore.js'

const actifChoix = ref('')
const sportChoix = ref('')
const selectedWeather = ref([])
const isIndoor = ref(false)
const isOutdoor = ref(false)

const searchStore = useSearchStore()

watch([actifChoix, sportChoix, selectedWeather, isIndoor, isOutdoor], () => {
  searchStore.setSearch({
    status: actifChoix.value,
    sport: sportChoix.value,
    weather: selectedWeather.value,
    indoor: isIndoor.value,
    outdoor: isOutdoor.value,
  })
})

const error = ref(null)
const isLoading = ref(false)
const emit = defineEmits(['search-result'])

onMounted(async () => {
  const s = searchStore.search
  actifChoix.value = s.status
  sportChoix.value = s.sport
  selectedWeather.value = s.weather
  isIndoor.value = s.indoor
  isOutdoor.value = s.outdoor

  await handleSubmit()
})

const handleSubmit = async () => {
  error.value = null
  isLoading.value = true

  try {
    const url = buildUrl(actifChoix, sportChoix, selectedWeather, isIndoor, isOutdoor)
    let data
    if (url === getLicenceCriteriaBase) {
      data = await fetchGetByUrl(getAllLicence)
    } else {
      data = await fetchGetByUrl(url)
    }
    emit('search-result', data)
  } catch (err) {
    error.value = 'Une erreur est survenue, veuillez réessayer.'
    console.error(err)
  } finally {
    isLoading.value = false
  }
}
</script>

<style scoped>
#searchForm-container {
  margin: 50px 30px 0 70px;

  background: var(--bg-card);
  border: 1px solid var(--border-color);
  border-radius: 12px;
  padding: 1.25rem 1.5rem;

  display: flex;
  flex-direction: row;
  justify-content: space-around;
  align-items: center;

  gap: 1rem;
}
#search-form-left {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  grid-template-rows: repeat(2, 1fr);
  gap: 15px;

  width: calc(200% / 3);
}

.filter-group {
  display: flex;
  flex-direction: column;
  gap: 5px;
  flex: 1;
  min-width: 140px;
}

.filter-group.narrow {
  flex: 0;
  min-width: auto;
}

.filter-label {
  margin: 0 0 5px 2px;
  font-size: 11px;
  color: var(--text-muted);
  text-transform: uppercase;
  letter-spacing: 0.07em;
  font-weight: 600;
  font-family: sans-serif;
}

select {
  width: 100%;
  padding: 7px 10px;
  border: 1px solid var(--border-color);
  border-radius: 8px;
  background: var(--bg-input);
  color: var(--text-primary);
  font-size: 13px;
  font-family: sans-serif;
  cursor: pointer;
  appearance: auto;
  color-scheme: dark;
}

select:focus {
  outline: none;
  border-color: var(--green-main);
}

.checkboxes {
  display: flex;
  flex-direction: column;
  gap: 6px;
  padding-bottom: 2px;
}

.check-row {
  gap: 6px;
  color: var(--text-secondary);
  cursor: pointer;
  font-family: sans-serif;
}

.check-row input[type='checkbox'] {
  accent-color: var(--green-main);
  width: 14px;
  height: 14px;
}

#search-form-right button {
  background: var(--green-main);
  color: white;
  border: none;
  border-radius: 8px;
  padding: 8px 20px;
  font-size: 13px;
  font-weight: 600;
  cursor: pointer;
  font-family: sans-serif;
  height: 34px;
  align-self: flex-end;
  white-space: nowrap;
  transition:
    background 0.15s,
    box-shadow 0.15s;
}

#search-form-right button:hover {
  background: var(--green-hover);
  box-shadow: 0 0 12px var(--green-glow);
}

.licence-status-select {
  grid-column: span 2 / span 2;
}

.sport-select {
  grid-column: span 2 / span 2;
  grid-column-start: 3;
}

.weather-type-select {
  grid-column: 2 / span 2;
  grid-row-start: 2;
}

.form-select {
  position: relative;
  display: flex;
  flex-direction: column-reverse;
}

#search-form-center {
  width: calc(calc(100% / 3) / 2);
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
}
.checkbox-form {
  padding: 15px;
  font-size: 18px;
}
#search-form-right {
  display: flex;
  flex-direction: column-reverse;
  justify-content: center;
  align-items: center;
  width: calc(calc(100% / 3) / 2);
}

#search-form-right button:active {
  transform: scale(0.9);
}
</style>
