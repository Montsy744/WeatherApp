<template>
  <div id="container-new-sport">
    <h1>{{ $t('sport.form.title') }}</h1>
    <div class="container-form-new-sport">
      <div id="new-sport-nom-container">
        <input
          id="name-new-sport"
          type="text"
          :placeholder="$t('sport.form.sport')"
          v-model="sportName"
        />
        <label for="name-new-sport">{{ $t('sport.form.sport') }}</label>
      </div>
      <div id="new-sport-checkbox-container">
        <div class="checkbox-form">
          <input type="checkbox" id="checkbox-new-sport-1" v-model="indoor" />
          <label for="checkbox-1">{{ $t('sport.form.indoor') }}</label>
        </div>
        <div class="checkbox-form">
          <input type="checkbox" id="checkbox-new-sport-2" v-model="outdoor" />
          <label for="checkbox-2">{{ $t('sport.form.outdoor') }}</label>
        </div>
      </div>
      <WeatherSelect v-model="selectedWeather" />
      <div id="container-button-submit-new-sport">
        <button id="new-sport-btn" @click="handleSubmit">{{ $t('sport.form.btn') }}</button>
      </div>
    </div>
  </div>
  <FormNotification v-if="isError" :message="error" type="error" />
  <FormNotification v-if="isCreat" :message="$t('sport.form.success')" type="success" />
</template>

<script setup>
import WeatherSelect from '@/components/WeatherSelect.vue'
import { ref } from 'vue'
import { checkAllDataNewSport } from '@/utils/validators/CheckDataNewSport.js'
import { postNewSport } from '@/api/ApiPostSport.js'
import FormNotification from '../FormNotification.vue'
import { useI18n } from 'vue-i18n'

const sportName = ref('')
const indoor = ref(false)
const outdoor = ref(false)
const selectedWeather = ref([])
const isError = ref(false)
const error = ref('')
const isCreat = ref(false)

const {t} = useI18n()

const handleSubmit = async () => {
  if (!checkAllDataNewSport(sportName, indoor, outdoor, selectedWeather, error, t)) {
    isError.value = true
    setTimeout(() => {
      isError.value = false
    }, 10000)
  } else {
    isError.value = false
    error.value = t('sport.error.exist')
    await postNewSport(sportName, indoor, outdoor, selectedWeather, isError)
    if (!isError.value) {
      isCreat.value = true
      setTimeout(() => {
        isCreat.value = false
      }, 10000)
    } else {
      isCreat.value = false
      setTimeout(() => {
        isError.value = false
      }, 10000)
    }
  }
}
</script>

<style scoped>
#container-new-sport {
  margin: 20px 30px 0 70px;
  width: auto;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
}

#container-new-sport h1 {
  font-size: 36px;
  font-weight: 700;
  color: #e8ede9;
  margin-bottom: 24px;
  letter-spacing: 0.02em;
}

.container-form-new-sport {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  background: #1f2620;
  border: 1px solid rgba(255, 255, 255, 0.07);
  padding: 48px;
  border-radius: 12px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.4);
  width: 100%;
  max-width: 480px;
  gap: 8px;
}

#new-sport-nom-container {
  display: flex;
  flex-direction: column-reverse;
  width: 100%;
}

#new-sport-nom-container label {
  font-size: 11px;
  color: #4d6355;
  font-family: sans-serif;
  text-transform: uppercase;
  letter-spacing: 0.07em;
  font-weight: 600;
  margin-bottom: 5px;
}

#new-sport-nom-container input {
  padding: 8px 12px;
  font-size: 13px;
  width: 100%;
  box-sizing: border-box;
  border: 1px solid rgba(255, 255, 255, 0.07);
  background: #252c26;
  border-radius: 8px;
  color: #e8ede9;
  font-family: sans-serif;
  transition: border-color 0.2s;
  margin: 0 0 8px 0;
}

#new-sport-nom-container input::placeholder {
  color: #4d6355;
}

#new-sport-nom-container input:focus {
  outline: none;
  border-color: #2d6a4f;
}

#new-sport-checkbox-container {
  display: flex;
  flex-direction: row;
  justify-content: center;
  align-items: center;
  gap: 8px;
  margin: 16px 0;
}

#new-sport-checkbox-container div {
  padding: 12px 20px;
}

.checkbox-form {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 13px;
  color: #7a9180;
  font-family: sans-serif;
  cursor: pointer;
}

.checkbox-form input[type='checkbox'] {
  accent-color: #2d6a4f;
  width: 14px;
  height: 14px;
}

#container-button-submit-new-sport {
  margin-top: 24px;
  width: 100%;
}

#new-sport-btn {
  width: 100%;
  font-size: 14px;
  font-weight: 600;
  padding: 12px;
  background: #2d6a4f;
  color: white;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  font-family: sans-serif;
  transition:
    background 0.15s,
    box-shadow 0.15s;
}

#new-sport-btn:hover {
  background: #245a41;
  box-shadow: 0 0 16px rgba(45, 106, 79, 0.35);
}

#new-sport-btn:active {
  transform: scale(0.98);
}
</style>
