<template>
	<div class="add-update-preview">
		<el-form
			class="add-update-form"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="90px"
			>
			<el-form-item class="add-item" label="排班日期" prop="paibianriqi">
				<el-input v-model="ruleForm.paibianriqi" 
					placeholder="排班日期" clearable :disabled=" false  ||ro.paibianriqi"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="星期" prop="xingqi">
				<el-input v-model="ruleForm.xingqi" 
					placeholder="星期" clearable :disabled=" false  ||ro.xingqi"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="上班时间" prop="shangban">
				<el-input v-model="ruleForm.shangban" 
					placeholder="上班时间" clearable :disabled=" false  ||ro.shangban"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="下班时间" prop="xiaban">
				<el-input v-model="ruleForm.xiaban" 
					placeholder="下班时间" clearable :disabled=" false  ||ro.xiaban"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="服务员工账号" prop="shangjiazhanghao">
				<el-input v-model="ruleForm.shangjiazhanghao" 
					placeholder="服务员工账号" clearable :disabled=" false  ||ro.shangjiazhanghao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="联系电话" prop="lianxidianhua">
				<el-input v-model="ruleForm.lianxidianhua" 
					placeholder="联系电话" clearable :disabled=" false  ||ro.lianxidianhua"></el-input>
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
					paibianriqi : false,
					xingqi : false,
					shangban : false,
					xiaban : false,
					shangjiazhanghao : false,
					lianxidianhua : false,
					beizhu : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					paibianriqi: '',
					xingqi: '',
					shangban: '',
					xiaban: '',
					shangjiazhanghao: '',
					lianxidianhua: '',
					beizhu: '',
				},
				rules: {
					paibianriqi: [
						{ required: true, message: '请输入排班日期', trigger: 'blur' },
					],
					xingqi: [
						{ required: true, message: '请输入星期', trigger: 'blur' },
					],
					shangban: [
						{ required: true, message: '请输入上班时间', trigger: 'blur' },
					],
					xiaban: [
						{ required: true, message: '请输入下班时间', trigger: 'blur' },
					],
					shangjiazhanghao: [
						{ required: true, message: '请输入服务员工账号', trigger: 'blur' },
					],
					lianxidianhua: [
						{ required: true, message: '请输入联系电话', trigger: 'blur' },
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
						if(o=='paibianriqi'){
							this.ruleForm.paibianriqi = obj[o];
							this.ro.paibianriqi = true;
							continue;
						}
						if(o=='xingqi'){
							this.ruleForm.xingqi = obj[o];
							this.ro.xingqi = true;
							continue;
						}
						if(o=='shangban'){
							this.ruleForm.shangban = obj[o];
							this.ro.shangban = true;
							continue;
						}
						if(o=='xiaban'){
							this.ruleForm.xiaban = obj[o];
							this.ro.xiaban = true;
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
				this.$http.get(`fuwupaiban/detail/${this.id}`,{}).then(res=>{
					if(res.data&&res.data.code==0){
						this.ruleForm = res.data.data;
					}
				});
			},
			onSubmit() {
				this.$refs["ruleForm"].validate(valid => {
					if (valid) {
						this.$http.post(`fuwupaiban/${!this.ruleForm.id ? "save" : "update"}`, this.ruleForm).then(res => {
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
					border:1px solid #DCDFE6;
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
