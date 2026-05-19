const base = {
    get() {
        return {
            url : "http://localhost:8080/springboot95sc1cb6/",
            name: "springboot95sc1cb6",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springboot95sc1cb6/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "线上社区宠物服务管理平台"
        } 
    }
}
export default base
