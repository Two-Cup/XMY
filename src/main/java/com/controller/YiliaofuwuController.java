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

import com.entity.YiliaofuwuEntity;
import com.entity.view.YiliaofuwuView;

import com.service.YiliaofuwuService;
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
 * 医疗服务
 * 后端接口
 * @author 
 * @email 
 * @date 2030-02-07 10:59:55
 */
@RestController
@RequestMapping("/yiliaofuwu")
public class YiliaofuwuController {
    @Autowired
    private YiliaofuwuService yiliaofuwuService;

    @Autowired
    private StoreupService storeupService;





    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YiliaofuwuEntity yiliaofuwu,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("shangjia")) {
			yiliaofuwu.setShangjiazhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<YiliaofuwuEntity> ew = new EntityWrapper<YiliaofuwuEntity>();



		PageUtils page = yiliaofuwuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yiliaofuwu), params), params));
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YiliaofuwuEntity yiliaofuwu, 
		HttpServletRequest request){
        EntityWrapper<YiliaofuwuEntity> ew = new EntityWrapper<YiliaofuwuEntity>();

		PageUtils page = yiliaofuwuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yiliaofuwu), params), params));
		
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YiliaofuwuEntity yiliaofuwu){
       	EntityWrapper<YiliaofuwuEntity> ew = new EntityWrapper<YiliaofuwuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yiliaofuwu, "yiliaofuwu")); 
        return R.ok().put("data", yiliaofuwuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YiliaofuwuEntity yiliaofuwu){
        EntityWrapper< YiliaofuwuEntity> ew = new EntityWrapper< YiliaofuwuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yiliaofuwu, "yiliaofuwu")); 
		YiliaofuwuView yiliaofuwuView =  yiliaofuwuService.selectView(ew);
		return R.ok("查询医疗服务成功").put("data", yiliaofuwuView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YiliaofuwuEntity yiliaofuwu = yiliaofuwuService.selectById(id);
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(yiliaofuwu,deSens);
        return R.ok().put("data", yiliaofuwu);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YiliaofuwuEntity yiliaofuwu = yiliaofuwuService.selectById(id);
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(yiliaofuwu,deSens);
        return R.ok().put("data", yiliaofuwu);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YiliaofuwuEntity yiliaofuwu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yiliaofuwu);
        yiliaofuwuService.insert(yiliaofuwu);
        return R.ok().put("data",yiliaofuwu.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YiliaofuwuEntity yiliaofuwu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yiliaofuwu);
        yiliaofuwuService.insert(yiliaofuwu);
        return R.ok().put("data",yiliaofuwu.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YiliaofuwuEntity yiliaofuwu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yiliaofuwu);
        //全部更新
        yiliaofuwuService.updateById(yiliaofuwu);

        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        yiliaofuwuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	











}
