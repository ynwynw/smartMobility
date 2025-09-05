import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'
import login from '../views/pages/login.vue'
import newsList from '@/views/pages/news/list'
import yonghuList from '@/views/pages/yonghu/list'
import yonghuDetail from '@/views/pages/yonghu/formModel'
import yonghuAdd from '@/views/pages/yonghu/formAdd'
import yonghuRegister from '@/views/pages/yonghu/register'
import yonghuCenter from '@/views/pages/yonghu/center'
import chezhanxinxiList from '@/views/pages/chezhanxinxi/list'
import chezhanxinxiDetail from '@/views/pages/chezhanxinxi/formModel'
import chezhanxinxiAdd from '@/views/pages/chezhanxinxi/formAdd'
import chepiaoxinxiList from '@/views/pages/chepiaoxinxi/list'
import chepiaoxinxiDetail from '@/views/pages/chepiaoxinxi/formModel'
import chepiaoxinxiAdd from '@/views/pages/chepiaoxinxi/formAdd'
import goupiaodingdanList from '@/views/pages/goupiaodingdan/list'
import goupiaodingdanDetail from '@/views/pages/goupiaodingdan/formModel'
import goupiaodingdanAdd from '@/views/pages/goupiaodingdan/formAdd'
import dingdanzhifuList from '@/views/pages/dingdanzhifu/list'
import dingdanzhifuDetail from '@/views/pages/dingdanzhifu/formModel'
import dingdanzhifuAdd from '@/views/pages/dingdanzhifu/formAdd'
import dingdanquxiaoList from '@/views/pages/dingdanquxiao/list'
import dingdanquxiaoDetail from '@/views/pages/dingdanquxiao/formModel'
import dingdanquxiaoAdd from '@/views/pages/dingdanquxiao/formAdd'
import pingjiafankuiList from '@/views/pages/pingjiafankui/list'
import pingjiafankuiDetail from '@/views/pages/pingjiafankui/formModel'
import pingjiafankuiAdd from '@/views/pages/pingjiafankui/formAdd'
import gongjiaoluxianList from '@/views/pages/gongjiaoluxian/list'
import gongjiaoluxianDetail from '@/views/pages/gongjiaoluxian/formModel'
import gongjiaoluxianAdd from '@/views/pages/gongjiaoluxian/formAdd'
import xingchengguihuaList from '@/views/pages/xingchengguihua/list'
import xingchengguihuaDetail from '@/views/pages/xingchengguihua/formModel'
import xingchengguihuaAdd from '@/views/pages/xingchengguihua/formAdd'
import tongzhixinxiList from '@/views/pages/tongzhixinxi/list'
import tongzhixinxiDetail from '@/views/pages/tongzhixinxi/formModel'
import tongzhixinxiAdd from '@/views/pages/tongzhixinxi/formAdd'
import emailregistercodeList from '@/views/pages/emailregistercode/list'
import emailregistercodeDetail from '@/views/pages/emailregistercode/formModel'
import emailregistercodeAdd from '@/views/pages/emailregistercode/formAdd'

const routes = [{
		path: '/',
		redirect: '/index/home'
	},
	{
		path: '/index',
		component: index,
		children: [{
			path: 'home',
			component: home
		}
		, {
			path: 'newsList',
			component: newsList
		}
		, {
			path: 'yonghuList',
			component: yonghuList
		}, {
			path: 'yonghuDetail',
			component: yonghuDetail
		}, {
			path: 'yonghuAdd',
			component: yonghuAdd
		}
		, {
			path: 'yonghuCenter',
			component: yonghuCenter
		}
		, {
			path: 'chezhanxinxiList',
			component: chezhanxinxiList
		}, {
			path: 'chezhanxinxiDetail',
			component: chezhanxinxiDetail
		}, {
			path: 'chezhanxinxiAdd',
			component: chezhanxinxiAdd
		}
		, {
			path: 'chepiaoxinxiList',
			component: chepiaoxinxiList
		}, {
			path: 'chepiaoxinxiDetail',
			component: chepiaoxinxiDetail
		}, {
			path: 'chepiaoxinxiAdd',
			component: chepiaoxinxiAdd
		}
		, {
			path: 'goupiaodingdanList',
			component: goupiaodingdanList
		}, {
			path: 'goupiaodingdanDetail',
			component: goupiaodingdanDetail
		}, {
			path: 'goupiaodingdanAdd',
			component: goupiaodingdanAdd
		}
		, {
			path: 'dingdanzhifuList',
			component: dingdanzhifuList
		}, {
			path: 'dingdanzhifuDetail',
			component: dingdanzhifuDetail
		}, {
			path: 'dingdanzhifuAdd',
			component: dingdanzhifuAdd
		}
		, {
			path: 'dingdanquxiaoList',
			component: dingdanquxiaoList
		}, {
			path: 'dingdanquxiaoDetail',
			component: dingdanquxiaoDetail
		}, {
			path: 'dingdanquxiaoAdd',
			component: dingdanquxiaoAdd
		}
		, {
			path: 'pingjiafankuiList',
			component: pingjiafankuiList
		}, {
			path: 'pingjiafankuiDetail',
			component: pingjiafankuiDetail
		}, {
			path: 'pingjiafankuiAdd',
			component: pingjiafankuiAdd
		}
		, {
			path: 'gongjiaoluxianList',
			component: gongjiaoluxianList
		}, {
			path: 'gongjiaoluxianDetail',
			component: gongjiaoluxianDetail
		}, {
			path: 'gongjiaoluxianAdd',
			component: gongjiaoluxianAdd
		}
		, {
			path: 'xingchengguihuaList',
			component: xingchengguihuaList
		}, {
			path: 'xingchengguihuaDetail',
			component: xingchengguihuaDetail
		}, {
			path: 'xingchengguihuaAdd',
			component: xingchengguihuaAdd
		}
		, {
			path: 'tongzhixinxiList',
			component: tongzhixinxiList
		}, {
			path: 'tongzhixinxiDetail',
			component: tongzhixinxiDetail
		}, {
			path: 'tongzhixinxiAdd',
			component: tongzhixinxiAdd
		}
		, {
			path: 'emailregistercodeList',
			component: emailregistercodeList
		}, {
			path: 'emailregistercodeDetail',
			component: emailregistercodeDetail
		}, {
			path: 'emailregistercodeAdd',
			component: emailregistercodeAdd
		}
		]
	},
	{
		path: '/login',
		component: login
	}
	,{
		path: '/yonghuRegister',
		component: yonghuRegister
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})

export default router
