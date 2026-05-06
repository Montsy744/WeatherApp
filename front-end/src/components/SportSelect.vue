<template>
  <div class="form-select">
    <select
      id="search-select-sport"
      :value="modelValue"
      :disabled="disabled"
      @change="$emit('update:modelValue', $event.target.value)"
    >
      <option value="">{{ $t('Search-Form.select.placeholder') }}</option>
      <option v-for="sport in sports" :key="sport.id" :value="sport.name">
        {{ sport.name }}
      </option>
    </select>
    <label for="search-select-sport">{{ $t('Search-Form.select.label.sport') }}</label>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getAllSport } from '../../Constant/index.js'
import { fetchGetByUrl } from '../api/ApiGet.js'

defineProps({
  modelValue: String,
  disabled: {
    type: Boolean,
    default: false,
  },
})
defineEmits(['update:modelValue'])

const sports = ref([])
onMounted(async () => {
  sports.value = await fetchGetByUrl(getAllSport)
})
</script>

<style scoped>
.form-select {
  position: relative;
  display: flex;
  flex-direction: column-reverse;
}

.form-select select {
  padding: 8px 12px;
  font-size: 13px;
  width: 100%;
  box-sizing: border-box;
  border: 1px solid rgba(255, 255, 255, 0.07);
  background-color: #252c26;
  border-radius: 8px;
  color: #e8ede9;
  font-family: sans-serif;
  cursor: pointer;
  appearance: auto;
  color-scheme: dark;
  transition: border-color 0.2s;
}

.form-select select:hover {
  border-color: rgba(255, 255, 255, 0.14);
}

.form-select select:focus {
  outline: none;
  border-color: #2d6a4f;
}

.form-select select:disabled {
  opacity: 0.4;
  cursor: not-allowed;
}

.form-select label {
  margin: 0 0 5px 2px;
  font-size: 11px;
  color: #4d6355;
  font-family: sans-serif;
  text-transform: uppercase;
  letter-spacing: 0.07em;
  font-weight: 600;
}
</style>
