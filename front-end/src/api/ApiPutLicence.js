import { putLicenceUrl } from '../../Constant/index.js'

export const putLicence = async (
  idPerson,
  idSport,
  dateStart,
  dateEnd,
  isError
) => {
  const response = await fetch(`${putLicenceUrl}/${idPerson}/${idSport}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({
      startDate: dateStart.value,
      endDate: dateEnd.value,
    }),
  })

  if (!response.ok) {
    isError.value = true
  }
}