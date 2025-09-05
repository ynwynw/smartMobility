	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import news from '@/views/news/list'
	import dingdanquxiao from '@/views/dingdanquxiao/list'
	import goupiaodingdan from '@/views/goupiaodingdan/list'
	import gongjiaoluxian from '@/views/gongjiaoluxian/list'
    import menu_manage from '@/views/menu_manage/list'
	import users from '@/views/users/list'
	import dingdanzhifu from '@/views/dingdanzhifu/list'
	import chepiaoxinxi from '@/views/chepiaoxinxi/list'
	import yonghu from '@/views/yonghu/list'
	import tongzhixinxi from '@/views/tongzhixinxi/list'
	import chezhanxinxi from '@/views/chezhanxinxi/list'
	import pingjiafankui from '@/views/pingjiafankui/list'
	import config from '@/views/config/list'

export const routes = [{
		path: '/login',
		name: 'login',
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: '首页',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true
			}
		}, {
			path: '/updatepassword',
			name: '修改密码',
			component: () => import('../views/updatepassword.vue')
		}
		
		,{
			path: '/news',
			name: '系统公告',
			component: news
		}
		,{
			path: '/dingdanquxiao',
			name: '订单取消',
			component: dingdanquxiao
		}
		,{
			path: '/goupiaodingdan',
			name: '购票订单',
			component: goupiaodingdan
		}
		,{
			path: '/gongjiaoluxian',
			name: '公交路线',
			component: gongjiaoluxian
		}
        ,{
            path: '/menu',
            name: '菜单权限管理',
            component: menu_manage
        }
		,{
			path: '/users',
			name: '管理员',
			component: users
		}
		,{
			path: '/dingdanzhifu',
			name: '订单支付',
			component: dingdanzhifu
		}
		,{
			path: '/chepiaoxinxi',
			name: '车票信息',
			component: chepiaoxinxi
		}
		,{
			path: '/yonghu',
			name: '用户',
			component: yonghu
		}
		,{
			path: '/tongzhixinxi',
			name: '通知信息',
			component: tongzhixinxi
		}
		,{
			path: '/chezhanxinxi',
			name: '车站信息',
			component: chezhanxinxi
		}
		,{
			path: '/pingjiafankui',
			name: '评价反馈',
			component: pingjiafankui
		}
		,{
			path: '/config',
			name: '轮播图',
			component: config
		}
		]
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
