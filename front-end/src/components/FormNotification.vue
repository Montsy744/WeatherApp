<template>
  <div class="form-notification" :class="type">
    <i class="fa-solid" :class="iconClass"></i>
    <h3>{{ message }}</h3>
  </div>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  message: {
    type: String,
    required: true,
  },
  type: {
    type: String,
    default: 'error',
    validator: (v) => ['error', 'success'].includes(v),
  },
})

const iconClass = computed(() => ({
  'fa-triangle-exclamation': props.type === 'error',
  'fa-check': props.type === 'success',
}))
</script>

<style scoped>
.form-notification {
  position: absolute;
  bottom: 20px;
  right: 30px;
  display: flex;
  flex-direction: row;
  align-items: center;
  gap: 10px;
  padding: 10px 16px;
  border-radius: 8px;
  font-family: sans-serif;
  font-size: 13px;
  font-weight: 500;
}

.form-notification.error {
  background: rgba(153, 27, 27, 0.25);
  border: 1px solid rgba(252, 165, 165, 0.2);
  color: #fca5a5;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.4);
}

.form-notification.success {
  background: rgba(6, 95, 70, 0.25);
  border: 1px solid rgba(110, 231, 183, 0.2);
  color: #6ee7b7;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.4);
}
</style>
