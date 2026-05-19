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

import com.entity.DiscusshuliqingxitaocanEntity;
import com.entity.view.DiscusshuliqingxitaocanView;

import com.service.DiscusshuliqingxitaocanService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 宠物服务项目评论表
 * 后端接口
 * @author 
 * @email 
 * @date 2030-02-07 10:59:57
 */
@RestController
@RequestMapping("/discusshuliqingxitaocan")
public class DiscusshuliqingxitaocanController {
    @Autowired
    private DiscusshuliqingxitaocanService discusshuliqingxitaocanService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscusshuliqingxitaocanEntity discusshuliqingxitaocan,
		HttpServletRequest request){
        EntityWrapper<DiscusshuliqingxitaocanEntity> ew = new EntityWrapper<DiscusshuliqingxitaocanEntity>();



		PageUtils page = discusshuliqingxitaocanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusshuliqingxitaocan), params), params));
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DiscusshuliqingxitaocanEntity discusshuliqingxitaocan, 
		HttpServletRequest request){
        EntityWrapper<DiscusshuliqingxitaocanEntity> ew = new EntityWrapper<DiscusshuliqingxitaocanEntity>();

		PageUtils page = discusshuliqingxitaocanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusshuliqingxitaocan), params), params));
		
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscusshuliqingxitaocanEntity discusshuliqingxitaocan){
       	EntityWrapper<DiscusshuliqingxitaocanEntity> ew = new EntityWrapper<DiscusshuliqingxitaocanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discusshuliqingxitaocan, "discusshuliqingxitaocan")); 
        return R.ok().put("data", discusshuliqingxitaocanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscusshuliqingxitaocanEntity discusshuliqingxitaocan){
        EntityWrapper< DiscusshuliqingxitaocanEntity> ew = new EntityWrapper< DiscusshuliqingxitaocanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discusshuliqingxitaocan, "discusshuliqingxitaocan")); 
		DiscusshuliqingxitaocanView discusshuliqingxitaocanView =  discusshuliqingxitaocanService.selectView(ew);
		return R.ok("查询宠物服务项目评论表成功").put("data", discusshuliqingxitaocanView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscusshuliqingxitaocanEntity discusshuliqingxitaocan = discusshuliqingxitaocanService.selectById(id);
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(discusshuliqingxitaocan,deSens);
        return R.ok().put("data", discusshuliqingxitaocan);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscusshuliqingxitaocanEntity discusshuliqingxitaocan = discusshuliqingxitaocanService.selectById(id);
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(discusshuliqingxitaocan,deSens);
        return R.ok().put("data", discusshuliqingxitaocan);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiscusshuliqingxitaocanEntity discusshuliqingxitaocan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(discusshuliqingxitaocan);
        discusshuliqingxitaocanService.insert(discusshuliqingxitaocan);
        return R.ok().put("data",discusshuliqingxitaocan.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiscusshuliqingxitaocanEntity discusshuliqingxitaocan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(discusshuliqingxitaocan);
        discusshuliqingxitaocanService.insert(discusshuliqingxitaocan);
        return R.ok().put("data",discusshuliqingxitaocan.getId());
    }



     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        DiscusshuliqingxitaocanEntity discusshuliqingxitaocan = discusshuliqingxitaocanService.selectOne(new EntityWrapper<DiscusshuliqingxitaocanEntity>().eq("", username));
        return R.ok().put("data", discusshuliqingxitaocan);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscusshuliqingxitaocanEntity discusshuliqingxitaocan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discusshuliqingxitaocan);
        //全部更新
        discusshuliqingxitaocanService.updateById(discusshuliqingxitaocan);

        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        discusshuliqingxitaocanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	
	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DiscusshuliqingxitaocanEntity discusshuliqingxitaocan, HttpServletRequest request,String pre){
        EntityWrapper<DiscusshuliqingxitaocanEntity> ew = new EntityWrapper<DiscusshuliqingxitaocanEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");
		PageUtils page = discusshuliqingxitaocanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusshuliqingxitaocan), params), params));
        return R.ok().put("data", page);
    }











}
