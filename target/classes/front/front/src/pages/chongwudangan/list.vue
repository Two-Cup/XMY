<template>
	<div>
		<div class="breadcrumb-preview">
			<el-breadcrumb :separator="''">
				<el-breadcrumb-item class="item1" to="/"><a>首页</a></el-breadcrumb-item>
				<el-breadcrumb-item class="item2" v-for="(item, index) in breadcrumbItem" :key="index"><a>{{item.name}}</a></el-breadcrumb-item>
			</el-breadcrumb>
		</div>
		<div v-if="centerType" class="back_box">
			<el-button class="backBtn" size="mini" @click="backClick">
				<span class="icon iconfont icon-jiantou33"></span>
				<span class="text">返回</span>
			</el-button>
		</div>
		<div class="list-preview">
			<el-form :inline="true" :model="formSearch" class="list-form-pv">
				<el-form-item class="list-item">
					<div class="lable">宠物名称：</div>
					<el-input v-model="formSearch.chongwumingcheng" placeholder="宠物名称" @keydown.enter.native="getList(1, curFenlei)" clearable></el-input>
				</el-form-item>
				<el-form-item class="list-item">
					<div class="lable">宠物类型：</div>
					<el-input v-model="formSearch.chongwuleixing" placeholder="宠物类型" @keydown.enter.native="getList(1, curFenlei)" clearable></el-input>
				</el-form-item>
				<el-button class="list-search-btn" v-if=" true " type="primary" @click="getList(1, curFenlei)">
					<i class="el-icon-search"></i>
					查询
				</el-button>
				<el-button class="list-add-btn" v-if="isAuth('chongwudangan','新增')" type="primary" @click="addClick">
					<i class="el-icon-plus"></i>
					新增
				</el-button>
			</el-form>
			<div class="list">
				<div class="list3 index-pv1">
					<div v-for="(item, index) in dataList" :key="index" @click.stop="toDetail(item)" class="list-item animation-box">
						<div class="item-info">
							<div>
								<div class="name">{{item.chongwumingcheng}}</div>
								<div class="time_item">
									<span class="icon iconfont icon-shijian21"></span>
									<span class="label">宠物类型：</span>
									<span class="text">{{item.chongwuleixing}}</span>
								</div>
								<div class="time_item">
									<span class="icon iconfont icon-shijian21"></span>
									<span class="label">性别：</span>
									<span class="text">{{item.xingbie}}</span>
								</div>
								<div class="time_item">
									<span class="icon iconfont icon-shijian21"></span>
									<span class="label">年龄：</span>
									<span class="text">{{item.nianling}}</span>
								</div>
								<div class="time_item">
									<span class="icon iconfont icon-shijian21"></span>
									<span class="label">宠物品种：</span>
									<span class="text">{{item.zhonglei}}</span>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>

			<el-pagination
				background
				id="pagination"
				class="pagination"
				:pager-count="7"
				:page-size="pageSize"
				prev-text="<"
				next-text=">"
				:hide-on-single-page="true"
				:layout='["total","prev","pager","next"].join()'
				:total="total"
				:page-sizes="pageSizes"
				@current-change="curChange"
				@size-change="sizeChange"
				@prev-click="prevClick"
				@next-click="nextClick"
				></el-pagination>
		</div>
	</div>
</template>
<script>
	export default {
		data() {
			return {
				baseUrl: '',
				breadcrumbItem: [
					{
						name: '宠物档案'
					}
				],
				formSearch: {
					chongwumingcheng: '',
					chongwuleixing: '',
				},
				dataList: [],
				total: 1,
				pageSize: 12,
				pageSizes: [],
				totalPage: 1,
				curFenlei: '全部',
				centerType:false,
				sortType: 'id',
				sortOrder: 'desc',
			}
		},
		async created() {
			if(this.$route.query.centerType&&this.$route.query.centerType!=0){
				this.centerType = true
			}
			this.baseUrl = this.$config.baseUrl;
			this.getList(1, '全部');
		},
		watch:{
			$route(newValue){
				this.getList(1, newValue.query.homeFenlei);
			}
		},
		methods: {
			getList(page, fenlei, ref = '') {
				let params = {
					page,
					limit: this.pageSize,
				};
				let searchWhere = {};
				if (this.formSearch.chongwumingcheng != '') searchWhere.chongwumingcheng = '%' + this.formSearch.chongwumingcheng + '%';
				if (this.formSearch.chongwuleixing != '') searchWhere.chongwuleixing = '%' + this.formSearch.chongwuleixing + '%';
				let user = JSON.parse(localStorage.getItem('sessionForm'))
				if (this.sortType) searchWhere.sort = this.sortType
				if (this.sortOrder) searchWhere.order = this.sortOrder
				this.$http.get(`chongwudangan/${this.centerType?'page':'list'}`, {params: Object.assign(params, searchWhere)}).then(res => {
					if (res.data.code == 0) {
						this.dataList = res.data.data.list;
						this.total = Number(res.data.data.total);
						this.pageSize = Number(res.data.data.pageSize);
						this.totalPage = res.data.data.totalPage;
						if(this.pageSizes.length==0){
							this.pageSizes = [this.pageSize, this.pageSize*2, this.pageSize*3, this.pageSize*5];
						}
					}
				});
			},
			curChange(page) {
				this.getList(page);
			},
			prevClick(page) {
				this.getList(page);
			},
			sizeChange(size){
				this.pageSize = size
				this.getList(1);
			},
			nextClick(page) {
				this.getList(page);
			},
			toDetail(item) {
				let params = {
					id: item.id
				}
				if(this.centerType){
					params.centerType = 1
				}
				this.$router.push({path: '/index/chongwudanganDetail', query: params});
			},
			addClick() {
				let params = {}
				if(this.centerType){
					params.centerType = 1
				}
				this.$router.push({path: '/index/chongwudanganAdd', query: params});
			},
			backClick() {
				this.$router.push({path: '/index/center'});
			},
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.list-preview {
		padding: 30px calc((100% - 1200px)/2);
		background: #EDF0FA;
		display: flex;
		width: 100%;
		align-items: flex-start;
		position: relative;
		flex-wrap: wrap;
		.list-form-pv {
			padding: 10px;
			margin: 0  auto;
			background: none;
			display: flex;
			width: 1200px;
			align-items: center;
			flex-wrap: wrap;
			height: auto;
			order: 1;
			.list-item {
				margin: 0 10px 10px 0;
				background: none;
				width: auto;
				/deep/.el-form-item__content {
					display: flex;
				}
				.lable {
					padding: 0;
					color: #44446D;
					white-space: nowrap;
					display: inline-block;
					width: auto;
					font-size: 14px;
					line-height: 42px;
					text-align: center;
				}
				.el-input {
					width: calc(100% - 0px);
				}
				.el-input /deep/ .el-input__inner {
					border: 1px solid #44446D;
					border-radius: 20px;
					padding: 0 10px;
					margin: 0;
					color: #333;
					width: 100%;
					font-size: 14px;
					line-height: 42px;
					height: 42px;
				}
			}
			.list-search-btn {
				cursor: pointer;
				border: 0;
				border-radius: 30px;
				padding: 0px 15px;
				margin: 0 10px 10px 0;
				outline: none;
				color: #fff;
				background: #FFD99D;
				width: auto;
				font-size: 14px;
				line-height: 42px;
				height: 42px;
				i {
					margin: 0 10px 0 0;
					color: #fff;
					font-size: 14px;
				}
			}
			.list-add-btn {
				cursor: pointer;
				border: 0;
				border-radius: 30px;
				padding: 0px 15px;
				margin: 0 10px 10px 0;
				outline: none;
				color: #fff;
				background: #44446D;
				width: auto;
				font-size: 14px;
				line-height: 42px;
				height: 42px;
				i {
					margin: 0 10px 0 0;
					color: #fff;
					font-size: 14px;
				}
			}
		}
		.list {
			margin: 0 auto;
			width: 1200px;
			order: 4;
			.index-pv1 .animation-box {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				z-index: initial;
			}
				
			.index-pv1 .animation-box:hover {
				transform: rotate(0) scale(1.02) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
				z-index: 1;
			}
			.list3 {
				padding: 0;
				display: flex;
				width: 100%;
				flex-wrap: wrap;
				height: auto;
				.list-item {
					border: 1px solid #44446D;
					cursor: pointer;
					padding: 20px;
					margin: 10px;
					align-content: center;
					background: #CCDAF1;
					display: flex;
					width: calc(33.33% - 20px);
					font-size: 0;
					align-items: center;
					position: relative;
					height: auto;
					.item-info {
						padding: 0 10px;
						overflow: hidden;
						flex: 1;
						display: flex;
						flex-wrap: wrap;
						height: auto;
						.name {
							padding: 0 10px;
							color: #000000;
							font-size: 16px;
							font-weight: bold;
							border-color: #44446D;
							border-width: 0 0 1px 0;
							line-height: 36px;
							border-style: solid;
						}
						.time_item {
							padding: 0 10px;
							border-color: #44446D;
							border-width: 0 0 1px 0;
							border-style: solid;
							.icon {
								margin: 0 2px 0 0;
								color: #44446D;
								font-size: 12px;
								line-height: 28px;
							}
							.label {
								color: #44446D;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #44446D;
								font-size: 12px;
								line-height: 1.5;
							}
						}
					}
				}
				.list-item:hover {
					background: #44446D;
					.item-info {
						.name {
							color: #fff;
						}
						.time_item {
							.icon {
								color: #fff;
							}
							.label {
								color: #fff;
							}
							.text {
								color: #fff;
							}
						}
					}
				}
			}
		}
	}
</style>
