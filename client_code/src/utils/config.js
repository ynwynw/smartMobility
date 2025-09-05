const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
			menuList:[
				{
					name: '公交路线',
					icon: 'icon-common31',
					child:[

						{
							name:'公交路线',
                            url:'/index/gongjiaoluxianList'

						},
					]
				},
				{
					name: '车站信息',
					icon: 'icon-common19',
					child:[

						{
							name:'车站信息',
                            url:'/index/chezhanxinxiList'

						},
					]
				},
				{
					name: '车票信息',
					icon: 'icon-common8',
					child:[

						{
							name:'车票信息',
                            url:'/index/chepiaoxinxiList'

						},
					]
				},
				{
					name: '行程规划',
					icon: 'icon-common43',
					child:[

						{
							name:'行程规划',
                            url:'/index/xingchengguihuaList'

						},
					]
				},
				{
					name: '系统公告',
					icon: 'icon-common12',
					child:[

						{
							name:'系统公告',
                            url:'/index/newsList'

						},
					]
				},
			]
        }
    },
    getProjectName(){
        return {
            projectName: `基于spring boot的智慧出行系统设计与实现`
        } 
    }
}
export default config
