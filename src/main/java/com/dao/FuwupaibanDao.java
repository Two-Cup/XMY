package com.dao;

import com.entity.FuwupaibanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.FuwupaibanVO;
import com.entity.view.FuwupaibanView;


public interface FuwupaibanDao extends BaseMapper<FuwupaibanEntity> {
	
	List<FuwupaibanVO> selectListVO(@Param("ew") Wrapper<FuwupaibanEntity> wrapper);
	
	FuwupaibanVO selectVO(@Param("ew") Wrapper<FuwupaibanEntity> wrapper);
	
	List<FuwupaibanView> selectListView(@Param("ew") Wrapper<FuwupaibanEntity> wrapper);

	List<FuwupaibanView> selectListView(Pagination page,@Param("ew") Wrapper<FuwupaibanEntity> wrapper);

	
	FuwupaibanView selectView(@Param("ew") Wrapper<FuwupaibanEntity> wrapper);
	

}
