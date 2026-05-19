package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import java.util.Collections;

import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import com.utils.ValidatorUtils;
import com.utils.DeSensUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.LingyangshenqingEntity;
import com.entity.view.LingyangshenqingView;

import com.service.LingyangshenqingService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 领养申请
 * 后端接口
 * @author 
 * @email 
 * @date 2030-02-07 10:59:56
 */
@RestController
@RequestMapping("/lingyangshenqing")
public class LingyangshenqingController {
    @Autowired
    private LingyangshenqingService lingyangshenqingService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,LingyangshenqingEntity lingyangshenqing,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			lingyangshenqing.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<LingyangshenqingEntity> ew = new EntityWrapper<LingyangshenqingEntity>();



		PageUtils page = lingyangshenqingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lingyangshenqing), params), params));
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,LingyangshenqingEntity lingyangshenqing, 
		HttpServletRequest request){
        EntityWrapper<LingyangshenqingEntity> ew = new EntityWrapper<LingyangshenqingEntity>();

		PageUtils page = lingyangshenqingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lingyangshenqing), params), params));
		
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( LingyangshenqingEntity lingyangshenqing){
       	EntityWrapper<LingyangshenqingEntity> ew = new EntityWrapper<LingyangshenqingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( lingyangshenqing, "lingyangshenqing")); 
        return R.ok().put("data", lingyangshenqingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(LingyangshenqingEntity lingyangshenqing){
        EntityWrapper< LingyangshenqingEntity> ew = new EntityWrapper< LingyangshenqingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( lingyangshenqing, "lingyangshenqing")); 
		LingyangshenqingView lingyangshenqingView =  lingyangshenqingService.selectView(ew);
		return R.ok("查询领养申请成功").put("data", lingyangshenqingView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        LingyangshenqingEntity lingyangshenqing = lingyangshenqingService.selectById(id);
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(lingyangshenqing,deSens);
        return R.ok().put("data", lingyangshenqing);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        LingyangshenqingEntity lingyangshenqing = lingyangshenqingService.selectById(id);
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(lingyangshenqing,deSens);
        return R.ok().put("data", lingyangshenqing);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody LingyangshenqingEntity lingyangshenqing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(lingyangshenqing);
        lingyangshenqingService.insert(lingyangshenqing);
        return R.ok().put("data",lingyangshenqing.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody LingyangshenqingEntity lingyangshenqing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(lingyangshenqing);
        lingyangshenqingService.insert(lingyangshenqing);
        return R.ok().put("data",lingyangshenqing.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody LingyangshenqingEntity lingyangshenqing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(lingyangshenqing);
        //全部更新
        lingyangshenqingService.updateById(lingyangshenqing);

        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<LingyangshenqingEntity> list = new ArrayList<LingyangshenqingEntity>();
        for(Long id : ids) {
            LingyangshenqingEntity lingyangshenqing = lingyangshenqingService.selectById(id);
            lingyangshenqing.setSfsh(sfsh);
            lingyangshenqing.setShhf(shhf);
            list.add(lingyangshenqing);
        }
        lingyangshenqingService.updateBatchById(list);
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        lingyangshenqingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	











}
