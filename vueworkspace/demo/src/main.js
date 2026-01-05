import { createApp } from 'vue'
import App from './App.vue'
//import axios from 'axios'
//import App from './views/MenuView.vue'

import router from './router'
import store from './store'
import ElementPlus from 'element-plus'
import "element-plus/dist/index.css"

/*
router.beforeEach((to,from,next)=>{
    let username=sessionStorage.getItem("username");
    if (!((to.path=='/login')||(to.path=='/')||(to.path=='/about')||(to.path=='/main') )){
        if(username==null){
            router.push('/login');
         }
    }
    next();
});
*/
createApp(App).use(store).use(ElementPlus).use(router).mount('#app')
