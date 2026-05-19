package com.dao;

import com.entity.HuliqingxitaocanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.HuliqingxitaocanVO;
import com.entity.view.HuliqingxitaocanView;


/**
 * 宠物服务项目
 * 
 * @author 
 * @email 
 * @date 2030-02-07 10:59:55
 */
public interface HuliqingxitaocanDao extends BaseMapper<HuliqingxitaocanEntity> {
	
	List<HuliqingxitaocanVO> selectListVO(@Param("ew") Wrapper<HuliqingxitaocanEntity> wrapper);
	
	HuliqingxitaocanVO selectVO(@Param("ew") Wrapper<HuliqingxitaocanEntity> wrapper);
	
	List<HuliqingxitaocanView> selectListView(@Param("ew") Wrapper<HuliqingxitaocanEntity> wrapper);

	List<HuliqingxitaocanView> selectListView(Pagination page,@Param("ew") Wrapper<HuliqingxitaocanEntity> wrapper);

	
	HuliqingxitaocanView selectView(@Param("ew") Wrapper<HuliqingxitaocanEntity> wrapper);
	

}
