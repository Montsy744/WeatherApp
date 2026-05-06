<template>
  <div class="custom-select">
    <div class="custom-select__trigger" @click.stop @click="isOpen = !isOpen">
      <span>{{ displayValue }}</span>
      <span v-if="isOpen"><i class="fa-regular fa-circle-down"></i></span>
      <span v-else><i class="fa-regular fa-circle-right"></i></span>
    </div>

    <div class="custom-select__options" v-if="isOpen" @click.stop>
      <label v-for="option in weather" :key="option.value" class="custom-select__option">
        <input type="checkbox" :value="option.value" v-model="selected" />
        {{ option.label }}
      </label>
    </div>
  </div>
</template>

<script setup>
import { computed, ref, onUnmounted } from 'vue'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()

const emit = defineEmits(['update:modelValue'])

const props = defineProps({
  modelValue: {
    type: Array,
    default: () => [],
  },
})

const isOpen = ref(false)
const weather = computed(() => [
  { value: 'SUN', label: t('weather.sun') },
  { value: 'RAIN', label: t('weather.rain') },
  { value: 'WIND', label: t('weather.wind') },
  { value: 'SNOW', label: t('weather.snow') },
])

const selected = computed({
  get: () => props.modelValue,
  set: (val) => emit('update:modelValue', val),
})

const displayValue = computed(() => {
  if (selected.value.length === 0) return t('Search-Form.select.placeholder')
  return weather.value
    .filter((o) => selected.value.includes(o.value))
    .map((o) => o.label)
    .join(', ')
})

const closeOnOutsideClick = () => {
  isOpen.value = false
}
window.addEventListener('click', closeOnOutsideClick)
onUnmounted(() => window.removeEventListener('click', closeOnOutsideClick))
</script>

<style scoped>
.custom-select {
  position: relative;
  width: 100%;
}

.custom-select__trigger {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 8px 12px;
  font-size: 13px;
  width: 100%;
  box-sizing: border-box;
  border: 1px solid rgba(255, 255, 255, 0.07);
  background-color: #252c26;
  border-radius: 8px;
  color: #e8ede9;
  cursor: pointer;
  font-family: sans-serif;
  transition: border-color 0.2s;
}

.custom-select__trigger:hover {
  border-color: rgba(255, 255, 255, 0.14);
}

.custom-select__trigger i {
  color: #4d6355;
  font-size: 14px;
}

.custom-select__options {
  position: absolute;
  top: calc(100% + 4px);
  left: 0;
  width: 100%;
  border: 1px solid rgba(255, 255, 255, 0.07);
  background-color: #1f2620;
  border-radius: 8px;
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.5);
  z-index: 10;
  overflow: hidden;
}

.custom-select__option {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 9px 12px;
  font-size: 13px;
  color: #7a9180;
  cursor: pointer;
  font-family: sans-serif;
  transition:
    background 0.15s,
    color 0.15s;
}

.custom-select__option:hover {
  background-color: rgba(45, 106, 79, 0.15);
  color: #6ee7b7;
}

.custom-select__option input[type='checkbox'] {
  accent-color: #2d6a4f;
  width: 14px;
  height: 14px;
}
</style>
