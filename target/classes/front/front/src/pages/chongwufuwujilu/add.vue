<template>
	<div class="add-update-preview">
		<el-form
			class="add-update-form"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="90px"
			>
			<el-form-item class="add-item" label="宠物名称" prop="chongwumingcheng">
				<el-input v-model="ruleForm.chongwumingcheng" 
					placeholder="宠物名称" clearable :disabled=" false  ||ro.chongwumingcheng"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="宠物类型" prop="chongwuleixing">
				<el-input v-model="ruleForm.chongwuleixing" 
					placeholder="宠物类型" clearable :disabled=" false  ||ro.chongwuleixing"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="服务类型" prop="fuwuleixing">
				<el-input v-model="ruleForm.fuwuleixing" 
					placeholder="服务类型" clearable :disabled=" false  ||ro.fuwuleixing"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="服务内容" prop="fuwuneirong">
				<el-input v-model="ruleForm.fuwuneirong" 
					placeholder="服务内容" clearable :disabled=" false  ||ro.fuwuneirong"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="用户账号" prop="yonghuzhanghao">
				<el-input v-model="ruleForm.yonghuzhanghao"
					placeholder="用户账号" clearable :disabled=" false  ||ro.yonghuzhanghao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="服务员工账号" prop="shangjiazhanghao">
				<el-input v-model="ruleForm.shangjiazhanghao" 
					placeholder="服务员工账号" clearable :disabled=" false  ||ro.shangjiazhanghao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="联系电话" prop="lianxidianhua">
				<el-input v-model="ruleForm.lianxidianhua" 
					placeholder="联系电话" clearable :disabled=" false  ||ro.lianxidianhua"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="服务时间" prop="fuwushijian">
				<el-input v-model="ruleForm.fuwushijian" 
					placeholder="服务时间" clearable :disabled=" false  ||ro.fuwushijian"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="备注" prop="beizhu">
				<el-input v-model="ruleForm.beizhu" 
					placeholder="备注" clearable :disabled=" false  ||ro.beizhu"></el-input>
			</el-form-item>

			<el-form-item class="add-btn-item">
				<el-button class="submitBtn"  type="primary" @click="onSubmit">
					<span class="icon iconfont icon-kaitongfuwu"></span>
					<span class="text">提交</span>
				</el-button>
				<el-button class="closeBtn" @click="back()">
					<span class="icon iconfont icon-shanchu1"></span>
					<span class="text">取消</span>
				</el-button>
			</el-form-item>
		</el-form>
	</div>
</template>
<script>
	export default {
		data() {
			return {
				id: '',
				baseUrl: '',
				ro:{
					chongwumingcheng : false,
					chongwuleixing : false,
					fuwuleixing : false,
					fuwuneirong : false,
					yonghuzhanghao : false,
					shangjiazhanghao : false,
					lianxidianhua : false,
					fuwushijian : false,
					beizhu : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					chongwumingcheng: '',
					chongwuleixing: '',
					fuwuleixing: '',
					fuwuneirong: '',
					yonghuzhanghao: '',
					shangjiazhanghao: '',
					lianxidianhua: '',
					fuwushijian: '',
					beizhu: '',
				},
				rules: {
					chongwumingcheng: [
						{ required: true, message: '请输入宠物名称', trigger: 'blur' },
					],
					chongwuleixing: [
						{ required: true, message: '请输入宠物类型', trigger: 'blur' },
					],
					fuwuleixing: [
						{ required: true, message: '请输入服务类型', trigger: 'blur' },
					],
					fuwuneirong: [
						{ required: true, message: '请输入服务内容', trigger: 'blur' },
					],
					yonghuzhanghao: [
						{ required: true, message: '请输入用户账号', trigger: 'blur' },
					],
					lianxidianhua: [
						{ required: true, message: '请输入联系电话', trigger: 'blur' },
					],
					fuwushijian: [
						{ required: true, message: '请输入服务时间', trigger: 'blur' },
					],
				}
			};
		},
		created() {
			this.baseUrl = this.$config.baseUrl;
			let type = this.$route.query.type?this.$route.query.type:'';
			let ro = this.$route.query.ro?this.$route.query.ro:'';
			if(type){
				this.type = type;
				if(type=='cross'){
					let obj = JSON.parse(localStorage.getItem('crossObj'));
					for (let o in obj){
						if(o=='chongwumingcheng'){
							this.ruleForm.chongwumingcheng = obj[o];
							this.ro.chongwumingcheng = true;
							continue;
						}
						if(o=='chongwuleixing'){
							this.ruleForm.chongwuleixing = obj[o];
							this.ro.chongwuleixing = true;
							continue;
						}
						if(o=='fuwuleixing'){
							this.ruleForm.fuwuleixing = obj[o];
							this.ro.fuwuleixing = true;
							continue;
						}
						if(o=='fuwuneirong'){
							this.ruleForm.fuwuneirong = obj[o];
							this.ro.fuwuneirong = true;
							continue;
						}
						if(o=='yonghuzhanghao'){
							this.ruleForm.yonghuzhanghao = obj[o];
							this.ro.yonghuzhanghao = true;
							continue;
						}
						if(o=='shangjiazhanghao'){
							this.ruleForm.shangjiazhanghao = obj[o];
							this.ro.shangjiazhanghao = true;
							continue;
						}
						if(o=='lianxidianhua'){
							this.ruleForm.lianxidianhua = obj[o];
							this.ro.lianxidianhua = true;
							continue;
						}
						if(o=='fuwushijian'){
							this.ruleForm.fuwushijian = obj[o];
							this.ro.fuwushijian = true;
							continue;
						}
						if(o=='beizhu'){
							this.ruleForm.beizhu = obj[o];
							this.ro.beizhu = true;
							continue;
						}
					}
				}
			}
			if(ro){
				this.ro = JSON.parse(ro);
			}
			if(this.$route.query.id){
				this.id = this.$route.query.id;
				this.getInfo();
			}
		},
		methods: {
			getInfo() {
				this.$http.get(`chongwufuwujilu/detail/${this.id}`,{}).then(res=>{
					if(res.data&&res.data.code==0){
						this.ruleForm = res.data.data;
					}
				});
			},
			onSubmit() {
				this.$refs["ruleForm"].validate(valid => {
					if (valid) {
						this.$http.post(`chongwufuwujilu/${!this.ruleForm.id ? "save" : "update"}`, this.ruleForm).then(res => {
							if (res.data.code == 0) {
								this.$message({
									message: "操作成功",
									type: "success",
									duration: 1500,
									onClose: () => {
										this.back();
									}
								});
							} else {
								this.$message.error(res.data.msg);
							}
						});
					}
				});
			},
			back() {
				this.$router.go(-1);
			}
		}
	}
</script>
<style lang="scss" scoped>
	.add-update-preview {
		padding: 20px;
		margin: 0 auto;
		background: #EDF0FA;
		width: 100%;
		.add-update-form {
			margin: 0 auto;
			background: #fff;
			width: 800px;
			.add-item {
				margin: 0 0 20px;
				/deep/ .el-form-item__label {
					padding: 0 10px 0 0;
					color: #666;
					display: inline-block;
					width: 90px;
					font-size: 14px;
					line-height: 40px;
					text-align: right;
				}
				.el-input {
					width: 100%;
				}
				.el-input /deep/ .el-input__inner {
					border: 1px solid #DCDFE6;
					border-radius: 4px;
					padding: 0 15px;
					outline: none;
					color: #333;
					width: 100%;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
				}
				.el-select {
					width: 100%;
				}
				.el-select /deep/ .el-input__inner {
					border: 1px solid #DCDFE6;
					border-radius: 4px;
					padding: 0 15px;
					outline: none;
					color: #333;
					width: 100%;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
				}
				.el-date-editor {
					width: 100%;
				}
				.el-date-editor /deep/ .el-input__inner {
					border: 1px solid #DCDFE6;
					border-radius: 4px;
					padding: 0 15px;
					outline: none;
					color: #333;
					width: 100%;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
				}
			}
			.add-btn-item {
				margin: 30px 0 0;
				display: flex;
				justify-content: center;
				align-items: center;
				.submitBtn {
					border: 0;
					cursor: pointer;
					border-radius: 4px;
					padding: 0 20px;
					margin: 0 10px;
					outline: none;
					color: #fff;
					background: #44446D;
					width: auto;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
					.icon {
						margin: 0 5px 0 0;
						color: #fff;
						font-size: 14px;
					}
					.text {
						color: #fff;
					}
				}
				.closeBtn {
					border: 1px solid #44446D;
					cursor: pointer;
					border-radius: 4px;
					padding: 0 20px;
					margin: 0 10px;
					outline: none;
					color: #44446D;
					background: #fff;
					width: auto;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
					.icon {
						margin: 0 5px 0 0;
						color: #44446D;
						font-size: 14px;
					}
					.text {
						color: #44446D;
					}
				}
			}
		}
	}
</style>
