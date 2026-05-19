<template>
	<div>
		<div class="breadcrumb-preview">
			<el-breadcrumb :separator="''">
				<el-breadcrumb-item class="item1" to="/"><a>首页</a></el-breadcrumb-item>
				<el-breadcrumb-item class="item2" v-for="(item, index) in breadcrumbItem" :key="index" :to="'/index/chongwufuwujilu?centerType=' + (centerType?'1':'0')"><a>{{item.name}}</a></el-breadcrumb-item>
				<el-breadcrumb-item class="item3"><a href="javascript:void(0);">详情</a></el-breadcrumb-item>
			</el-breadcrumb>
		</div>
		<div class="back_box">
			<el-button class="backBtn" size="mini" @click="backClick">
				<span class="icon iconfont icon-jiantou33"></span>
				<span class="text">返回</span>
			</el-button>
		</div>
		<div class="detail-preview">
			<div class="attr">
				<div class="info">
					<div class="title-item">
						<div class="detail-title">
							{{detail.chongwumingcheng}}
						</div>
					</div>
					<div class="item">
						<div class="lable">宠物名称</div>
						<div class="text "  >{{detail.chongwumingcheng}}</div>
					</div>
					<div class="item">
						<div class="lable">宠物类型</div>
						<div class="text "  >{{detail.chongwuleixing}}</div>
					</div>
					<div class="item">
						<div class="lable">服务类型</div>
						<div class="text "  >{{detail.fuwuleixing}}</div>
					</div>
					<div class="item">
						<div class="lable">服务内容</div>
						<div class="text "  >{{detail.fuwuneirong}}</div>
					</div>
					<div class="item">
						<div class="lable">用户账号</div>
						<div class="text "  >{{detail.yonghuzhanghao}}</div>
					</div>
					<div class="item">
						<div class="lable">服务员工账号</div>
						<div class="text "  >{{detail.shangjiazhanghao}}</div>
					</div>
					<div class="item">
						<div class="lable">联系电话</div>
						<div class="text "  >{{detail.lianxidianhua}}</div>
					</div>
					<div class="item">
						<div class="lable">服务时间</div>
						<div class="text "  >{{detail.fuwushijian}}</div>
					</div>
					<div class="item">
						<div class="lable">备注</div>
						<div class="text "  >{{detail.beizhu}}</div>
					</div>
					<div class="item">
						<div class="lable">创建时间</div>
						<div class="text "  >{{detail.addtime}}</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</template>
<script>
	export default {
		data() {
			return {
				tablename: 'chongwufuwujilu',
				baseUrl: '',
				breadcrumbItem: [
					{
						name: '宠物服务记录'
					}
				],
				title: '',
				id: 0,
				detail: {},
				centerType: false,
			}
		},
		created() {
			if(this.$route.query.centerType&&this.$route.query.centerType!=0) {
				this.centerType = true
			}
			this.init();
		},
		methods: {
			init() {
				this.id = this.$route.query.id
				this.baseUrl = this.$config.baseUrl;
				this.$http.get(this.tablename + '/detail/'  + this.id, {}).then(res => {
					if (res.data.code == 0) {
						this.detail = res.data.data;
						this.title = this.detail.chongwumingcheng;
						this.$forceUpdate();
					}
				});
			},
			backClick(){
				let params = {}
				if(this.centerType){
					params.centerType = 1
				}
				this.$router.push({path: '/index/chongwufuwujilu', query: params});
			},
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.detail-preview {
		padding: 30px calc((100% - 1200px)/2);
		background: #EDF0FA;
		display: flex;
		width: 100%;
		align-items: flex-start;
		position: relative;
		flex-wrap: wrap;
		.attr {
			margin: 0 auto;
			background: #CCDAF1;
			width: 1200px;
			order: 1;
			.info {
				padding: 20px;
				display: flex;
				width: 100%;
				flex-wrap: wrap;
				height: auto;
				.title-item {
					padding: 0 10px;
					margin: 0 0 20px;
					color: #000;
					background: #FFD99D;
					width: 100%;
					font-size: 18px;
					line-height: 40px;
					text-align: center;
					.detail-title {
						font-weight: bold;
					}
				}
				.item {
					padding: 0 10px;
					margin: 10px 0;
					display: flex;
					width: 50%;
					align-items: center;
					.lable {
						padding: 0 10px;
						color: #44446D;
						white-space: nowrap;
						display: inline-block;
						width: 120px;
						font-size: 14px;
						line-height: 36px;
						text-align: right;
					}
					.text {
						flex: 1;
						padding: 0 10px;
						color: #000;
						font-size: 14px;
						line-height: 36px;
					}
				}
			}
		}
	}
</style>
