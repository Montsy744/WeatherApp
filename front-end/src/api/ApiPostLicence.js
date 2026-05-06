import { postLicence } from '../../Constant/index.js'

export const postNewLicence = async (personFirstName, personName, sportChoix, dateStart, dateEnd, isError) => {
  const response = await fetch(postLicence, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({
      firstname: personFirstName.value,
      lastname: personName.value,
      sportName: sportChoix.value,
      startDate: dateStart.value,
      endDate: dateEnd.value,
    }),
  })
  if (!response.ok) {
    isError.value = true
  }
}

