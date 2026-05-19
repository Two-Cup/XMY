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

import com.entity.ChongwudanganEntity;
import com.entity.view.ChongwudanganView;

import com.service.ChongwudanganService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;


@RestController
@RequestMapping("/chongwudangan")
public class ChongwudanganController {
    @Autowired
    private ChongwudanganService chongwudanganService;





    
	@Autowired
	private TokenService tokenService;
	


    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChongwudanganEntity chongwudangan,
		HttpServletRequest request){
        EntityWrapper<ChongwudanganEntity> ew = new EntityWrapper<ChongwudanganEntity>();

        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("yonghu")) {
            chongwudangan.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
        }



		PageUtils page = chongwudanganService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chongwudangan), params), params));
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ChongwudanganEntity chongwudangan, 
		HttpServletRequest request){
        EntityWrapper<ChongwudanganEntity> ew = new EntityWrapper<ChongwudanganEntity>();

		PageUtils page = chongwudanganService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chongwudangan), params), params));
		
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	@RequestMapping("/lists")
    public R list( ChongwudanganEntity chongwudangan){
       	EntityWrapper<ChongwudanganEntity> ew = new EntityWrapper<ChongwudanganEntity>();
      	ew.allEq(MPUtil.allEQMapPre( chongwudangan, "chongwudangan")); 
        return R.ok().put("data", chongwudanganService.selectListView(ew));
    }

	 @RequestMapping("/query")
    public R query(ChongwudanganEntity chongwudangan){
        EntityWrapper< ChongwudanganEntity> ew = new EntityWrapper< ChongwudanganEntity>();
 		ew.allEq(MPUtil.allEQMapPre( chongwudangan, "chongwudangan")); 
		ChongwudanganView chongwudanganView =  chongwudanganService.selectView(ew);
		return R.ok("查询宠物档案成功").put("data", chongwudanganView);
    }
	
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChongwudanganEntity chongwudangan = chongwudanganService.selectById(id);
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(chongwudangan,deSens);
        return R.ok().put("data", chongwudangan);
    }

	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChongwudanganEntity chongwudangan = chongwudanganService.selectById(id);
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(chongwudangan,deSens);
        return R.ok().put("data", chongwudangan);
    }
    



    @RequestMapping("/save")
    public R save(@RequestBody ChongwudanganEntity chongwudangan, HttpServletRequest request){
    	chongwudangan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	chongwudanganService.insert(chongwudangan);
        return R.ok().put("data",chongwudangan.getId());
    }
    
    @RequestMapping("/add")
    public R add(@RequestBody ChongwudanganEntity chongwudangan, HttpServletRequest request){
    	chongwudangan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	chongwudanganService.insert(chongwudangan);
        return R.ok().put("data",chongwudangan.getId());
    }





    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ChongwudanganEntity chongwudangan, HttpServletRequest request){
        chongwudanganService.updateById(chongwudangan);
        return R.ok();
    }



    

    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        chongwudanganService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	











}
