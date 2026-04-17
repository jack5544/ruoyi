import Layout from '@/layout'

const financeRouter = {
  path: '/finance',
  component: Layout,
  redirect: '/finance/upload',
  name: 'Finance',
  alwaysShow: true,
  meta: {
    title: '财务管理',
    icon: 'money'
  },
  children: [
    {
      path: 'upload',
      component: () => import('@/views/finance/upload/index.vue'),
      name: 'FinanceUpload',
      meta: {
        title: '财务文件上传',
        icon: 'documentation'
      }
    }
  ]
}

export default financeRouter
