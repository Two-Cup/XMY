<template>
	<div :style='{"padding":"60px 30px","margin":"0 0 0 65px","fontSize":"15px"}'>
		<el-form
			:style='{"padding":"30px 20% 30px 15%","borderColor":"#eee","margin":"0 20px","flexWrap":"wrap","borderWidth":"0px 0 0","background":"none","flexDirection":"row","display":"flex","width":"100%","borderStyle":"solid"}'
			class="add-update-preview"
			ref="ruleForm"
			:model="ruleForm"
			label-width="180px"
		>
				<el-form-item :style='{"border":"1px solid #CBCBCB","padding":"0","background":"#fff","flexDirection":"row","display":"block","width":"100%","justifyContent":"flex-start"}'   v-if="flag=='shangjia'"  label="服务员工账号" prop="shangjiazhanghao">
					<el-input v-model="ruleForm.shangjiazhanghao" readonly						placeholder="服务员工账号" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"1px solid #CBCBCB","padding":"0","background":"#fff","flexDirection":"row","display":"block","width":"100%","justifyContent":"flex-start"}'   v-if="flag=='shangjia'"  label="服务员工名称" prop="shangjiamingcheng">
					<el-input v-model="ruleForm.shangjiamingcheng" 						placeholder="服务员工名称" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"1px solid #CBCBCB","padding":"0","background":"#fff","flexDirection":"row","display":"block","width":"100%","justifyContent":"flex-start"}' v-if="flag=='shangjia'" label="头像" prop="touxiang">
					<file-upload
						tip="点击上传头像"
						action="file/upload"
						:limit="3"
						:multiple="true"
						:fileUrls="ruleForm.touxiang?ruleForm.touxiang:''"
						@change="shangjiatouxiangUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"border":"1px solid #CBCBCB","padding":"0","background":"#fff","flexDirection":"row","display":"block","width":"100%","justifyContent":"flex-start"}'   v-if="flag=='shangjia'"  label="服务员工地址" prop="shangjiadizhi">
					<el-input v-model="ruleForm.shangjiadizhi" 						placeholder="服务员工地址" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"1px solid #CBCBCB","padding":"0","background":"#fff","flexDirection":"row","display":"block","width":"100%","justifyContent":"flex-start"}'   v-if="flag=='shangjia'"  label="联系方式" prop="lianxifangshi">
					<el-input v-model="ruleForm.lianxifangshi" 						placeholder="联系方式" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"1px solid #CBCBCB","padding":"0","background":"#fff","flexDirection":"row","display":"block","width":"100%","justifyContent":"flex-start"}'   v-if="flag=='yonghu'"  label="用户账号" prop="yonghuzhanghao">
					<el-input v-model="ruleForm.yonghuzhanghao" readonly						placeholder="用户账号" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"1px solid #CBCBCB","padding":"0","background":"#fff","flexDirection":"row","display":"block","width":"100%","justifyContent":"flex-start"}'   v-if="flag=='yonghu'"  label="姓名" prop="xingming">
					<el-input v-model="ruleForm.xingming" 						placeholder="姓名" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"1px solid #CBCBCB","padding":"0","background":"#fff","flexDirection":"row","display":"block","width":"100%","justifyContent":"flex-start"}' v-if="flag=='yonghu'"  label="性别" prop="xingbie">
					<el-select v-model="ruleForm.xingbie"  placeholder="请选择性别">
						<el-option
							v-for="(item,index) in yonghuxingbieOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item :style='{"border":"1px solid #CBCBCB","padding":"0","background":"#fff","flexDirection":"row","display":"block","width":"100%","justifyContent":"flex-start"}'   v-if="flag=='yonghu'"  label="手机" prop="shouji">
					<el-input v-model="ruleForm.shouji" 						placeholder="手机" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"1px solid #CBCBCB","padding":"0","background":"#fff","flexDirection":"row","display":"block","width":"100%","justifyContent":"flex-start"}'   v-if="flag=='yonghu'"  label="邮箱" prop="youxiang">
					<el-input v-model="ruleForm.youxiang" 						placeholder="邮箱" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"1px solid #CBCBCB","padding":"0","background":"#fff","flexDirection":"row","display":"block","width":"100%","justifyContent":"flex-start"}' v-if="flag=='yonghu'" label="头像" prop="touxiang">
					<file-upload
						tip="点击上传头像"
						action="file/upload"
						:limit="3"
						:multiple="true"
						:fileUrls="ruleForm.touxiang?ruleForm.touxiang:''"
						@change="yonghutouxiangUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"border":"1px solid #CBCBCB","padding":"0","background":"#fff","flexDirection":"row","display":"block","width":"100%","justifyContent":"flex-start"}' v-if="flag=='users'" label="用户名" prop="username">
					<el-input v-model="ruleForm.username" placeholder="用户名"></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"1px solid #CBCBCB","padding":"0","background":"#fff","flexDirection":"row","display":"block","width":"100%","justifyContent":"flex-start"}' v-if="flag=='users'" label="头像" prop="image">
					<file-upload
						tip="点击上传头像"
						action="file/upload"
						:limit="1"
						:multiple="false"
						:fileUrls="ruleForm.image?ruleForm.image:''"
						@change="usersimageUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"padding":"0","margin":"20px 0 0 20px"}'>
					<el-button class="btn3" :style='{"border":"0px solid #ccc","cursor":"pointer","padding":"0 10px","margin":"0 10px 0 0","color":"#000","borderRadius":"5px","background":"#AFD0F5","width":"auto","fontSize":"16px","minWidth":"110px","height":"40px"}' type="primary" @click="onUpdateHandler">
						<span class="icon iconfont icon-xihuan" :style='{"margin":"0 2px","fontSize":"14px","color":"#fff","display":"none","height":"40px"}'></span>
						提交
					</el-button>
				</el-form-item>
		</el-form>
	</div>
</template>
<script>
// 校验引入
import { 
	isNumber,
	isEmail,
	isMobile,
} from "@/utils/validate";

export default {
	data() {
		return {
			ruleForm: {},
			flag: '',
			usersFlag: false,
			yonghuxingbieOptions: [],
		};
	},
	mounted() {
		var table = this.$storage.get("sessionTable");
		this.flag = table;
		this.$http({
			url: `${this.$storage.get("sessionTable")}/session`,
			method: "get"
		}).then(({ data }) => {
			if (data && data.code === 0) {
				this.ruleForm = data.data;
			} else {
				this.$message.error(data.msg);
			}
		});
		this.yonghuxingbieOptions = "男,女".split(',')
	},
	methods: {
		shangjiatouxiangUploadChange(fileUrls) {
			this.ruleForm.touxiang = fileUrls;
		},
		yonghutouxiangUploadChange(fileUrls) {
			this.ruleForm.touxiang = fileUrls;
		},
		usersimageUploadChange(fileUrls) {
			this.ruleForm.image = fileUrls;
		},
		onUpdateHandler() {
			if((!this.ruleForm.shangjiazhanghao)&& 'shangjia'==this.flag){
				this.$message.error('服务员工账号不能为空');
				return
			}


			if((!this.ruleForm.shangjiamingcheng)&& 'shangjia'==this.flag){
				this.$message.error('服务员工名称不能为空');
				return
			}


			if((!this.ruleForm.mima)&& 'shangjia'==this.flag){
				this.$message.error('密码不能为空');
				return
			}



			if(this.ruleForm.touxiang!=null) {
				this.ruleForm.touxiang = this.ruleForm.touxiang.replace(new RegExp(this.$base.url,"g"),"");
			}




			if( 'shangjia' ==this.flag && this.ruleForm.lianxifangshi&&(!isMobile(this.ruleForm.lianxifangshi))){
				this.$message.error(`联系方式应输入手机格式`);
				return
			}


			if( 'shangjia' ==this.flag && this.ruleForm.money&&(!isNumber(this.ruleForm.money))){
				this.$message.error(`余额应输入数字`);
				return
			}
			if((!this.ruleForm.yonghuzhanghao)&& 'yonghu'==this.flag){
				this.$message.error('用户账号不能为空');
				return
			}


			if((!this.ruleForm.xingming)&& 'yonghu'==this.flag){
				this.$message.error('姓名不能为空');
				return
			}


			if((!this.ruleForm.mima)&& 'yonghu'==this.flag){
				this.$message.error('密码不能为空');
				return
			}





			if( 'yonghu' ==this.flag && this.ruleForm.shouji&&(!isMobile(this.ruleForm.shouji))){
				this.$message.error(`手机应输入手机格式`);
				return
			}


			if( 'yonghu' ==this.flag && this.ruleForm.youxiang&&(!isEmail(this.ruleForm.youxiang))){
				this.$message.error(`邮箱应输入邮箱格式`);
				return
			}


			if(this.ruleForm.touxiang!=null) {
				this.ruleForm.touxiang = this.ruleForm.touxiang.replace(new RegExp(this.$base.url,"g"),"");
			}


			if( 'yonghu' ==this.flag && this.ruleForm.money&&(!isNumber(this.ruleForm.money))){
				this.$message.error(`余额应输入数字`);
				return
			}
			if('users'==this.flag && this.ruleForm.username.trim().length<1) {
				this.$message.error(`用户名不能为空`);
				return	
			}
			if(this.flag=='users'){
				this.ruleForm.image = this.ruleForm.image.replace(new RegExp(this.$base.url,"g"),"")
			}
			this.$http({
				url: `${this.$storage.get("sessionTable")}/update`,
				method: "post",
				data: this.ruleForm
			}).then(({ data }) => {
				if (data && data.code === 0) {
					this.$message({
						message: "修改信息成功",
						type: "success",
						duration: 1500,
						onClose: () => {
							if(this.flag=='users'){
								this.$storage.set('headportrait',this.ruleForm.image)
							}
						}
					});
				} else {
					this.$message.error(data.msg);
				}
			});
		}
	}
};
</script>
<style lang="scss" scoped>
	.el-date-editor.el-input {
		width: auto;
	}
	
	.add-update-preview .el-form-item /deep/ .el-form-item__label {
				border: 0px solid #CBCBCB;
				border-radius: 0px;
				padding: 0 10px;
				margin: 0;
				color: #000;
				background: #fff;
				font-weight: 400;
				width: 180px;
				font-size: 16px;
				line-height: 34px;
				text-align: right;
			}
	
	.add-update-preview .el-form-item /deep/ .el-form-item__content {
		margin-left: 180px;
	}
	
	.add-update-preview .el-input /deep/ .el-input__inner {
				border: 0px solid #CBCBCB;
				border-radius: 0px;
				padding: 0 12px;
				color: #B6B6B6;
				background: #fff;
				width: 100%;
				font-size: 16px;
				height: 40px;
			}
	
	.add-update-preview .el-select /deep/ .el-input__inner {
				border: 0px solid #CBCBCB;
				border-radius: 0px;
				padding: 0 10px;
				color: #B6B6B6;
				width: 100%;
				font-size: 16px;
				height: 40px;
			}
	
	.add-update-preview .el-date-editor /deep/ .el-input__inner {
				border: 0px solid #CBCBCB;
				border-radius: 0px;
				padding: 0 10px 0 30px;
				color: #666;
				background: #fff;
				width: 100%;
				font-size: 16px;
				height: 40px;
			}
	
	.add-update-preview /deep/ .el-upload--picture-card {
		background: transparent;
		border: 0;
		border-radius: 0;
		width: auto;
		height: auto;
		line-height: initial;
		vertical-align: middle;
	}
	
	.add-update-preview /deep/ .el-upload-list .el-upload-list__item {
				border:  1px solid #CBCBCB;
				cursor: pointer;
				border-radius: 5px  ;
				margin: 5px 0 0 10px;
				color: #666;
				background: #fff;
				object-fit: cover;
				width: 90px;
				font-size: 24px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
	
	.add-update-preview /deep/ .el-upload .el-icon-plus {
				border:  1px solid #CBCBCB;
				cursor: pointer;
				border-radius: 5px  ;
				margin: 5px 0 0 10px;
				color: #666;
				background: #fff;
				object-fit: cover;
				width: 90px;
				font-size: 24px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
	
	.add-update-preview .el-textarea /deep/ .el-textarea__inner {
				border: 0px solid #CBCBCB;
				border-radius: 5px;
				padding: 12px;
				color: #666;
				background: #fff;
				width: 100%;
				font-size: 14px;
				min-width: 514px;
				height: 120px;
			}
	
	.add-update-preview .btn3 {
				border: 0px solid #ccc;
				cursor: pointer;
				border-radius: 5px;
				padding: 0 10px;
				margin: 0 10px 0 0;
				color: #000;
				background: #AFD0F5;
				width: auto;
				font-size: 16px;
				min-width: 110px;
				height: 40px;
			}
	
	.add-update-preview .btn3:hover {
				opacity: 0.8;
			}
	
	.editor>.avatar-uploader {
		line-height: 0;
		height: 0;
	}
</style>
