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


import com.dao.LiulangmaoxinxiDao;
import com.entity.LiulangmaoxinxiEntity;
import com.service.LiulangmaoxinxiService;
import com.entity.vo.LiulangmaoxinxiVO;
import com.entity.view.LiulangmaoxinxiView;

@Service("liulangmaoxinxiService")
public class LiulangmaoxinxiServiceImpl extends ServiceImpl<LiulangmaoxinxiDao, LiulangmaoxinxiEntity> implements LiulangmaoxinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<LiulangmaoxinxiEntity> page = this.selectPage(
                new Query<LiulangmaoxinxiEntity>(params).getPage(),
                new EntityWrapper<LiulangmaoxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<LiulangmaoxinxiEntity> wrapper) {
		  Page<LiulangmaoxinxiView> page =new Query<LiulangmaoxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<LiulangmaoxinxiVO> selectListVO(Wrapper<LiulangmaoxinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public LiulangmaoxinxiVO selectVO(Wrapper<LiulangmaoxinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<LiulangmaoxinxiView> selectListView(Wrapper<LiulangmaoxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public LiulangmaoxinxiView selectView(Wrapper<LiulangmaoxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
