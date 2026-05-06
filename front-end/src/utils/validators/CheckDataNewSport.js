import { useI18n } from 'vue-i18n'

export const checkAllDataNewSport = (sportName, indoor, outdoor, selectedWeather, error) => {

  const { t } = useI18n()

  if (sportName.value.trim() === '' || sportName.value.length >= 30) {
    error.value = t('sport.error.name')
    return false
  }
  if (!indoor.value && !outdoor.value) {
    error.value = t('sport.error.inoutdoor')
    return false
  }
  if (selectedWeather.value.length === 0) {
    error.value = t('sport.error.weather')
    return false
  }
  return true
}
