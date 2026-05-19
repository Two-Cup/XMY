export default {
	baseUrl: 'http://localhost:8080/springboot95sc1cb6/',
	name: '/springboot95sc1cb6',
	indexNav: [
		{
			name: '宠物用品',
			url: '/index/chongwuyongpin',
		},
		{
			name: '宠物服务项目',
			url: '/index/huliqingxitaocan',
		},
		{
			name: '医疗服务',
			url: '/index/yiliaofuwu',
		},
		{
			name: '宠物信息',
			url: '/index/liulangmaoxinxi',
		},
		{
			name: '公告信息',
			url: '/index/news'
		},
	],
	cateList: [
		{
			name: '公告信息',
			refTable: 'newstype',
			refColumn: 'typename',
		},
	]
}
