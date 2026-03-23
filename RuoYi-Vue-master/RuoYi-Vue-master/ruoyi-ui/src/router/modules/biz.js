/**
 * biz.js 最终版：仅用于菜单跳转，不参与前端菜单渲染
 */
import Layout from '@/layout'

const bizRoutes = [
  // 商品管理：仅跳转，无菜单显示
  {
    path: '/product',
    component: Layout,
    redirect: '/product/list', // 点击菜单自动跳转到列表页
    children: [
      {
        path: 'list',
        component: () => import('@/views/biz/product/index')
      }
    ]
  },
  // 订单管理：仅跳转
  {
    path: '/order',
    component: Layout,
    redirect: '/order/list',
    children: [
      {
        path: 'list',
        component: () => import('@/views/biz/order/index')
      }
    ]
  },
  // 供应商管理：仅跳转
  {
    path: '/supplier',
    component: Layout,
    redirect: '/supplier/list',
    children: [
      {
        path: 'list',
        component: () => import('@/views/biz/supplier/index')
      }
    ]
  },
  // 售后管理：仅跳转
  {
    path: '/afterSale',
    component: Layout,
    redirect: '/afterSale/list',
    children: [
      {
        path: 'list',
        component: () => import('@/views/biz/afterSale/index')
      }
    ]
  }
]

export default bizRoutes
