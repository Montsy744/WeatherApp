import { getLicenceCriteriaBase } from '../../../Constant/index.js'

export const buildUrl = (activeChoix, sportChoix, selectedWeather, isIndoor, isOutdoor) => {
  let url = new URL(getLicenceCriteriaBase)
  url = buildActive(url, activeChoix.value)
  url = buildSport(url, sportChoix.value)
  url = buildWeather(url, selectedWeather.value)
  url = buildIndoor(url, isIndoor.value)
  url = buildOutdoor(url, isOutdoor.value)

  return url
}

const buildActive = (url, activeChoix) => {
  if (activeChoix !== '') {
    url.searchParams.set('isActive', activeChoix)
  }
  return url
}

const buildSport = (url, sportChoix) => {
  if (sportChoix !== '') {
    url.searchParams.set('sportName', sportChoix)
  }
  return url
}

const buildWeather = (url, selectedWeather) => {
  if (selectedWeather.length !== 0) {
    selectedWeather.forEach((weather) => {
      url.searchParams.set('weatherTypeList', weather)
    })
  }
  return url
}

const buildIndoor = (url, isIndoor) => {
  if(isIndoor) {
    url.searchParams.set('indoor', isIndoor)
  }
  return url;
}

const buildOutdoor = (url, isOutdoor) => {
  if(isOutdoor) {
    url.searchParams.set('outdoor', isOutdoor)
  }
  return url;
}
