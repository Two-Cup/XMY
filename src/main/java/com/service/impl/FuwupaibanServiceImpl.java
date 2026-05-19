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


import com.dao.FuwupaibanDao;
import com.entity.FuwupaibanEntity;
import com.service.FuwupaibanService;
import com.entity.vo.FuwupaibanVO;
import com.entity.view.FuwupaibanView;

@Service("fuwupaibanService")
public class FuwupaibanServiceImpl extends ServiceImpl<FuwupaibanDao, FuwupaibanEntity> implements FuwupaibanService {


	@Override
	public PageUtils queryPage(Map<String, Object> params) {
		Page<FuwupaibanEntity> page = this.selectPage(
				new Query<FuwupaibanEntity>(params).getPage(),
				new EntityWrapper<FuwupaibanEntity>()
		);
		return new PageUtils(page);
	}

	@Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<FuwupaibanEntity> wrapper) {
		Page<FuwupaibanView> page =new Query<FuwupaibanView>(params).getPage();
		page.setRecords(baseMapper.selectListView(page,wrapper));
		PageUtils pageUtil = new PageUtils(page);
		return pageUtil;
	}


	@Override
	public List<FuwupaibanVO> selectListVO(Wrapper<FuwupaibanEntity> wrapper) {
		return baseMapper.selectListVO(wrapper);
	}

	@Override
	public FuwupaibanVO selectVO(Wrapper<FuwupaibanEntity> wrapper) {
		return baseMapper.selectVO(wrapper);
	}

	@Override
	public List<FuwupaibanView> selectListView(Wrapper<FuwupaibanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public FuwupaibanView selectView(Wrapper<FuwupaibanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
