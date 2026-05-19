package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.HuliqingxitaocanDao;
import com.entity.HuliqingxitaocanEntity;
import com.service.HuliqingxitaocanService;
import com.entity.vo.HuliqingxitaocanVO;
import com.entity.view.HuliqingxitaocanView;

@Service("huliqingxitaocanService")
public class HuliqingxitaocanServiceImpl extends ServiceImpl<HuliqingxitaocanDao, HuliqingxitaocanEntity> implements HuliqingxitaocanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<HuliqingxitaocanEntity> page = this.selectPage(
                new Query<HuliqingxitaocanEntity>(params).getPage(),
                new EntityWrapper<HuliqingxitaocanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<HuliqingxitaocanEntity> wrapper) {
		  Page<HuliqingxitaocanView> page =new Query<HuliqingxitaocanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<HuliqingxitaocanVO> selectListVO(Wrapper<HuliqingxitaocanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public HuliqingxitaocanVO selectVO(Wrapper<HuliqingxitaocanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<HuliqingxitaocanView> selectListView(Wrapper<HuliqingxitaocanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public HuliqingxitaocanView selectView(Wrapper<HuliqingxitaocanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
