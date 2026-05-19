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


import com.dao.ChongwufuwujiluDao;
import com.entity.ChongwufuwujiluEntity;
import com.service.ChongwufuwujiluService;
import com.entity.vo.ChongwufuwujiluVO;
import com.entity.view.ChongwufuwujiluView;

@Service("chongwufuwujiluService")
public class ChongwufuwujiluServiceImpl extends ServiceImpl<ChongwufuwujiluDao, ChongwufuwujiluEntity> implements ChongwufuwujiluService {


	@Override
	public PageUtils queryPage(Map<String, Object> params) {
		Page<ChongwufuwujiluEntity> page = this.selectPage(
				new Query<ChongwufuwujiluEntity>(params).getPage(),
				new EntityWrapper<ChongwufuwujiluEntity>()
		);
		return new PageUtils(page);
	}

	@Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChongwufuwujiluEntity> wrapper) {
		Page<ChongwufuwujiluView> page =new Query<ChongwufuwujiluView>(params).getPage();
		page.setRecords(baseMapper.selectListView(page,wrapper));
		PageUtils pageUtil = new PageUtils(page);
		return pageUtil;
	}


	@Override
	public List<ChongwufuwujiluVO> selectListVO(Wrapper<ChongwufuwujiluEntity> wrapper) {
		return baseMapper.selectListVO(wrapper);
	}

	@Override
	public ChongwufuwujiluVO selectVO(Wrapper<ChongwufuwujiluEntity> wrapper) {
		return baseMapper.selectVO(wrapper);
	}

	@Override
	public List<ChongwufuwujiluView> selectListView(Wrapper<ChongwufuwujiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChongwufuwujiluView selectView(Wrapper<ChongwufuwujiluEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
