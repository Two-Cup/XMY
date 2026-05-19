const menu = {
    list() {
        return [{
            "backMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-copy",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "服务员工",
                    "menuJump": "列表",
                    "tableName": "shangjia"
                }], "menu": "服务员工管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-send",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "用户",
                    "menuJump": "列表",
                    "tableName": "yonghu"
                }], "menu": "用户管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-pay",
                    "buttons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "menu": "宠物用品",
                    "menuJump": "列表",
                    "tableName": "chongwuyongpin"
                }], "menu": "宠物用品管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-phone",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "商品类型",
                    "menuJump": "列表",
                    "tableName": "shangpinleixing"
                }], "menu": "商品类型管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-taxi",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "套餐类型",
                    "menuJump": "列表",
                    "tableName": "taocanleixing"
                }], "menu": "套餐类型管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "预约"],
                    "appFrontIcon": "cuIcon-paint",
                    "buttons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "menu": "宠物服务项目",
                    "menuJump": "列表",
                    "tableName": "huliqingxitaocan"
                }], "menu": "宠物服务项目管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "预约"],
                    "appFrontIcon": "cuIcon-newshot",
                    "buttons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "menu": "医疗服务",
                    "menuJump": "列表",
                    "tableName": "yiliaofuwu"
                }], "menu": "医疗服务管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "支付"],
                    "appFrontIcon": "cuIcon-full",
                    "buttons": ["查看", "删除", "审核"],
                    "menu": "服务预约",
                    "menuJump": "列表",
                    "tableName": "fuwuyuyue"
                }], "menu": "服务预约管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核"],
                    "appFrontIcon": "cuIcon-flashlightopen",
                    "buttons": ["查看", "删除", "审核"],
                    "menu": "医疗预约",
                    "menuJump": "列表",
                    "tableName": "yiliaoyuyue"
                }], "menu": "医疗预约管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "领养"],
                    "appFrontIcon": "cuIcon-link",
                    "buttons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "menu": "宠物信息",
                    "menuJump": "列表",
                    "tableName": "liulangmaoxinxi"
                }], "menu": "宠物信息管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "归还"],
                    "appFrontIcon": "cuIcon-pic",
                    "buttons": ["查看", "删除", "审核"],
                    "menu": "领养申请",
                    "menuJump": "列表",
                    "tableName": "lingyangshenqing"
                }], "menu": "领养申请管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核"],
                    "appFrontIcon": "cuIcon-album",
                    "buttons": ["查看", "删除", "审核"],
                    "menu": "归还信息",
                    "menuJump": "列表",
                    "tableName": "guihaixinxi"
                }], "menu": "归还信息管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-form",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "宠物服务记录",
                    "menuJump": "列表",
                    "tableName": "chongwufuwujilu"
                }], "menu": "宠物服务记录管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-time",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "服务排班",
                    "menuJump": "列表",
                    "tableName": "fuwupaiban"
                }], "menu": "服务排班管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-profile",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "宠物档案",
                    "menuJump": "列表",
                    "tableName": "chongwudangan"
                }], "menu": "宠物档案管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-camera",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "优惠券",
                    "tableName": "coupon"
                }], "menu": "优惠券管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核"],
                    "appFrontIcon": "cuIcon-flashlightopen",
                    "buttons": ["查看"],
                    "menu": "服务排班",
                    "menuJump": "列表",
                    "tableName": "fuwupaiban"
                }], "menu": "服务排班管理"
            },  {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-brand",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "轮播图管理",
                    "tableName": "config"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-news",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "公告信息",
                    "tableName": "news"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-news",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "公告信息分类",
                    "tableName": "newstype"
                }], "menu": "系统管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "年销量", "品销量", "类销量", "日销额", "月销额", "年销额", "品销额", "类销额", "确认收货", "物流"],
                    "appFrontIcon": "cuIcon-copy",
                    "buttons": ["查看", "删除"],
                    "menu": "已发货订单",
                    "tableName": "orders/已发货"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "年销量", "品销量", "类销量", "日销额", "月销额", "年销额", "品销额", "类销额"],
                    "appFrontIcon": "cuIcon-goods",
                    "buttons": ["查看", "删除"],
                    "menu": "未支付订单",
                    "tableName": "orders/未支付"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "年销量", "品销量", "类销量", "日销额", "月销额", "年销额", "品销额", "类销额", "发货", "物流", "核销"],
                    "appFrontIcon": "cuIcon-newshot",
                    "buttons": ["查看", "删除", "发货", "物流"],
                    "menu": "已支付订单",
                    "tableName": "orders/已支付"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "年销量", "品销量", "类销量", "日销额", "月销额", "年销额", "品销额", "类销额", "物流", "退货审核"],
                    "appFrontIcon": "cuIcon-present",
                    "buttons": ["查看", "删除", "日销量", "月销量", "年销量", "品销量", "日销额", "月销额", "年销额", "品销额", "退货审核"],
                    "menu": "已完成订单",
                    "tableName": "orders/已完成"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "年销量", "品销量", "类销量", "日销额", "月销额", "年销额", "品销额", "类销额"],
                    "appFrontIcon": "cuIcon-medal",
                    "buttons": ["查看", "删除"],
                    "menu": "已取消订单",
                    "tableName": "orders/已取消"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "年销量", "品销量", "类销量", "日销额", "月销额", "年销额", "品销额", "类销额", "物流"],
                    "appFrontIcon": "cuIcon-explore",
                    "buttons": ["查看", "删除"],
                    "menu": "已退款订单",
                    "tableName": "orders/已退款"
                }], "menu": "订单管理"
            }],
            "frontMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-pic",
                    "buttons": ["查看"],
                    "menu": "宠物用品列表",
                    "menuJump": "列表",
                    "tableName": "chongwuyongpin"
                }], "menu": "宠物用品模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "预约"],
                    "appFrontIcon": "cuIcon-discover",
                    "buttons": ["查看", "预约"],
                    "menu": "宠物服务项目列表",
                    "menuJump": "列表",
                    "tableName": "huliqingxitaocan"
                }], "menu": "宠物服务项目模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "预约"],
                    "appFrontIcon": "cuIcon-brand",
                    "buttons": ["查看", "预约"],
                    "menu": "医疗服务列表",
                    "menuJump": "列表",
                    "tableName": "yiliaofuwu"
                }], "menu": "医疗服务模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "领养"],
                    "appFrontIcon": "cuIcon-circle",
                    "buttons": ["查看", "领养"],
                    "menu": "宠物信息列表",
                    "menuJump": "列表",
                    "tableName": "liulangmaoxinxi"
                }], "menu": "宠物信息模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-form",
                    "buttons": ["查看"],
                    "menu": "宠物服务记录列表",
                    "menuJump": "列表",
                    "tableName": "chongwufuwujilu"
                }], "menu": "宠物服务记录模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-time",
                    "buttons": ["查看"],
                    "menu": "服务排班列表",
                    "menuJump": "列表",
                    "tableName": "fuwupaiban"
                }], "menu": "服务排班模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-profile",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "宠物档案列表",
                    "menuJump": "列表",
                    "tableName": "chongwudangan"
                }], "menu": "宠物档案模块"
            }],
            "hasBackLogin": "是",
            "hasBackRegister": "否",
            "hasFrontLogin": "否",
            "hasFrontRegister": "否",
            "roleName": "管理员",
            "tableName": "users"
        }, {
            "backMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-pay",
                    "buttons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "menu": "宠物用品",
                    "menuJump": "列表",
                    "tableName": "chongwuyongpin"
                }], "menu": "宠物用品管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "预约"],
                    "appFrontIcon": "cuIcon-paint",
                    "buttons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "menu": "宠物服务项目",
                    "menuJump": "列表",
                    "tableName": "huliqingxitaocan"
                }], "menu": "宠物服务项目管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "预约"],
                    "appFrontIcon": "cuIcon-newshot",
                    "buttons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "menu": "医疗服务",
                    "menuJump": "列表",
                    "tableName": "yiliaofuwu"
                }], "menu": "医疗服务管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "支付"],
                    "appFrontIcon": "cuIcon-full",
                    "buttons": ["查看", "删除", "审核"],
                    "menu": "服务预约",
                    "menuJump": "列表",
                    "tableName": "fuwuyuyue"
                }], "menu": "服务预约管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核"],
                    "appFrontIcon": "cuIcon-flashlightopen",
                    "buttons": ["查看", "删除", "审核"],
                    "menu": "医疗预约",
                    "menuJump": "列表",
                    "tableName": "yiliaoyuyue"
                }], "menu": "医疗预约管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核"],
                    "appFrontIcon": "cuIcon-flashlightopen",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "宠物服务记录",
                    "menuJump": "列表",
                    "tableName": "chongwufuwujilu"
                }], "menu": "宠物服务记录管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核"],
                    "appFrontIcon": "cuIcon-flashlightopen",
                    "buttons": ["查看"],
                    "menu": "服务排班",
                    "menuJump": "列表",
                    "tableName": "fuwupaiban"
                }], "menu": "服务排班管理"
            },  {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-camera",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "优惠券",
                    "tableName": "coupon"
                }], "menu": "优惠券管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "年销量", "品销量", "类销量", "日销额", "月销额", "年销额", "品销额", "类销额", "物流"],
                    "appFrontIcon": "cuIcon-explore",
                    "buttons": ["查看", "删除"],
                    "menu": "已退款订单",
                    "tableName": "orders/已退款"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "年销量", "品销量", "类销量", "日销额", "月销额", "年销额", "品销额", "类销额", "确认收货", "物流"],
                    "appFrontIcon": "cuIcon-copy",
                    "buttons": ["查看", "删除"],
                    "menu": "已发货订单",
                    "tableName": "orders/已发货"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "年销量", "品销量", "类销量", "日销额", "月销额", "年销额", "品销额", "类销额"],
                    "appFrontIcon": "cuIcon-goods",
                    "buttons": ["查看", "删除"],
                    "menu": "未支付订单",
                    "tableName": "orders/未支付"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "年销量", "品销量", "类销量", "日销额", "月销额", "年销额", "品销额", "类销额", "发货", "物流", "核销"],
                    "appFrontIcon": "cuIcon-newshot",
                    "buttons": ["查看", "删除", "发货", "物流"],
                    "menu": "已支付订单",
                    "tableName": "orders/已支付"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "年销量", "品销量", "类销量", "日销额", "月销额", "年销额", "品销额", "类销额", "物流", "退货审核"],
                    "appFrontIcon": "cuIcon-present",
                    "buttons": ["查看", "删除", "日销量", "月销量", "年销量", "品销量", "日销额", "月销额", "年销额", "品销额", "退货审核"],
                    "menu": "已完成订单",
                    "tableName": "orders/已完成"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "年销量", "品销量", "类销量", "日销额", "月销额", "年销额", "品销额", "类销额"],
                    "appFrontIcon": "cuIcon-medal",
                    "buttons": ["查看", "删除"],
                    "menu": "已取消订单",
                    "tableName": "orders/已取消"
                }], "menu": "订单管理"
            }],
            "frontMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-pic",
                    "buttons": ["查看"],
                    "menu": "宠物用品列表",
                    "menuJump": "列表",
                    "tableName": "chongwuyongpin"
                }], "menu": "宠物用品模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "预约"],
                    "appFrontIcon": "cuIcon-discover",
                    "buttons": ["查看", "预约"],
                    "menu": "宠物服务项目列表",
                    "menuJump": "列表",
                    "tableName": "huliqingxitaocan"
                }], "menu": "宠物服务项目模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "预约"],
                    "appFrontIcon": "cuIcon-brand",
                    "buttons": ["查看", "预约"],
                    "menu": "医疗服务列表",
                    "menuJump": "列表",
                    "tableName": "yiliaofuwu"
                }], "menu": "医疗服务模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "领养"],
                    "appFrontIcon": "cuIcon-circle",
                    "buttons": ["查看", "领养"],
                    "menu": "宠物信息列表",
                    "menuJump": "列表",
                    "tableName": "liulangmaoxinxi"
                }], "menu": "宠物信息模块"
            }],
            "hasBackLogin": "是",
            "hasBackRegister": "是",
            "hasFrontLogin": "否",
            "hasFrontRegister": "否",
            "roleName": "服务员工",
            "tableName": "shangjia"
        }, {
            "backMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "支付"],
                    "appFrontIcon": "cuIcon-full",
                    "buttons": ["查看", "删除", "支付"],
                    "menu": "服务预约",
                    "menuJump": "列表",
                    "tableName": "fuwuyuyue"
                }], "menu": "服务预约管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核"],
                    "appFrontIcon": "cuIcon-flashlightopen",
                    "buttons": ["查看", "删除"],
                    "menu": "医疗预约",
                    "menuJump": "列表",
                    "tableName": "yiliaoyuyue"
                }], "menu": "医疗预约管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "归还"],
                    "appFrontIcon": "cuIcon-pic",
                    "buttons": ["查看", "删除", "归还"],
                    "menu": "领养申请",
                    "menuJump": "列表",
                    "tableName": "lingyangshenqing"
                }], "menu": "领养申请管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核"],
                    "appFrontIcon": "cuIcon-flashlightopen",
                    "buttons": [ "查看" ],
                    "menu": "宠物服务记录",
                    "menuJump": "列表",
                    "tableName": "chongwufuwujilu"
                }], "menu": "宠物服务记录管理"
            },{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-profile",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "宠物档案列表",
                    "menuJump": "列表",
                    "tableName": "chongwudangan"
                }], "menu": "宠物档案模块"
            },  {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核"],
                    "appFrontIcon": "cuIcon-album",
                    "buttons": ["查看", "删除"],
                    "menu": "归还信息",
                    "menuJump": "列表",
                    "tableName": "guihaixinxi"
                }], "menu": "归还信息管理"
            }],
            "frontMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-pic",
                    "buttons": ["查看"],
                    "menu": "宠物用品列表",
                    "menuJump": "列表",
                    "tableName": "chongwuyongpin"
                }], "menu": "宠物用品模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "预约"],
                    "appFrontIcon": "cuIcon-discover",
                    "buttons": ["查看", "预约"],
                    "menu": "宠物服务项目列表",
                    "menuJump": "列表",
                    "tableName": "huliqingxitaocan"
                }], "menu": "宠物服务项目模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "预约"],
                    "appFrontIcon": "cuIcon-brand",
                    "buttons": ["查看", "预约"],
                    "menu": "医疗服务列表",
                    "menuJump": "列表",
                    "tableName": "yiliaofuwu"
                }], "menu": "医疗服务模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "领养"],
                    "appFrontIcon": "cuIcon-circle",
                    "buttons": ["查看", "领养"],
                    "menu": "宠物信息列表",
                    "menuJump": "列表",
                    "tableName": "liulangmaoxinxi"
                }], "menu": "宠物信息模块"
            }],
            "hasBackLogin": "否",
            "hasBackRegister": "否",
            "hasFrontLogin": "是",
            "hasFrontRegister": "是",
            "roleName": "用户",
            "tableName": "yonghu"
        }]
    }
}
export default menu;
