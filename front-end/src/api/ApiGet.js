 export const fetchGetByUrl = async (url) => {
  const response = await fetch(url)
  if (!response.ok) {
    throw new Error(`Erreur HTTP : ${response.status} ${response.statusText}`)
  }
  return await response.json()
}
