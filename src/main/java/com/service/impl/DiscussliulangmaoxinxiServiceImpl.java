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


import com.dao.DiscussliulangmaoxinxiDao;
import com.entity.DiscussliulangmaoxinxiEntity;
import com.service.DiscussliulangmaoxinxiService;
import com.entity.vo.DiscussliulangmaoxinxiVO;
import com.entity.view.DiscussliulangmaoxinxiView;

@Service("discussliulangmaoxinxiService")
public class DiscussliulangmaoxinxiServiceImpl extends ServiceImpl<DiscussliulangmaoxinxiDao, DiscussliulangmaoxinxiEntity> implements DiscussliulangmaoxinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussliulangmaoxinxiEntity> page = this.selectPage(
                new Query<DiscussliulangmaoxinxiEntity>(params).getPage(),
                new EntityWrapper<DiscussliulangmaoxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussliulangmaoxinxiEntity> wrapper) {
		  Page<DiscussliulangmaoxinxiView> page =new Query<DiscussliulangmaoxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussliulangmaoxinxiVO> selectListVO(Wrapper<DiscussliulangmaoxinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussliulangmaoxinxiVO selectVO(Wrapper<DiscussliulangmaoxinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussliulangmaoxinxiView> selectListView(Wrapper<DiscussliulangmaoxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussliulangmaoxinxiView selectView(Wrapper<DiscussliulangmaoxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
