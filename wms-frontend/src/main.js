import { createApp } from 'vue'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import App from './App.vue'
import router from './router'

const app = createApp(App)

app.use(ElementPlus)
app.use(router)

app.config.errorHandler = (err, instance, info) => {
  console.error('Vue 全局错误:', err)
  console.error('错误信息:', info)
}

app.mount('#app')