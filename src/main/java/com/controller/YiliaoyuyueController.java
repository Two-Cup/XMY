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

import com.entity.YiliaoyuyueEntity;
import com.entity.view.YiliaoyuyueView;

import com.service.YiliaoyuyueService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 医疗预约
 * 后端接口
 * @author 
 * @email 
 * @date 2030-02-07 10:59:56
 */
@RestController
@RequestMapping("/yiliaoyuyue")
public class YiliaoyuyueController {
    @Autowired
    private YiliaoyuyueService yiliaoyuyueService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YiliaoyuyueEntity yiliaoyuyue,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("shangjia")) {
			yiliaoyuyue.setShangjiazhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yonghu")) {
			yiliaoyuyue.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<YiliaoyuyueEntity> ew = new EntityWrapper<YiliaoyuyueEntity>();



		PageUtils page = yiliaoyuyueService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yiliaoyuyue), params), params));
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YiliaoyuyueEntity yiliaoyuyue, 
		HttpServletRequest request){
        EntityWrapper<YiliaoyuyueEntity> ew = new EntityWrapper<YiliaoyuyueEntity>();

		PageUtils page = yiliaoyuyueService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yiliaoyuyue), params), params));
		
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YiliaoyuyueEntity yiliaoyuyue){
       	EntityWrapper<YiliaoyuyueEntity> ew = new EntityWrapper<YiliaoyuyueEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yiliaoyuyue, "yiliaoyuyue")); 
        return R.ok().put("data", yiliaoyuyueService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YiliaoyuyueEntity yiliaoyuyue){
        EntityWrapper< YiliaoyuyueEntity> ew = new EntityWrapper< YiliaoyuyueEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yiliaoyuyue, "yiliaoyuyue")); 
		YiliaoyuyueView yiliaoyuyueView =  yiliaoyuyueService.selectView(ew);
		return R.ok("查询医疗预约成功").put("data", yiliaoyuyueView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YiliaoyuyueEntity yiliaoyuyue = yiliaoyuyueService.selectById(id);
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(yiliaoyuyue,deSens);
        return R.ok().put("data", yiliaoyuyue);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YiliaoyuyueEntity yiliaoyuyue = yiliaoyuyueService.selectById(id);
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(yiliaoyuyue,deSens);
        return R.ok().put("data", yiliaoyuyue);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YiliaoyuyueEntity yiliaoyuyue, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yiliaoyuyue);
        yiliaoyuyueService.insert(yiliaoyuyue);
        return R.ok().put("data",yiliaoyuyue.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YiliaoyuyueEntity yiliaoyuyue, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yiliaoyuyue);
        yiliaoyuyueService.insert(yiliaoyuyue);
        return R.ok().put("data",yiliaoyuyue.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YiliaoyuyueEntity yiliaoyuyue, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yiliaoyuyue);
        //全部更新
        yiliaoyuyueService.updateById(yiliaoyuyue);

        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<YiliaoyuyueEntity> list = new ArrayList<YiliaoyuyueEntity>();
        for(Long id : ids) {
            YiliaoyuyueEntity yiliaoyuyue = yiliaoyuyueService.selectById(id);
            yiliaoyuyue.setSfsh(sfsh);
            yiliaoyuyue.setShhf(shhf);
            list.add(yiliaoyuyue);
        }
        yiliaoyuyueService.updateBatchById(list);
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        yiliaoyuyueService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	











}
