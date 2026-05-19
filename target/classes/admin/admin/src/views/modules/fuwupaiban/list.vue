<template>
	<div class="main-content" :style='{"padding":"60px 30px","margin":"0 0 0 65px","fontSize":"15px"}'>
		<template v-if="showFlag">
			<el-form class="center-form-pv" :style='{"margin":"0 10px 0px"}' :inline="true" :model="searchForm">
				<el-row :style='{"width":"100%","padding":"10px","flexWrap":"wrap","background":"none","display":"flex"}' >
					<div :style='{"margin":"0 10px 20px 0","display":"flex"}'>
						<label :style='{"border":"1px solid #CBCBCB","padding":"0 10px","margin":"0 10px 0 0","color":"#000","textAlign":"center","display":"inline-block","borderRadius":"10px","background":"#fff","width":"180px","lineHeight":"34px","fontSize":"inherit","fontWeight":"500","height":"34px"}' class="item-label">排班日期</label>
						<el-input v-model="searchForm.paibianriqi" placeholder="排班日期" @keydown.enter.native="search()" clearable></el-input>
					</div>
					<div :style='{"margin":"0 10px 20px 0","display":"flex"}'>
						<label :style='{"border":"1px solid #CBCBCB","padding":"0 10px","margin":"0 10px 0 0","color":"#000","textAlign":"center","display":"inline-block","borderRadius":"10px","background":"#fff","width":"180px","lineHeight":"34px","fontSize":"inherit","fontWeight":"500","height":"34px"}' class="item-label">服务员工账号</label>
						<el-input v-model="searchForm.shangjiazhanghao" placeholder="服务员工账号" @keydown.enter.native="search()" clearable></el-input>
					</div>
					<el-button class="search" type="success" @click="search()">
						<span class="icon iconfont icon-fangdajing07" :style='{"margin":"0 2px","fontSize":"16px","color":"#0F1330","height":"40px"}'></span>
						查询
					</el-button>
				</el-row>

				<el-row class="actions" :style='{"padding":"10px","margin":"0px 0","flexWrap":"wrap","background":"none","display":"flex"}'>
					<el-button class="add" v-if="isAuth('fuwupaiban','新增')" type="success" @click="addOrUpdateHandler()">
						<span class="icon iconfont icon-tianjia1" :style='{"margin":"0 2px","fontSize":"14px","color":"#fff","borderRadius":"5px","height":"34px"}'></span>
						添加
					</el-button>
					<el-button class="del" v-if="isAuth('fuwupaiban','删除')" :disabled="dataListSelections.length?false:true" type="danger" @click="deleteHandler()">
						<span class="icon iconfont icon-shanchu6" :style='{"margin":"0 2px","fontSize":"14px","color":"#6EADEF","height":"34px"}'></span>
						删除
					</el-button>
				</el-row>
			</el-form>
			<div :style='{"width":"100%","padding":"0 10px","fontSize":"14px","color":"#000"}'>
				<el-table class="tables"
					:stripe='true'
					:style='{"padding":"0","borderColor":"#eee","borderRadius":"20px 20px 0 0","borderWidth":"1px 0 0 1px","background":"#fff","width":"100%","fontSize":"inherit","borderStyle":"solid"}' 
					:border='true'
					v-if="isAuth('fuwupaiban','查看')"
					:data="dataList"
					v-loading="dataListLoading"
				@selection-change="selectionChangeHandler">
					<el-table-column :resizable='true' type="selection" align="center" width="50"></el-table-column>
					<el-table-column :resizable='true' :sortable='true' label="序号" type="index" width="50" />
					<el-table-column :resizable='true' :sortable='true'  
						prop="paibianriqi"
						label="排班日期">
						<template slot-scope="scope">
							{{scope.row.paibianriqi}}
						</template>
					</el-table-column>
					<el-table-column :resizable='true' :sortable='true'  
						prop="xingqi"
						label="星期">
						<template slot-scope="scope">
							{{scope.row.xingqi}}
						</template>
					</el-table-column>
					<el-table-column :resizable='true' :sortable='true'  
						prop="shangban"
						label="上班时间">
						<template slot-scope="scope">
							{{scope.row.shangban}}
						</template>
					</el-table-column>
					<el-table-column :resizable='true' :sortable='true'  
						prop="xiaban"
						label="下班时间">
						<template slot-scope="scope">
							{{scope.row.xiaban}}
						</template>
					</el-table-column>
					<el-table-column :resizable='true' :sortable='true'  
						prop="shangjiazhanghao"
						label="服务员工账号">
						<template slot-scope="scope">
							{{scope.row.shangjiazhanghao}}
						</template>
					</el-table-column>
					<el-table-column :resizable='true' :sortable='true'  
						prop="lianxidianhua"
						label="联系电话">
						<template slot-scope="scope">
							{{scope.row.lianxidianhua}}
						</template>
					</el-table-column>
					<el-table-column width="300" label="操作">
						<template slot-scope="scope">
							<el-button class="view" v-if=" isAuth('fuwupaiban','查看')" type="success" @click="addOrUpdateHandler(scope.row.id,'info')">
								<span class="icon iconfont icon-xihuan" :style='{"margin":"0 2px","fontSize":"14px","color":"#fff","display":"none","height":"40px"}'></span>
								查看
							</el-button>
							<el-button class="edit" v-if=" isAuth('fuwupaiban','修改') " type="success" @click="addOrUpdateHandler(scope.row.id)">
								<span class="icon iconfont icon-xihuan" :style='{"margin":"0 2px","fontSize":"14px","color":"#fff","display":"none","height":"40px"}'></span>
								修改
							</el-button>
							<el-button class="del" v-if="isAuth('fuwupaiban','删除') " type="primary" @click="deleteHandler(scope.row.id )">
								<span class="icon iconfont icon-xihuan" :style='{"margin":"0 2px","fontSize":"14px","color":"#fff","display":"none","height":"40px"}'></span>
								删除
							</el-button>
						</template>
					</el-table-column>
				</el-table>
				<el-pagination
					@size-change="sizeChangeHandle"
					@current-change="currentChangeHandle"
					:current-page="pageIndex"
					:page-sizes="[10, 20, 50, 100]"
					:page-size="pageSize"
					:total="totalPage"
					layout="total, sizes, prev, pager, next, jumper"
					class="pagination-content"
					:style='{"width":"100%","padding":"10px 0","background":"#fff","display":"flex","justifyContent":"center","height":"auto"}'
				></el-pagination>
			</div>
		</template>
		<el-dialog title="添加/修改" :visible.sync="addOrUpdateFlag" :close-on-click-modal="false">
			<el-form :model="form" :rules="rules" ref="ruleForm" label-width="100px">
				<el-form-item label="排班日期" prop="paibianriqi">
					<el-input v-model="form.paibianriqi" placeholder="排班日期"></el-input>
				</el-form-item>
				<el-form-item label="星期" prop="xingqi">
					<el-input v-model="form.xingqi" placeholder="星期"></el-input>
				</el-form-item>
				<el-form-item label="上班时间" prop="shangban">
					<el-input v-model="form.shangban" placeholder="上班时间"></el-input>
				</el-form-item>
				<el-form-item label="下班时间" prop="xiaban">
					<el-input v-model="form.xiaban" placeholder="下班时间"></el-input>
				</el-form-item>
				<el-form-item label="服务员工账号" prop="shangjiazhanghao">
					<el-input v-model="form.shangjiazhanghao" placeholder="服务员工账号"></el-input>
				</el-form-item>
				<el-form-item label="联系电话" prop="lianxidianhua">
					<el-input v-model="form.lianxidianhua" placeholder="联系电话"></el-input>
				</el-form-item>
				<el-form-item label="备注" prop="beizhu">
					<el-input v-model="form.beizhu" placeholder="备注"></el-input>
				</el-form-item>
			</el-form>
			<span slot="footer" class="dialog-footer">
				<el-button @click="addOrUpdateFlag=false">取消</el-button>
				<el-button type="primary" @click="submitAddOrUpdate">确定</el-button>
			</span>
		</el-dialog>
	</div>
</template>
<script>
export default {
	data() {
		return {
			searchForm: {
				paibianriqi: '',
				shangjiazhanghao: '',
			},
			dataList: [],
			pageIndex: 1,
			pageSize: 10,
			totalPage: 0,
			dataListLoading: false,
			dataListSelections: [],
			addOrUpdateFlag: false,
			showFlag: true,
			form: {},
			rules: {
				paibianriqi: [
					{ required: true, message: '请输入排班日期', trigger: 'blur' }
				],
				xingqi: [
					{ required: true, message: '请输入星期', trigger: 'blur' }
				],
				shangban: [
					{ required: true, message: '请输入上班时间', trigger: 'blur' }
				],
				xiaban: [
					{ required: true, message: '请输入下班时间', trigger: 'blur' }
				],
				shangjiazhanghao: [
					{ required: true, message: '请输入服务员工账号', trigger: 'blur' }
				],
				lianxidianhua: [
					{ required: true, message: '请输入联系电话', trigger: 'blur' }
				],
			}
		};
	},
	created() {
		this.getDataList();
	},
	methods: {
		search() {
			this.pageIndex = 1;
			this.getDataList();
		},
		getDataList() {
			this.dataListLoading = true;
			let params = {
				page: this.pageIndex,
				limit: this.pageSize,
				sort: 'id',
				order: 'desc',
			};
			if(this.searchForm.paibianriqi) {
				params.paibianriqi = '%' + this.searchForm.paibianriqi + '%';
			}
			if(this.searchForm.fuwuyuangong) {
				params.fuwuyuangong = '%' + this.searchForm.fuwuyuangong + '%';
			}
			this.$http.get('fuwupaiban/page', {params: params}).then(({data}) => {
				if (data && data.code === 0) {
					this.dataList = data.data.list;
					this.totalPage = data.data.total;
				} else {
					this.dataList = [];
					this.totalPage = 0;
				}
				this.dataListLoading = false;
			});
		},
		sizeChangeHandle(val) {
			this.pageSize = val;
			this.pageIndex = 1;
			this.getDataList();
		},
		currentChangeHandle(val) {
			this.pageIndex = val;
			this.getDataList();
		},
		selectionChangeHandler(val) {
			this.dataListSelections = val;
		},
		addOrUpdateHandler(id, type) {
			if (id) {
				this.$http.get(`fuwupaiban/detail/${id}`).then(({data}) => {
					if (data && data.code === 0) {
						this.form = data.data;
						this.addOrUpdateFlag = true;
					}
				});
			} else {
				this.form = {};
				this.addOrUpdateFlag = true;
			}
		},
		submitAddOrUpdate() {
			this.$refs.ruleForm.validate((valid) => {
				if (valid) {
					this.$http.post(`fuwupaiban/${!this.form.id ? 'save' : 'update'}`, this.form).then(({data}) => {
						if (data && data.code === 0) {
							this.$message({
								message: '操作成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.addOrUpdateFlag = false;
									this.getDataList();
								}
							});
						} else {
							this.$message.error(data.msg);
						}
					});
				}
			});
		},
		deleteHandler(id) {
			let ids = id ? [id] : this.dataListSelections.map(item => {
				return item.id;
			});
			this.$confirm(`确定进行[${id ? '删除' : '批量删除'}]操作?`, '提示', {
				confirmButtonText: '确定',
				cancelButtonText: '取消',
				type: 'warning'
			}).then(() => {
				this.$http.post('fuwupaiban/delete', ids).then(({data}) => {
					if (data && data.code === 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.getDataList();
							}
						});
					} else {
						this.$message.error(data.msg);
					}
				});
			});
		}
	}
};
</script>
<style>
.main-content .el-table th {
	background-color: #f5f7fa;
	color: #606266;
	font-weight: bold;
}
.main-content .el-table .el-table__row:hover {
	background-color: #f5f7fa;
}
.main-content .el-pagination /deep/ .el-pager li {
	background-color: #f4f4f5;
	color: #606266;
	min-width: 30px;
	border-radius: 2px;
}
.main-content .el-pagination /deep/ .el-pager li.active {
	background-color: #409eff;
	color: #fff;
}
.main-content .el-pagination /deep/ .btn-prev, 
.main-content .el-pagination /deep/ .btn-next {
	background-color: #f4f4f5;
	color: #606266;
	min-width: 30px;
	border-radius: 2px;
}
.main-content .el-pagination /deep/ .el-pagination__total {
	color: #606266;
	font-weight: normal;
}
.main-content .el-pagination /deep/ .el-pagination__sizes {
	color: #606266;
	font-weight: normal;
}
.main-content .el-pagination /deep/ .el-pagination__jump {
	color: #606266;
	font-weight: normal;
}
</style>
