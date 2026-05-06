import { createApp } from 'vue'
import { createPinia } from 'pinia'
import App from './App.vue'
import '../public/css/style.css'
import i18n from '@/utils/internationalisation/i18n.js'

const app = createApp(App)

app.use(createPinia())
app.use(i18n)
app.mount('#app')
