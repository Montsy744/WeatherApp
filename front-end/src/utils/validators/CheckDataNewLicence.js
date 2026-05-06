import { useI18n } from 'vue-i18n'



export const checkDataNewLicence = (personFirstName, personName, sportChoix, dateStart, dateEnd, error) => {
  const { t } = useI18n()

  if(personFirstName.value.trim() === '' || personFirstName.value.trim().length === 30) {
    error.value = t('licence.error.firstname')
    return false;
  }
  if (personName.value.trim() === '' || personName.value.trim().length === 30) {
    error.value = t('licence.error.name')
    return false
  }

  if (sportChoix.value.trim() === '') {
    error.value = t('licence.error.sport')
    return false
  }

  if (!dateStart.value) {
    error.value = t('licence.error.date.start')
    return false;
  }
  if (!dateEnd.value) {
    error.value = t('licence.error.date.end')
    return false;
  }
  if (new Date(dateStart.value) >= new Date(dateEnd.value)) {
    error.value = t('licence.error.date.order')
    return false;
  }
  return true
}