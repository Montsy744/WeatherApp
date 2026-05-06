import { postSport } from '../../Constant/index.js'

export const postNewSport = async (
  sportName,
  indoor,
  outdoor,
  selectedWeather,
  isError
) => {
  const response = await fetch(postSport, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({
      name: sportName.value,
      indoor: indoor.value,
      outdoor: outdoor.value,
      preferences: selectedWeather.value,
    }),
  })

  if (!response.ok) {
    isError.value = true
  }
}