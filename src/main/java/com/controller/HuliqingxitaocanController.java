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

import com.entity.HuliqingxitaocanEntity;
import com.entity.view.HuliqingxitaocanView;

import com.service.HuliqingxitaocanService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import com.service.StoreupService;
import com.entity.StoreupEntity;

/**
 * 宠物服务项目
 * 后端接口
 * @author 
 * @email 
 * @date 2030-02-07 10:59:55
 */
@RestController
@RequestMapping("/huliqingxitaocan")
public class HuliqingxitaocanController {
    @Autowired
    private HuliqingxitaocanService huliqingxitaocanService;

    @Autowired
    private StoreupService storeupService;





    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,HuliqingxitaocanEntity huliqingxitaocan,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("shangjia")) {
			huliqingxitaocan.setShangjiazhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<HuliqingxitaocanEntity> ew = new EntityWrapper<HuliqingxitaocanEntity>();



		PageUtils page = huliqingxitaocanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huliqingxitaocan), params), params));
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,HuliqingxitaocanEntity huliqingxitaocan, 
		HttpServletRequest request){
        EntityWrapper<HuliqingxitaocanEntity> ew = new EntityWrapper<HuliqingxitaocanEntity>();

		PageUtils page = huliqingxitaocanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huliqingxitaocan), params), params));
		
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( HuliqingxitaocanEntity huliqingxitaocan){
       	EntityWrapper<HuliqingxitaocanEntity> ew = new EntityWrapper<HuliqingxitaocanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( huliqingxitaocan, "huliqingxitaocan")); 
        return R.ok().put("data", huliqingxitaocanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(HuliqingxitaocanEntity huliqingxitaocan){
        EntityWrapper< HuliqingxitaocanEntity> ew = new EntityWrapper< HuliqingxitaocanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( huliqingxitaocan, "huliqingxitaocan")); 
		HuliqingxitaocanView huliqingxitaocanView =  huliqingxitaocanService.selectView(ew);
		return R.ok("查询宠物服务项目成功").put("data", huliqingxitaocanView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        HuliqingxitaocanEntity huliqingxitaocan = huliqingxitaocanService.selectById(id);
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(huliqingxitaocan,deSens);
        return R.ok().put("data", huliqingxitaocan);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        HuliqingxitaocanEntity huliqingxitaocan = huliqingxitaocanService.selectById(id);
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(huliqingxitaocan,deSens);
        return R.ok().put("data", huliqingxitaocan);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody HuliqingxitaocanEntity huliqingxitaocan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(huliqingxitaocan);
        huliqingxitaocanService.insert(huliqingxitaocan);
        return R.ok().put("data",huliqingxitaocan.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody HuliqingxitaocanEntity huliqingxitaocan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(huliqingxitaocan);
        huliqingxitaocanService.insert(huliqingxitaocan);
        return R.ok().put("data",huliqingxitaocan.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody HuliqingxitaocanEntity huliqingxitaocan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(huliqingxitaocan);
        //全部更新
        huliqingxitaocanService.updateById(huliqingxitaocan);

        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        huliqingxitaocanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	











}
