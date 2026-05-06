<template>
  <div id="container-table-licence">
    <div id="actions">
      <div class="stats">
        <div class="stat">
          <div class="stat-n">{{ nbLicence }}</div>
          <div class="stat-l">{{ $t('licence.action.nbLicence') }}</div>
        </div>
        <div class="stat">
          <div class="stat-n ok">{{ nbLicenceActive }}</div>
          <div class="stat-l">{{ $t('licence.action.nbValid') }}</div>
        </div>
        <div class="stat">
          <div class="stat-n ko">{{ nbLicenceInactive }}</div>
          <div class="stat-l">{{ $t('licence.action.nbExp') }}</div>
        </div>
      </div>
      <div>
        <button v-if="isUnlock" class="updateButtonUnlock" @click="hideAllBtn">
          {{ $t('licence.action.btn.stop') }}
        </button>
        <button v-else class="updateButtonUnlock" @click="displayAllBtn">
          {{ $t('licence.action.btn.start') }}
        </button>
      </div>
    </div>

    <table>
      <thead>
        <tr>
          <th>{{ $t('licence.table.name') }}</th>
          <th>{{ $t('licence.table.firstname') }}</th>
          <th>{{ $t('licence.table.sport') }}</th>
          <th>{{ $t('licence.table.status') }}</th>
          <th>{{ $t('licence.table.dateEnd') }}</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="licence in licences" :key="licence.id">
          <td>{{ licence.firstName }}</td>
          <td>{{ licence.lastName }}</td>
          <td>{{ licence.sportName }}</td>
          <td>
            <template v-if="isActive(licence)">
              <i class="fa-solid fa-circle-check"></i>
            </template>
            <template v-else>
              <i class="fa-solid fa-x"></i>
            </template>
          </td>
          <td>
            {{ formatDate(licence.endDate) }}
          </td>
          <td v-if="isUnlock" class="updateTd">
            <button class="updateBtn" @click="goToEdit(licence)">
              <i class="fa-solid fa-pen-to-square"></i>
            </button>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useLicenceEditStore } from '../../utils/stores/licenceEditStore.js'

const isUnlock = ref(false)

const props = defineProps({
  licences: {
    type: Array,
    default: () => [],
  },
})

const formatDate = (dateStr) => {
  const [year, month, day] = dateStr.split('-').map(Number)
  return new Date(year, month - 1, day).toLocaleDateString(navigator.language, {
    year: 'numeric',
    month: 'long',
    day: 'numeric',
  })
}

const displayAllBtn = () => {
  isUnlock.value = true
}
const hideAllBtn = () => {
  isUnlock.value = false
}

const emit = defineEmits(['navigate'])
const store = useLicenceEditStore()

const goToEdit = (licence) => {
  store.setLicence(licence)
  emit('navigate', 'editLicence')
}

const isActive = (licence) => {
  return new Date() >= new Date(licence.startDate) && new Date() <= new Date(licence.endDate)
}

const nbLicence = computed(() => props.licences.length)

const nbLicenceActive = computed(() => props.licences.filter((licence) => isActive(licence)).length)

const nbLicenceInactive = computed(
  () => props.licences.filter((licence) => !isActive(licence)).length,
)
</script>

<style scoped>
#container-table-licence {
  margin: 40px 30px 0 70px;
  width: auto;
}

#actions {
  display: flex;
  align-items: center;
  justify-content: space-between;
  flex-wrap: wrap;
  gap: 10px;
  margin: 20px 0;
}

.stats {
  display: flex;
  gap: 10px;
}

.stat {
  background: #1f2620;
  border-radius: 8px;
  padding: 8px 18px;
  text-align: center;
  border: 1px solid rgba(255, 255, 255, 0.07);
}

.stat-n {
  font-size: 20px;
  font-weight: 700;
  color: #e8ede9;
  font-family: sans-serif;
}

.stat-n.ok {
  color: #6ee7b7;
}
.stat-n.ko {
  color: #fca5a5;
}

.stat-l {
  font-size: 11px;
  color: #4d6355;
  margin-top: 1px;
  font-family: sans-serif;
  text-transform: uppercase;
  letter-spacing: 0.04em;
}

.updateButtonUnlock {
  background: #2d6a4f;
  color: white;
  border: none;
  border-radius: 8px;
  padding: 10px 24px;
  font-size: 14px;
  font-weight: 600;
  cursor: pointer;
  font-family: sans-serif;
  transition:
    background 0.15s,
    box-shadow 0.15s;
}

.updateButtonUnlock:hover {
  background: #245a41;
  box-shadow: 0 0 16px rgba(45, 106, 79, 0.35);
}

.updateButtonUnlock:active {
  transform: scale(0.97);
}

table {
  width: 100%;
  border-collapse: collapse;
  font-size: 13px;
  font-family: sans-serif;
}

thead tr {
  background: #252c26;
  border-bottom: 1px solid rgba(255, 255, 255, 0.07);
}

thead th {
  text-align: center;
  padding: 11px 16px;
  font-size: 11px;
  font-weight: 700;
  color: #4d6355;
  text-transform: uppercase;
  letter-spacing: 0.06em;
}

tbody tr {
  border-bottom: 1px solid rgba(255, 255, 255, 0.05);
  transition: background 0.15s;
}

tbody tr:hover {
  background: rgba(255, 255, 255, 0.03);
}

tbody td {
  text-align: center;
  padding: 11px 16px;
  color: #7a9180;
  vertical-align: middle;
}

.fa-circle-check {
  color: #6ee7b7;
}

.fa-x {
  color: #fca5a5;
}

.updateTd {
  width: 60px;
}

.updateBtn {
  color: #6ee7b7;
  background: rgba(45, 106, 79, 0.2);
  border: 1px solid rgba(110, 231, 183, 0.2);
  border-radius: 6px;
  padding: 5px 9px;
  cursor: pointer;
  transition:
    background 0.15s,
    box-shadow 0.15s;
}

.updateBtn:hover {
  background: rgba(45, 106, 79, 0.35);
  box-shadow: 0 0 8px rgba(45, 106, 79, 0.3);
}

.updateBtn:active {
  transform: scale(0.9);
}
</style>
