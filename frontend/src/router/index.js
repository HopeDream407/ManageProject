import Vue from 'vue'
import VueRouter from 'vue-router'
import Layout from '@/views/Layout.vue'

Vue.use(VueRouter)

const routes = [
  {
    path: '/',
    component: Layout,
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/Dashboard.vue'),
        meta: { title: '首页' }
      },
      {
        path: 'organization',
        name: 'Organization',
        component: () => import('@/views/Organization.vue'),
        meta: { title: '机构管理' }
      },
      {
        path: 'employee',
        name: 'Employee',
        component: () => import('@/views/Employee.vue'),
        meta: { title: '员工管理' }
      },
      {
        path: 'rule',
        name: 'Rule',
        component: () => import('@/views/PointRule.vue'),
        meta: { title: '积分规则' }
      },
      {
        path: 'record',
        name: 'Record',
        component: () => import('@/views/PointRecord.vue'),
        meta: { title: '积分记录' }
      },
      {
        path: 'entry',
        name: 'Entry',
        component: () => import('@/views/PointEntry.vue'),
        meta: { title: '积分录入' }
      },
      {
        path: 'statistics',
        name: 'Statistics',
        component: () => import('@/views/Statistics.vue'),
        meta: { title: '统计分析' }
      }
    ]
  }
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

export default router
