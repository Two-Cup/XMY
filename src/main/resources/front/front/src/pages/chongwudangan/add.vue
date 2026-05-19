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
			<el-form-item class="add-item" label="性别" prop="xingbie">
				<el-input v-model="ruleForm.xingbie" 
					placeholder="性别" clearable :disabled=" false  ||ro.xingbie"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="年龄" prop="nianling">
				<el-input v-model="ruleForm.nianling" 
					placeholder="年龄" clearable :disabled=" false  ||ro.nianling"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="种类" prop="zhonglei">
				<el-input v-model="ruleForm.zhonglei" 
					placeholder="种类" clearable :disabled=" false  ||ro.zhonglei"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="图重" prop="tuzhong">
				<el-input v-model="ruleForm.tuzhong" 
					placeholder="图重" clearable :disabled=" false  ||ro.tuzhong"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="体重" prop="tizhong">
				<el-input v-model="ruleForm.tizhong" 
					placeholder="体重" clearable :disabled=" false  ||ro.tizhong"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="图片" v-if="type!='cross' || (type=='cross' && !ro.tupian)" prop="tupian">
				<file-upload
					tip="点击上传图片"
					action="file/upload"
					:limit="3"
					:multiple="true"
					:fileUrls="ruleForm.tupian?ruleForm.tupian:''"
					@change="tupianUploadChange"
					></file-upload>
			</el-form-item>
			<el-form-item class="add-item" v-else label="图片" prop="tupian">
				<img v-if="ruleForm.tupian.substring(0,4)=='http'" class="upload-img" v-bind:key="index" :src="ruleForm.tupian.split(',')[0]">
				<img v-else class="upload-img" v-bind:key="index" v-for="(item,index) in ruleForm.tupian.split(',')" :src="baseUrl+item">
			</el-form-item>
			<el-form-item class="add-item" label="用户账号" prop="yonghuzhanghao">
				<el-input v-model="ruleForm.yonghuzhanghao" 
					placeholder="用户账号" clearable :disabled=" false  ||ro.yonghuzhanghao"></el-input>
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
					chongwumingcheng : false,
					chongwuleixing : false,
					xingbie : false,
					nianling : false,
					zhonglei : false,
					tuzhong : false,
					tizhong : false,
					tupian : false,
					yonghuzhanghao : false,
					lianxidianhua : false,
					beizhu : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					chongwumingcheng: '',
					chongwuleixing: '',
					xingbie: '',
					nianling: '',
					zhonglei: '',
					tuzhong: '',
					tizhong: '',
					tupian: '',
					yonghuzhanghao: '',
					lianxidianhua: '',
					beizhu: '',
				},
				rules: {
					chongwumingcheng: [
						{ required: true, message: '请输入宠物名称', trigger: 'blur' },
					],
					chongwuleixing: [
						{ required: true, message: '请输入宠物类型', trigger: 'blur' },
					],
					xingbie: [
						{ required: true, message: '请输入性别', trigger: 'blur' },
					],
					nianling: [
						{ required: true, message: '请输入年龄', trigger: 'blur' },
					],
					zhonglei: [
						{ required: true, message: '请输入种类', trigger: 'blur' },
					],
					tuzhong: [
						{ required: true, message: '请输入图重', trigger: 'blur' },
					],
					tizhong: [
						{ required: true, message: '请输入体重', trigger: 'blur' },
					],
					yonghuzhanghao: [
						{ required: true, message: '请输入用户账号', trigger: 'blur' },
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
						if(o=='xingbie'){
							this.ruleForm.xingbie = obj[o];
							this.ro.xingbie = true;
							continue;
						}
						if(o=='nianling'){
							this.ruleForm.nianling = obj[o];
							this.ro.nianling = true;
							continue;
						}
						if(o=='zhonglei'){
							this.ruleForm.zhonglei = obj[o];
							this.ro.zhonglei = true;
							continue;
						}
						if(o=='tuzhong'){
							this.ruleForm.tuzhong = obj[o];
							this.ro.tuzhong = true;
							continue;
						}
						if(o=='tizhong'){
							this.ruleForm.tizhong = obj[o];
							this.ro.tizhong = true;
							continue;
						}
						if(o=='tupian'){
							this.ruleForm.tupian = obj[o];
							this.ro.tupian = true;
							continue;
						}
						if(o=='yonghuzhanghao'){
							this.ruleForm.yonghuzhanghao = obj[o];
							this.ro.yonghuzhanghao = true;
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
				this.$http.get(`chongwudangan/detail/${this.id}`,{}).then(res=>{
					if(res.data&&res.data.code==0){
						this.ruleForm = res.data.data;
					}
				});
			},
			tupianUploadChange(e){
				this.ruleForm.tupian = e
			},
			onSubmit() {
				this.$refs["ruleForm"].validate(valid => {
					if (valid) {
						this.$http.post(`chongwudangan/${!this.ruleForm.id ? "save" : "update"}`, this.ruleForm).then(res => {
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
