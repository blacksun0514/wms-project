import { createRouter, createWebHistory } from 'vue-router'
import { ElMessage } from 'element-plus'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue')
  },
  {
    path: '/',
    name: 'Layout',
    component: () => import('../components/Layout.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: '/dashboard',
        name: 'Dashboard',
        component: () => import('../views/Dashboard.vue')
      },
      {
        path: '/inventory/manage',
        name: 'InventoryManage',
        component: () => import('../views/InventoryManage.vue')
      },
      {
        path: '/inbound/manage',
        name: 'InboundManage',
        component: () => import('../views/InboundManage.vue')
      },
      {
        path: '/outbound/manage',
        name: 'OutboundManage',
        component: () => import('../views/OutboundManage.vue')
      },
      {
        path: '/warehouse/manage',
        name: 'WarehouseManage',
        component: () => import('../views/WarehouseManage.vue')
      },
      {
        path: '/product/manage',
        name: 'ProductManage',
        component: () => import('../views/ProductManage.vue')
      },
      {
        path: '/user/manage',
        name: 'UserManage',
        component: () => import('../views/UserManage.vue')
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const userId = localStorage.getItem('userId')
  if (to.path === '/login') {
    if (userId) {
      next('/dashboard')
    } else {
      next()
    }
  } else {
    if (!userId) {
      ElMessage.warning('请先登录')
      next('/login')
    } else {
      next()
    }
  }
})

export default router