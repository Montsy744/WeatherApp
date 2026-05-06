<template>
  <Header></Header>
  <NavBar @navigate="currentPage = $event" />
  <main>
    <div id="home" v-if="currentPage === 'home'">
      <SearchForm @search-result="handleSearchResult" />
      <DisplayLicence :licences="licences" @navigate="currentPage = $event" />
    </div>
    <div id="sport" v-show="currentPage === 'sport'">
      <SportForm />
    </div>
    <div id="licence" v-if="currentPage === 'licence'">
      <LicenceForm @navigate="currentPage = $event" />
    </div>
    <div id="licence" v-if="currentPage === 'editLicence'">
      <LicenceForm @navigate="currentPage = $event" :isEditMode="true" />
    </div>
  </main>
</template>

<script>
import { ref, defineComponent } from 'vue'
import Header from './components/section/Header.vue'
import SearchForm from '@/components/section/SearchForm.vue'
import DisplayLicence from '@/components/section/DisplayLicence.vue'
import NavBar from '@/components/section/NavBar.vue'
import SportForm from '@/components/section/SportForm.vue'
import LicenceForm from '@/components/section/LicenceForm.vue'

export default defineComponent({
  components: { LicenceForm, SportForm, NavBar, DisplayLicence, SearchForm, Header },
  setup() {
    const licences = ref([])
    const currentPage = ref('home')

    const handleSearchResult = (data) => {
      licences.value = data
    }

    return { licences, handleSearchResult, currentPage }
  },
})
</script>