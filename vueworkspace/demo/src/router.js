import { createRouter, createWebHashHistory } from 'vue-router'
//import HomeView from './views/HomeView.vue'
// import AboutView from './views/AboutView.vue'
import LoginView from './views/LoginView.vue'


const routes = [
  {
    path: '/',
    name: 'login',
    component: LoginView
  },
  // {
  //   path: '/about',
  //   name: 'about',
  //   // route level code-splitting
  //   // this generates a separate chunk (about.[hash].js) for this route
  //   // which is lazy-loaded when the route is visited.
  //   component: AboutView
  // },
  // {
  //   path: '/login',
  //   name: 'login',
  //   // route level code-splitting
  //   // this generates a separate chunk (about.[hash].js) for this route
  //   // which is lazy-loaded when the route is visited.
  //   component: () => import('./views/LoginView.vue')
  //   },    
  {
    path: '/menu',
    name: 'menu',
    // route level code-splitting
    // this generates a separate chunk (about.[hash].js) for this route
    // which is lazy-loaded when the route is visited.
    component: () => import('./views/MenuView.vue')
  },
  {
  path: '/customer',
  name: 'customer',
  // route level code-splitting
  // this generates a separate chunk (about.[hash].js) for this route
  // which is lazy-loaded when the route is visited.
  component: () => import('./views/CustomerView.vue')
  },
  {
    path: '/test',
    name: 'test',
    // route level code-splitting
    // this generates a separate chunk (about.[hash].js) for this route
    // which is lazy-loaded when the route is visited.
    component: () => import('./views/TestView.vue')
    },
    
    {
      path: '/usermanage',
      name: 'usermanage',
      // route level code-splitting
      // this generates a separate chunk (about.[hash].js) for this route
      // which is lazy-loaded when the route is visited.
      component: () => import('./views/UserManageView.vue')
     },
     {
        path: '/userbuymain',
        name: 'userbuymain',
        // route level code-splitting
        // this generates a separate chunk (about.[hash].js) for this route
        // which is lazy-loaded when the route is visited.
        component: () => import('./views/UserBuyMainView.vue')
     },
     {
          path: '/cart',
          name: 'cart',
          // route level code-splitting
          // this generates a separate chunk (about.[hash].js) for this route
          // which is lazy-loaded when the route is visited.
          component: () => import('./views/CartView.vue')
     },
    {
      path: '/userlist',
      name: 'userlist',
      // route level code-splitting
      // this generates a separate chunk (about.[hash].js) for this route
      // which is lazy-loaded when the route is visited.
      component: () => import('./views/UserListView.vue')
      },
      {
        path: '/orderquery',
        name: 'orderquery',
        // route level code-splitting
        // this generates a separate chunk (about.[hash].js) for this route
        // which is lazy-loaded when the route is visited.
        component: () => import('./views/OrderQueryView.vue')
        },
        {
          path: '/TicketManage',
          name: 'TicketManage',
          // route level code-splitting
          // this generates a separate chunk (about.[hash].js) for this route
          // which is lazy-loaded when the route is visited.
          component: () => import('./views/TicketManageView.vue')
          }, 
          {
            path: '/TicketBuyMain',
            name: 'TicketBuyMain',
            // route level code-splitting
            // this generates a separate chunk (about.[hash].js) for this route
            // which is lazy-loaded when the route is visited.
            component: () => import('./views/TicketBuyMainView.vue')
            }, 
            {
              path: '/TicketCart',
              name: 'TicketCart',
              // route level code-splitting
              // this generates a separate chunk (about.[hash].js) for this route
              // which is lazy-loaded when the route is visited.
              component: () => import('./views/TicketCartView.vue')
              }, 
              {
                path: '/TicketOrderQuery',
                name: 'TicketOrderQuery',
                // route level code-splitting
                // this generates a separate chunk (about.[hash].js) for this route
                // which is lazy-loaded when the route is visited.
                component: () => import('./views/TicketOrderQueryView.vue')
                }    
]

const router = createRouter({
  history: createWebHashHistory(),
  routes
})

export default router
