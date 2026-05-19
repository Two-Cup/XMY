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


import com.dao.ChongwudanganDao;
import com.entity.ChongwudanganEntity;
import com.service.ChongwudanganService;
import com.entity.vo.ChongwudanganVO;
import com.entity.view.ChongwudanganView;

@Service("chongwudanganService")
public class ChongwudanganServiceImpl extends ServiceImpl<ChongwudanganDao, ChongwudanganEntity> implements ChongwudanganService {


	@Override
	public PageUtils queryPage(Map<String, Object> params) {
		Page<ChongwudanganEntity> page = this.selectPage(
				new Query<ChongwudanganEntity>(params).getPage(),
				new EntityWrapper<ChongwudanganEntity>()
		);
		return new PageUtils(page);
	}

	@Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChongwudanganEntity> wrapper) {
		Page<ChongwudanganView> page =new Query<ChongwudanganView>(params).getPage();
		page.setRecords(baseMapper.selectListView(page,wrapper));
		PageUtils pageUtil = new PageUtils(page);
		return pageUtil;
	}


	@Override
	public List<ChongwudanganVO> selectListVO(Wrapper<ChongwudanganEntity> wrapper) {
		return baseMapper.selectListVO(wrapper);
	}

	@Override
	public ChongwudanganVO selectVO(Wrapper<ChongwudanganEntity> wrapper) {
		return baseMapper.selectVO(wrapper);
	}

	@Override
	public List<ChongwudanganView> selectListView(Wrapper<ChongwudanganEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChongwudanganView selectView(Wrapper<ChongwudanganEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
