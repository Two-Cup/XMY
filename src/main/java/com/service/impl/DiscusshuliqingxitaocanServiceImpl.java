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


import com.dao.DiscusshuliqingxitaocanDao;
import com.entity.DiscusshuliqingxitaocanEntity;
import com.service.DiscusshuliqingxitaocanService;
import com.entity.vo.DiscusshuliqingxitaocanVO;
import com.entity.view.DiscusshuliqingxitaocanView;

@Service("discusshuliqingxitaocanService")
public class DiscusshuliqingxitaocanServiceImpl extends ServiceImpl<DiscusshuliqingxitaocanDao, DiscusshuliqingxitaocanEntity> implements DiscusshuliqingxitaocanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusshuliqingxitaocanEntity> page = this.selectPage(
                new Query<DiscusshuliqingxitaocanEntity>(params).getPage(),
                new EntityWrapper<DiscusshuliqingxitaocanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscusshuliqingxitaocanEntity> wrapper) {
		  Page<DiscusshuliqingxitaocanView> page =new Query<DiscusshuliqingxitaocanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscusshuliqingxitaocanVO> selectListVO(Wrapper<DiscusshuliqingxitaocanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscusshuliqingxitaocanVO selectVO(Wrapper<DiscusshuliqingxitaocanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscusshuliqingxitaocanView> selectListView(Wrapper<DiscusshuliqingxitaocanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscusshuliqingxitaocanView selectView(Wrapper<DiscusshuliqingxitaocanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
