package com.dao;

import com.entity.ChongwufuwujiluEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ChongwufuwujiluVO;
import com.entity.view.ChongwufuwujiluView;


public interface ChongwufuwujiluDao extends BaseMapper<ChongwufuwujiluEntity> {
	
	List<ChongwufuwujiluVO> selectListVO(@Param("ew") Wrapper<ChongwufuwujiluEntity> wrapper);
	
	ChongwufuwujiluVO selectVO(@Param("ew") Wrapper<ChongwufuwujiluEntity> wrapper);
	
	List<ChongwufuwujiluView> selectListView(@Param("ew") Wrapper<ChongwufuwujiluEntity> wrapper);

	List<ChongwufuwujiluView> selectListView(Pagination page,@Param("ew") Wrapper<ChongwufuwujiluEntity> wrapper);

	
	ChongwufuwujiluView selectView(@Param("ew") Wrapper<ChongwufuwujiluEntity> wrapper);
	

}
