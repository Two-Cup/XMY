import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
	import discusshuliqingxitaocan from '@/views/modules/discusshuliqingxitaocan/list'
	import news from '@/views/modules/news/list'
	import taocanleixing from '@/views/modules/taocanleixing/list'
	import coupon from '@/views/modules/coupon/list'
	import huliqingxitaocan from '@/views/modules/huliqingxitaocan/list'
	import lingyangshenqing from '@/views/modules/lingyangshenqing/list'
	import yiliaoyuyue from '@/views/modules/yiliaoyuyue/list'
	import shangjia from '@/views/modules/shangjia/list'
	import chongwuyongpin from '@/views/modules/chongwuyongpin/list'
	import yiliaofuwu from '@/views/modules/yiliaofuwu/list'
	import guihaixinxi from '@/views/modules/guihaixinxi/list'
	import yonghu from '@/views/modules/yonghu/list'
	import liulangmaoxinxi from '@/views/modules/liulangmaoxinxi/list'
	import discussliulangmaoxinxi from '@/views/modules/discussliulangmaoxinxi/list'
	import fuwuyuyue from '@/views/modules/fuwuyuyue/list'
	import orders from '@/views/modules/orders/list'
	import shangpinleixing from '@/views/modules/shangpinleixing/list'
	import config from '@/views/modules/config/list'
	import discusschongwuyongpin from '@/views/modules/discusschongwuyongpin/list'
	import discussyiliaofuwu from '@/views/modules/discussyiliaofuwu/list'
	import newstype from '@/views/modules/newstype/list'
	import chongwufuwujilu from '@/views/modules/chongwufuwujilu/list'
	import fuwupaiban from '@/views/modules/fuwupaiban/list'
	import chongwudangan from '@/views/modules/chongwudangan/list'


//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/discusshuliqingxitaocan',
		name: '宠物服务项目评论',
		component: discusshuliqingxitaocan
	}
	,{
		path: '/news',
		name: '公告信息',
		component: news
	}
	,{
		path: '/taocanleixing',
		name: '套餐类型',
		component: taocanleixing
	}
	,{
		path: '/coupon',
		name: '优惠券',
		component: coupon
	}
	,{
		path: '/huliqingxitaocan',
		name: '宠物服务项目',
		component: huliqingxitaocan
	}
	,{
		path: '/lingyangshenqing',
		name: '领养申请',
		component: lingyangshenqing
	}
	,{
		path: '/yiliaoyuyue',
		name: '医疗预约',
		component: yiliaoyuyue
	}
	,{
		path: '/shangjia',
		name: '服务员工',
		component: shangjia
	}
	,{
		path: '/chongwuyongpin',
		name: '宠物用品',
		component: chongwuyongpin
	}
	,{
		path: '/yiliaofuwu',
		name: '医疗服务',
		component: yiliaofuwu
	}
	,{
		path: '/guihaixinxi',
		name: '归还信息',
		component: guihaixinxi
	}
	,{
		path: '/yonghu',
		name: '用户',
		component: yonghu
	}
	,{
		path: '/liulangmaoxinxi',
		name: '宠物信息',
		component: liulangmaoxinxi
	}
	,{
		path: '/discussliulangmaoxinxi',
		name: '宠物信息评论',
		component: discussliulangmaoxinxi
	}
	,{
		path: '/fuwuyuyue',
		name: '服务预约',
		component: fuwuyuyue
	}
	,{
		path: '/orders/:status',
		name: '订单管理',
		component: orders
	}
	,{
		path: '/shangpinleixing',
		name: '商品类型',
		component: shangpinleixing
	}
	,{
		path: '/config',
		name: '轮播图管理',
		component: config
	}
	,{
		path: '/discusschongwuyongpin',
		name: '宠物用品评论',
		component: discusschongwuyongpin
	}
	,{
		path: '/discussyiliaofuwu',
		name: '医疗服务评论',
		component: discussyiliaofuwu
	}
	,{
		path: '/newstype',
		name: '公告信息分类',
		component: newstype
	}
	,{
		path: '/chongwufuwujilu',
		name: '宠物服务记录',
		component: chongwufuwujilu
	}
	,{
		path: '/fuwupaiban',
		name: '服务排班',
		component: fuwupaiban
	}
	,{
		path: '/chongwudangan',
		name: '宠物档案',
		component: chongwudangan
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
