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
import com.entity.TokenEntity;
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

import com.entity.FuwupaibanEntity;
import com.entity.view.FuwupaibanView;

import com.service.FuwupaibanService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;


@RestController
@RequestMapping("/fuwupaiban")
public class FuwupaibanController {
    @Autowired
    private FuwupaibanService fuwupaibanService;





    
	@Autowired
	private TokenService tokenService;
	


    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,FuwupaibanEntity fuwupaiban,
		HttpServletRequest request){
        EntityWrapper<FuwupaibanEntity> ew = new EntityWrapper<FuwupaibanEntity>();

        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("shangjia")) {
            fuwupaiban.setShangjiazhanghao((String)request.getSession().getAttribute("username"));
        }


		PageUtils page = fuwupaibanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fuwupaiban), params), params));
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,FuwupaibanEntity fuwupaiban, 
		HttpServletRequest request){
        EntityWrapper<FuwupaibanEntity> ew = new EntityWrapper<FuwupaibanEntity>();

		PageUtils page = fuwupaibanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fuwupaiban), params), params));
		
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	@RequestMapping("/lists")
    public R list( FuwupaibanEntity fuwupaiban){
       	EntityWrapper<FuwupaibanEntity> ew = new EntityWrapper<FuwupaibanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( fuwupaiban, "fuwupaiban")); 
        return R.ok().put("data", fuwupaibanService.selectListView(ew));
    }

	 @RequestMapping("/query")
    public R query(FuwupaibanEntity fuwupaiban){
        EntityWrapper< FuwupaibanEntity> ew = new EntityWrapper< FuwupaibanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( fuwupaiban, "fuwupaiban")); 
		FuwupaibanView fuwupaibanView =  fuwupaibanService.selectView(ew);
		return R.ok("查询服务排班成功").put("data", fuwupaibanView);
    }
	
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        FuwupaibanEntity fuwupaiban = fuwupaibanService.selectById(id);
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(fuwupaiban,deSens);
        return R.ok().put("data", fuwupaiban);
    }

	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        FuwupaibanEntity fuwupaiban = fuwupaibanService.selectById(id);
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(fuwupaiban,deSens);
        return R.ok().put("data", fuwupaiban);
    }
    



    @RequestMapping("/save")
    public R save(@RequestBody FuwupaibanEntity fuwupaiban, HttpServletRequest request){
    	fuwupaiban.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	fuwupaibanService.insert(fuwupaiban);
        return R.ok().put("data",fuwupaiban.getId());
    }
    
    @RequestMapping("/add")
    public R add(@RequestBody FuwupaibanEntity fuwupaiban, HttpServletRequest request){
    	fuwupaiban.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	fuwupaibanService.insert(fuwupaiban);
        return R.ok().put("data",fuwupaiban.getId());
    }





    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody FuwupaibanEntity fuwupaiban, HttpServletRequest request){
        fuwupaibanService.updateById(fuwupaiban);
        return R.ok();
    }



    

    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        fuwupaibanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	











}
