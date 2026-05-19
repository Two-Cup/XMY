package com.dao;

import com.entity.ChongwudanganEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ChongwudanganVO;
import com.entity.view.ChongwudanganView;


public interface ChongwudanganDao extends BaseMapper<ChongwudanganEntity> {
	
	List<ChongwudanganVO> selectListVO(@Param("ew") Wrapper<ChongwudanganEntity> wrapper);
	
	ChongwudanganVO selectVO(@Param("ew") Wrapper<ChongwudanganEntity> wrapper);
	
	List<ChongwudanganView> selectListView(@Param("ew") Wrapper<ChongwudanganEntity> wrapper);

	List<ChongwudanganView> selectListView(Pagination page,@Param("ew") Wrapper<ChongwudanganEntity> wrapper);

	
	ChongwudanganView selectView(@Param("ew") Wrapper<ChongwudanganEntity> wrapper);
	

}
