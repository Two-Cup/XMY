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

import com.entity.ChongwufuwujiluEntity;
import com.entity.view.ChongwufuwujiluView;

import com.service.ChongwufuwujiluService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;


@RestController
@RequestMapping("/chongwufuwujilu")
public class ChongwufuwujiluController {
    @Autowired
    private ChongwufuwujiluService chongwufuwujiluService;





    
	@Autowired
	private TokenService tokenService;
	


    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChongwufuwujiluEntity chongwufuwujilu,
		HttpServletRequest request){
        EntityWrapper<ChongwufuwujiluEntity> ew = new EntityWrapper<ChongwufuwujiluEntity>();

        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("shangjia")) {
            chongwufuwujilu.setShangjiazhanghao((String)request.getSession().getAttribute("username"));
        }
        if(tableName.equals("yonghu")) {
            chongwufuwujilu.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
        }


		PageUtils page = chongwufuwujiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chongwufuwujilu), params), params));
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ChongwufuwujiluEntity chongwufuwujilu, 
		HttpServletRequest request){
        EntityWrapper<ChongwufuwujiluEntity> ew = new EntityWrapper<ChongwufuwujiluEntity>();

		PageUtils page = chongwufuwujiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chongwufuwujilu), params), params));
		
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	@RequestMapping("/lists")
    public R list( ChongwufuwujiluEntity chongwufuwujilu){
       	EntityWrapper<ChongwufuwujiluEntity> ew = new EntityWrapper<ChongwufuwujiluEntity>();
      	ew.allEq(MPUtil.allEQMapPre( chongwufuwujilu, "chongwufuwujilu")); 
        return R.ok().put("data", chongwufuwujiluService.selectListView(ew));
    }

	 @RequestMapping("/query")
    public R query(ChongwufuwujiluEntity chongwufuwujilu){
        EntityWrapper< ChongwufuwujiluEntity> ew = new EntityWrapper< ChongwufuwujiluEntity>();
 		ew.allEq(MPUtil.allEQMapPre( chongwufuwujilu, "chongwufuwujilu")); 
		ChongwufuwujiluView chongwufuwujiluView =  chongwufuwujiluService.selectView(ew);
		return R.ok("查询宠物服务记录成功").put("data", chongwufuwujiluView);
    }
	
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChongwufuwujiluEntity chongwufuwujilu = chongwufuwujiluService.selectById(id);
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(chongwufuwujilu,deSens);
        return R.ok().put("data", chongwufuwujilu);
    }

	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChongwufuwujiluEntity chongwufuwujilu = chongwufuwujiluService.selectById(id);
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(chongwufuwujilu,deSens);
        return R.ok().put("data", chongwufuwujilu);
    }
    



    @RequestMapping("/save")
    public R save(@RequestBody ChongwufuwujiluEntity chongwufuwujilu, HttpServletRequest request){
    	chongwufuwujilu.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	chongwufuwujiluService.insert(chongwufuwujilu);
        return R.ok().put("data",chongwufuwujilu.getId());
    }
    
    @RequestMapping("/add")
    public R add(@RequestBody ChongwufuwujiluEntity chongwufuwujilu, HttpServletRequest request){
    	chongwufuwujilu.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	chongwufuwujiluService.insert(chongwufuwujilu);
        return R.ok().put("data",chongwufuwujilu.getId());
    }





    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ChongwufuwujiluEntity chongwufuwujilu, HttpServletRequest request){
        chongwufuwujiluService.updateById(chongwufuwujilu);
        return R.ok();
    }



    

    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        chongwufuwujiluService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	











}
