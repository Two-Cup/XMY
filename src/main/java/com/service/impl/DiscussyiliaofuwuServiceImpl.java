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


import com.dao.DiscussyiliaofuwuDao;
import com.entity.DiscussyiliaofuwuEntity;
import com.service.DiscussyiliaofuwuService;
import com.entity.vo.DiscussyiliaofuwuVO;
import com.entity.view.DiscussyiliaofuwuView;

@Service("discussyiliaofuwuService")
public class DiscussyiliaofuwuServiceImpl extends ServiceImpl<DiscussyiliaofuwuDao, DiscussyiliaofuwuEntity> implements DiscussyiliaofuwuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussyiliaofuwuEntity> page = this.selectPage(
                new Query<DiscussyiliaofuwuEntity>(params).getPage(),
                new EntityWrapper<DiscussyiliaofuwuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussyiliaofuwuEntity> wrapper) {
		  Page<DiscussyiliaofuwuView> page =new Query<DiscussyiliaofuwuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussyiliaofuwuVO> selectListVO(Wrapper<DiscussyiliaofuwuEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussyiliaofuwuVO selectVO(Wrapper<DiscussyiliaofuwuEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussyiliaofuwuView> selectListView(Wrapper<DiscussyiliaofuwuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussyiliaofuwuView selectView(Wrapper<DiscussyiliaofuwuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
