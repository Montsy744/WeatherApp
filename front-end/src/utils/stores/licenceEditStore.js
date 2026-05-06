import { defineStore } from 'pinia'
import { ref } from 'vue'

export const useLicenceEditStore = defineStore('licenceEdit', () => {
  const licenceToEdit = ref(null)

  const setLicence = (licence) => {
    licenceToEdit.value = licence
  }
  const clearLicence = () => {
    licenceToEdit.value = null
  }

  return { licenceToEdit, setLicence, clearLicence }
})
