<template>
  <div id="container-new-licence">
    <h1>{{ isEditMode ? $t('licence.form.title.update') : $t('licence.form.title.creat') }}</h1>
    <div id="container-form-new-licence">
      <div id="new-licence-person-form">
        <div class="inputPerson">
          <input
            id="firstname-new-licence-person"
            type="text"
            v-model="personFirstName"
            :disabled="isEditMode"
          />
          <label for="firstname-new-licence-person">{{ $t('licence.form.firstname') }}</label>
        </div>
        <div class="inputPerson">
          <input
            id="name-new-licence-person"
            type="text"
            v-model="personName"
            :disabled="isEditMode"
          />
          <label for="name-new-licence-person">{{ $t('licence.form.name') }}</label>
        </div>
      </div>
      <div id="new-licence-sport-form">
        <SportSelect v-model="sportChoix" :disabled="isEditMode" />
      </div>
      <div id="new-licence-date-form">
        <div class="inputDate">
          <input type="date" id="new-licence-date-start" v-model="dateStart" />
          <label for="new-licence-date-start">{{ $t('licence.form.validity.start') }}</label>
        </div>
        <div class="inputDate">
          <input type="date" id="new-licence-date-end" v-model="dateEnd" />
          <label for="new-licence-date-end">{{ $t('licence.form.validity.end') }}</label>
        </div>
      </div>
      <div id="container-button-submit-new-licence">
        <button id="new-licence-btn" @click="handleSubmit">{{ $t('licence.form.btn') }}</button>
      </div>
    </div>
  </div>
  <FormNotification v-if="isError" :message="error" type="error" />
  <FormNotification v-if="isCreat" :message="$t('licence.form.success')" type="success" />
</template>

<script setup>
import SportSelect from '@/components/SportSelect.vue'
import { ref, watch } from 'vue'
import { checkDataNewLicence } from '@/utils/validators/CheckDataNewLicence.js'
import FormNotification from '@/components/FormNotification.vue'
import { postNewLicence } from '@/api/ApiPostLicence.js'
import { useLicenceEditStore } from '@/utils/stores/licenceEditStore.js'
import { putLicence } from '@/api/ApiPutLicence.js'
import { useI18n } from 'vue-i18n'

const personFirstName = ref('')
const personName = ref('')
const sportChoix = ref('')
const dateStart = ref('')
const dateEnd = ref('')

const emit = defineEmits(['navigate'])
const store = useLicenceEditStore()

const props = defineProps({
  isEditMode: {
    type: Boolean,
    default: false,
  },
})

watch(
  () => props.isEditMode,
  (isEdit) => {
    if (isEdit) {
      const l = store.licenceToEdit
      personFirstName.value = l.firstName
      personName.value = l.lastName
      sportChoix.value = l.sportName
      dateStart.value = l.startDate
      dateEnd.value = l.endDate
    }
  },
  { immediate: true },
)

const isError = ref(false)
const isCreat = ref(false)
const error = ref('')
const { t } = useI18n()

const handleSubmit = async () => {
  if (checkDataNewLicence(personFirstName, personName, sportChoix, dateStart, dateEnd, error, t)) {
    if (props.isEditMode) {
      await putLicence(
        store.licenceToEdit.idPerson,
        store.licenceToEdit.idSport,
        dateStart,
        dateEnd,
        isError,
      )
    } else {
      await postNewLicence(personFirstName, personName, sportChoix, dateStart, dateEnd, isError)
      error.value = t('licence.error.exist')
    }
    if (isError.value) {
      isCreat.value = false
      setTimeout(() => {
        isError.value = false
      }, 10000)
    } else {
      isError.value = false
      isCreat.value = true
      setTimeout(() => {
        isCreat.value = false
      }, 10000)
      if (props.isEditMode) {
        store.clearLicence()
        emit('navigate', 'home')
      }
    }
  } else {
    isCreat.value = false
    isError.value = true
    setTimeout(() => {
      isError.value = false
    }, 10000)
  }
}
</script>

<style scoped>
#container-new-licence {
  margin: 20px 30px 0 70px;
  width: auto;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
}

#container-new-licence h1 {
  font-size: 36px;
  font-weight: 700;
  color: #e8ede9;
  margin-bottom: 24px;
  letter-spacing: 0.02em;
}

#container-form-new-licence {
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
  max-width: 640px;
  gap: 8px;
}

#new-licence-person-form {
  display: flex;
  flex-direction: row;
  justify-content: space-evenly;
  align-items: center;
  width: 100%;
}

.inputPerson,
.inputDate {
  display: flex;
  flex-direction: column-reverse;
  align-items: start;
  margin: 8px 12px;
  width: 100%;
}

.inputPerson label,
.inputDate label {
  font-size: 11px;
  color: #4d6355;
  font-family: sans-serif;
  text-transform: uppercase;
  letter-spacing: 0.07em;
  font-weight: 600;
  margin-bottom: 5px;
}

input {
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
  color-scheme: dark;
}

input::placeholder {
  color: #4d6355;
}

input:focus {
  outline: none;
  border-color: #2d6a4f;
}

input:disabled {
  opacity: 0.4;
  cursor: not-allowed;
}

#new-licence-sport-form {
  width: 60%;
  margin: 8px 0;
}

#new-licence-date-form {
  display: flex;
  flex-direction: row;
  justify-content: space-evenly;
  align-items: center;
  width: 100%;
  margin: 16px 0;
}

#container-button-submit-new-licence {
  margin-top: 16px;
  width: 100%;
}

#new-licence-btn {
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

#new-licence-btn:hover {
  background: #245a41;
  box-shadow: 0 0 16px rgba(45, 106, 79, 0.35);
}

#new-licence-btn:active {
  transform: scale(0.98);
}
</style>
