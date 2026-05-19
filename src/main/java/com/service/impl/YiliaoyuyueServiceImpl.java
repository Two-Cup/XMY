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


import com.dao.YiliaoyuyueDao;
import com.entity.YiliaoyuyueEntity;
import com.service.YiliaoyuyueService;
import com.entity.vo.YiliaoyuyueVO;
import com.entity.view.YiliaoyuyueView;

@Service("yiliaoyuyueService")
public class YiliaoyuyueServiceImpl extends ServiceImpl<YiliaoyuyueDao, YiliaoyuyueEntity> implements YiliaoyuyueService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YiliaoyuyueEntity> page = this.selectPage(
                new Query<YiliaoyuyueEntity>(params).getPage(),
                new EntityWrapper<YiliaoyuyueEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YiliaoyuyueEntity> wrapper) {
		  Page<YiliaoyuyueView> page =new Query<YiliaoyuyueView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<YiliaoyuyueVO> selectListVO(Wrapper<YiliaoyuyueEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public YiliaoyuyueVO selectVO(Wrapper<YiliaoyuyueEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<YiliaoyuyueView> selectListView(Wrapper<YiliaoyuyueEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YiliaoyuyueView selectView(Wrapper<YiliaoyuyueEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
