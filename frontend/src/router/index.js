import {createRouter, createWebHistory} from 'vue-router'
import UserView from '../views/UserView.vue'
//import AdminView from '../views/AdminView.vue'

const routes = createRouter({
    history:createWebHistory(import.meta.env.BASE_URL),
    routes:[
        {
            path:'/',
            name:'user',
            component:UserView
        },
        // {
        //     path:'/admin',
        //     name:'admin',
        //     component:AdminView
        // }
    ]
})
export default routes