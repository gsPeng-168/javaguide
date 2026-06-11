import { createRouter, createWebHistory } from 'vue-router'
import Layout from '../views/Layout.vue'
import Home from '../views/Home.vue'
import Knowledge from '../views/Knowledge.vue'
import Interview from '../views/Interview.vue'
import AiAssistant from '../views/AiAssistant.vue'
import Login from '../views/Login.vue'

const routes = [
  { path: '/login', component: Login },
  {
    path: '/',
    component: Layout,
    children: [
      { path: '', component: Home },
      { path: 'knowledge', component: Knowledge },
      { path: 'interview', component: Interview },
      { path: 'ai', component: AiAssistant }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  
  if (to.path !== '/login' && !token) {
    next('/login')
  } else if (to.path === '/login' && token) {
    next('/')
  } else {
    next()
  }
})

export default router
