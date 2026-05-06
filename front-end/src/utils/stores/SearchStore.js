import { defineStore } from 'pinia'
import { ref } from 'vue'


export const useSearchStore = defineStore('searchSave', () =>{
  const search = ref({
    status: '',
    sport: '',
    weather: [],
    indoor: false,
    outdoor: false,
  })

  const setSearch = (newSearch) => {
    search.value = { ...newSearch }
  }

  return { search, setSearch }
})