import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Storeup from '../pages/storeup/list'
import AddrList from '../pages/shop-address/list'
import AddrAdd from '../pages/shop-address/addOrUpdate'
import Order from '../pages/shop-order/list'
import OrderConfirm from '../pages/shop-order/confirm'
import Cart from '../pages/shop-cart/list'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import payList from '../pages/pay'

import shangjiaList from '../pages/shangjia/list'
import shangjiaDetail from '../pages/shangjia/detail'
import shangjiaAdd from '../pages/shangjia/add'
import yonghuList from '../pages/yonghu/list'
import yonghuDetail from '../pages/yonghu/detail'
import yonghuAdd from '../pages/yonghu/add'
import chongwuyongpinList from '../pages/chongwuyongpin/list'
import chongwuyongpinDetail from '../pages/chongwuyongpin/detail'
import chongwuyongpinAdd from '../pages/chongwuyongpin/add'
import shangpinleixingList from '../pages/shangpinleixing/list'
import shangpinleixingDetail from '../pages/shangpinleixing/detail'
import shangpinleixingAdd from '../pages/shangpinleixing/add'
import taocanleixingList from '../pages/taocanleixing/list'
import taocanleixingDetail from '../pages/taocanleixing/detail'
import taocanleixingAdd from '../pages/taocanleixing/add'
import huliqingxitaocanList from '../pages/huliqingxitaocan/list'
import huliqingxitaocanDetail from '../pages/huliqingxitaocan/detail'
import huliqingxitaocanAdd from '../pages/huliqingxitaocan/add'
import yiliaofuwuList from '../pages/yiliaofuwu/list'
import yiliaofuwuDetail from '../pages/yiliaofuwu/detail'
import yiliaofuwuAdd from '../pages/yiliaofuwu/add'
import fuwuyuyueList from '../pages/fuwuyuyue/list'
import fuwuyuyueDetail from '../pages/fuwuyuyue/detail'
import fuwuyuyueAdd from '../pages/fuwuyuyue/add'
import yiliaoyuyueList from '../pages/yiliaoyuyue/list'
import yiliaoyuyueDetail from '../pages/yiliaoyuyue/detail'
import yiliaoyuyueAdd from '../pages/yiliaoyuyue/add'
import liulangmaoxinxiList from '../pages/liulangmaoxinxi/list'
import liulangmaoxinxiDetail from '../pages/liulangmaoxinxi/detail'
import liulangmaoxinxiAdd from '../pages/liulangmaoxinxi/add'
import lingyangshenqingList from '../pages/lingyangshenqing/list'
import lingyangshenqingDetail from '../pages/lingyangshenqing/detail'
import lingyangshenqingAdd from '../pages/lingyangshenqing/add'
import guihaixinxiList from '../pages/guihaixinxi/list'
import guihaixinxiDetail from '../pages/guihaixinxi/detail'
import guihaixinxiAdd from '../pages/guihaixinxi/add'
import couponList from '../pages/coupon/list'
import couponDetail from '../pages/coupon/detail'
import couponAdd from '../pages/coupon/add'
import mycouponList from '../pages/mycoupon/list'
import mycouponDetail from '../pages/mycoupon/detail'
import mycouponAdd from '../pages/mycoupon/add'
import chargerecordList from '../pages/chargerecord/list'
import chargerecordDetail from '../pages/chargerecord/detail'
import chargerecordAdd from '../pages/chargerecord/add'
import newstypeList from '../pages/newstype/list'
import newstypeDetail from '../pages/newstype/detail'
import newstypeAdd from '../pages/newstype/add'
import discusschongwuyongpinList from '../pages/discusschongwuyongpin/list'
import discusschongwuyongpinDetail from '../pages/discusschongwuyongpin/detail'
import discusschongwuyongpinAdd from '../pages/discusschongwuyongpin/add'
import discusshuliqingxitaocanList from '../pages/discusshuliqingxitaocan/list'
import discusshuliqingxitaocanDetail from '../pages/discusshuliqingxitaocan/detail'
import discusshuliqingxitaocanAdd from '../pages/discusshuliqingxitaocan/add'
import discussyiliaofuwuList from '../pages/discussyiliaofuwu/list'
import discussyiliaofuwuDetail from '../pages/discussyiliaofuwu/detail'
import discussyiliaofuwuAdd from '../pages/discussyiliaofuwu/add'
import discussliulangmaoxinxiList from '../pages/discussliulangmaoxinxi/list'
import discussliulangmaoxinxiDetail from '../pages/discussliulangmaoxinxi/detail'
import discussliulangmaoxinxiAdd from '../pages/discussliulangmaoxinxi/add'
import chongwufuwujiluList from '../pages/chongwufuwujilu/list'
import chongwufuwujiluDetail from '../pages/chongwufuwujilu/detail'
import chongwufuwujiluAdd from '../pages/chongwufuwujilu/add'
import fuwupaibanList from '../pages/fuwupaiban/list'
import fuwupaibanDetail from '../pages/fuwupaiban/detail'
import fuwupaibanAdd from '../pages/fuwupaiban/add'
import chongwudanganList from '../pages/chongwudangan/list'
import chongwudanganDetail from '../pages/chongwudangan/detail'
import chongwudanganAdd from '../pages/chongwudangan/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'storeup',
					component: Storeup
				},
                {
                    path: 'shop-address/list',
                    component: AddrList
                },
                {
                    path: 'shop-address/addOrUpdate',
                    component: AddrAdd
                },
				{
					path: 'shop-order/order',
					component: Order
				},
				{
					path: 'cart',
					component: Cart
				},
				{
					path: 'shop-order/orderConfirm',
					component: OrderConfirm
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'shangjia',
					component: shangjiaList
				},
				{
					path: 'shangjiaDetail',
					component: shangjiaDetail
				},
				{
					path: 'shangjiaAdd',
					component: shangjiaAdd
				},
				{
					path: 'yonghu',
					component: yonghuList
				},
				{
					path: 'yonghuDetail',
					component: yonghuDetail
				},
				{
					path: 'yonghuAdd',
					component: yonghuAdd
				},
				{
					path: 'chongwuyongpin',
					component: chongwuyongpinList
				},
				{
					path: 'chongwuyongpinDetail',
					component: chongwuyongpinDetail
				},
				{
					path: 'chongwuyongpinAdd',
					component: chongwuyongpinAdd
				},
				{
					path: 'shangpinleixing',
					component: shangpinleixingList
				},
				{
					path: 'shangpinleixingDetail',
					component: shangpinleixingDetail
				},
				{
					path: 'shangpinleixingAdd',
					component: shangpinleixingAdd
				},
				{
					path: 'taocanleixing',
					component: taocanleixingList
				},
				{
					path: 'taocanleixingDetail',
					component: taocanleixingDetail
				},
				{
					path: 'taocanleixingAdd',
					component: taocanleixingAdd
				},
				{
					path: 'huliqingxitaocan',
					component: huliqingxitaocanList
				},
				{
					path: 'huliqingxitaocanDetail',
					component: huliqingxitaocanDetail
				},
				{
					path: 'huliqingxitaocanAdd',
					component: huliqingxitaocanAdd
				},
				{
					path: 'yiliaofuwu',
					component: yiliaofuwuList
				},
				{
					path: 'yiliaofuwuDetail',
					component: yiliaofuwuDetail
				},
				{
					path: 'yiliaofuwuAdd',
					component: yiliaofuwuAdd
				},
				{
					path: 'fuwuyuyue',
					component: fuwuyuyueList
				},
				{
					path: 'fuwuyuyueDetail',
					component: fuwuyuyueDetail
				},
				{
					path: 'fuwuyuyueAdd',
					component: fuwuyuyueAdd
				},
				{
					path: 'yiliaoyuyue',
					component: yiliaoyuyueList
				},
				{
					path: 'yiliaoyuyueDetail',
					component: yiliaoyuyueDetail
				},
				{
					path: 'yiliaoyuyueAdd',
					component: yiliaoyuyueAdd
				},
				{
					path: 'liulangmaoxinxi',
					component: liulangmaoxinxiList
				},
				{
					path: 'liulangmaoxinxiDetail',
					component: liulangmaoxinxiDetail
				},
				{
					path: 'liulangmaoxinxiAdd',
					component: liulangmaoxinxiAdd
				},
				{
					path: 'lingyangshenqing',
					component: lingyangshenqingList
				},
				{
					path: 'lingyangshenqingDetail',
					component: lingyangshenqingDetail
				},
				{
					path: 'lingyangshenqingAdd',
					component: lingyangshenqingAdd
				},
				{
					path: 'guihaixinxi',
					component: guihaixinxiList
				},
				{
					path: 'guihaixinxiDetail',
					component: guihaixinxiDetail
				},
				{
					path: 'guihaixinxiAdd',
					component: guihaixinxiAdd
				},
				{
					path: 'coupon',
					component: couponList
				},
				{
					path: 'couponDetail',
					component: couponDetail
				},
				{
					path: 'couponAdd',
					component: couponAdd
				},
				{
					path: 'mycoupon',
					component: mycouponList
				},
				{
					path: 'mycouponDetail',
					component: mycouponDetail
				},
				{
					path: 'mycouponAdd',
					component: mycouponAdd
				},
				{
					path: 'chargerecord',
					component: chargerecordList
				},
				{
					path: 'chargerecordDetail',
					component: chargerecordDetail
				},
				{
					path: 'chargerecordAdd',
					component: chargerecordAdd
				},
				{
					path: 'newstype',
					component: newstypeList
				},
				{
					path: 'newstypeDetail',
					component: newstypeDetail
				},
				{
					path: 'newstypeAdd',
					component: newstypeAdd
				},
				{
					path: 'discusschongwuyongpin',
					component: discusschongwuyongpinList
				},
				{
					path: 'discusschongwuyongpinDetail',
					component: discusschongwuyongpinDetail
				},
				{
					path: 'discusschongwuyongpinAdd',
					component: discusschongwuyongpinAdd
				},
				{
					path: 'discusshuliqingxitaocan',
					component: discusshuliqingxitaocanList
				},
				{
					path: 'discusshuliqingxitaocanDetail',
					component: discusshuliqingxitaocanDetail
				},
				{
					path: 'discusshuliqingxitaocanAdd',
					component: discusshuliqingxitaocanAdd
				},
				{
					path: 'discussyiliaofuwu',
					component: discussyiliaofuwuList
				},
				{
					path: 'discussyiliaofuwuDetail',
					component: discussyiliaofuwuDetail
				},
				{
					path: 'discussyiliaofuwuAdd',
					component: discussyiliaofuwuAdd
				},
				{
					path: 'discussliulangmaoxinxi',
					component: discussliulangmaoxinxiList
				},
				{
					path: 'discussliulangmaoxinxiDetail',
					component: discussliulangmaoxinxiDetail
				},
				{
					path: 'discussliulangmaoxinxiAdd',
					component: discussliulangmaoxinxiAdd
				},
				{
					path: 'chongwufuwujilu',
					component: chongwufuwujiluList
				},
				{
					path: 'chongwufuwujiluDetail',
					component: chongwufuwujiluDetail
				},
				{
					path: 'chongwufuwujiluAdd',
					component: chongwufuwujiluAdd
				},
				{
					path: 'fuwupaiban',
					component: fuwupaibanList
				},
				{
					path: 'fuwupaibanDetail',
					component: fuwupaibanDetail
				},
				{
					path: 'fuwupaibanAdd',
					component: fuwupaibanAdd
				},
				{
					path: 'chongwudangan',
					component: chongwudanganList
				},
				{
					path: 'chongwudanganDetail',
					component: chongwudanganDetail
				},
				{
					path: 'chongwudanganAdd',
					component: chongwudanganAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
